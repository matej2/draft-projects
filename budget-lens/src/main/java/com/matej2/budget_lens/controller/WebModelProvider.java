package com.matej2.budget_lens.controller;

import com.matej2.budget_lens.mapper.InsightMapper;
import com.matej2.budget_lens.model.helper.WebPageContext;
import com.matej2.budget_lens.model.request.BudgetRequest;
import com.matej2.budget_lens.model.response.*;
import com.matej2.budget_lens.service.domain.BudgetService;
import com.matej2.budget_lens.service.domain.CategoryService;
import com.matej2.budget_lens.service.domain.FrequencyService;
import com.matej2.budget_lens.service.domain.InsightService;
import org.jspecify.annotations.NonNull;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.YearMonth;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class WebModelProvider {
    private final FrequencyService frequencyService;
    private final CategoryService categoryService;
    private final InsightService insightService;
    private final BudgetService budgetService;

    private final InsightMapper insightMapper = InsightMapper.INSTANCE;

    public static final String DASHBOARD_PATH = "/dashboard";
    public static final String ABOUT_PATH = "/";
    public static final String BUDGET_PATH = "/budget";


    private LinkedHashMap<String, WebPageContext> pageUrlMapping = new LinkedHashMap<>();

    public WebModelProvider(
            FrequencyService frequencyService,
            CategoryService categoryService,
            InsightService insightService,
            BudgetService budgetService) {
        this.frequencyService = frequencyService;
        this.categoryService = categoryService;
        this.insightService = insightService;
        this.budgetService = budgetService;

        this.pageUrlMapping.put("dashboard", new WebPageContext("Dashboard", DASHBOARD_PATH, true));
        this.pageUrlMapping.put("budget", new WebPageContext("Budget", BUDGET_PATH, false));
        this.pageUrlMapping.put("index", new WebPageContext("About", ABOUT_PATH, true));
        this.pageUrlMapping.put("login", new WebPageContext("Login", "/login", false));
        this.pageUrlMapping.put("logout", new WebPageContext("Logout", "/logout", false));

    }

    public LinkedHashMap<String, WebPageContext> getPageContext() {
        return this.pageUrlMapping;
    }

    private boolean isAuthenticated() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        return !(authentication instanceof AnonymousAuthenticationToken);
    }

    public Map<String, Object> getBaseAttributes(String pageTitle) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        OidcUser user = null;
        if (authentication != null && authentication.getPrincipal() instanceof OidcUser) {
            user = (OidcUser) authentication.getPrincipal();
        }
        Map<String, Object> attributes = new HashMap<>();
        attributes.put("isAuthenticated", authentication != null
                && authentication.isAuthenticated()
                && !(authentication instanceof AnonymousAuthenticationToken));
        attributes.put("user", user);
        attributes.put("pageTitle", pageTitle);
        return attributes;
    }

    private List<InsightsResponse> mapToInsightResponseList(List<CategoryInsightsResponse> categoryInsightsResponses) {
        return categoryInsightsResponses.stream()
                .map(insightMapper::categoryInsightResponseToInsightResponse)
                .toList();
    }

    private List<InsightBudgetResponse> mapToInsightBudgetResponse(List<CategoryInsightsResponse> categoryInsights, Map<FrequencyResponse, BigDecimal> frequencyToBudget) {
        return categoryInsights.stream().map(
                insightMapper::categoryInsightResponseToInsightBudgetResponse
        ).toList();
    }

    private static Map<YearMonth, List<InsightsResponse>> groupInsightsByDate(List<InsightsResponse> insightList) {
        return insightList.stream()
                .collect(Collectors.groupingBy(
                        InsightsResponse::yearMonth,
                        LinkedHashMap::new,
                        Collectors.toList()
                ));
    }

    public String getPageLinkUrl(Integer pageNumber) {
        String dashboardUrl = this.pageUrlMapping.get("dashboard").path();
        return String.format("%s?pageNumber=%d", dashboardUrl, pageNumber);
    }

    public @NonNull Map<String, Object> getAttributesForExpenses(Integer pageNumber, List<ExpenseResponse> expenses) {
        Map<YearMonth, List<InsightsResponse>> groupedAndFormattedInsights = groupInsightsByDate(
                mapToInsightResponseList(insightService.getAllInsights())
        );

        Map<String, Object> modelAttributes = new HashMap<>(getBaseAttributes("Main"));
        modelAttributes.putAll(Map.of(
                "expenses", expenses,
                "frequencies", frequencyService.getAllFrequencies(),
                "categories", categoryService.getAllCategories(),
                "insights", groupedAndFormattedInsights,
                "budgets", budgetService.getAll(),
                "pageNumber", pageNumber,
                "nextPageUrl", getPageLinkUrl(pageNumber+1),
                "previousPageUrl", getPageLinkUrl(pageNumber-1),
                "budgetRequest", new BudgetRequest(null, null, null, null)
        ));

        return modelAttributes;
    }

    public Map<String, Object> getAttributesForBudget(List<CategoryInsightsResponse>  categoryInsights, Map<FrequencyResponse, BigDecimal> frequencyToBudget, String yearMonth, CategoryResponse categoryResponse ) {
        String pageTitle = String.format("%s budgets", categoryResponse.name());
        Map<String, Object> modelAttributes = new HashMap<>(getBaseAttributes(pageTitle));
        modelAttributes.putAll(Map.of(
                "insights", mapToInsightResponseList(categoryInsights),
                "budgets", mapToInsightBudgetResponse(categoryInsights, frequencyToBudget),
                "yearMonth", yearMonth,
                "frequencies", frequencyService.getAllFrequencies(),
                "categories", List.of(categoryResponse),
                "budgetRequest", new BudgetRequest(null, null, null, null)
        ));
        return modelAttributes;
    }
}
