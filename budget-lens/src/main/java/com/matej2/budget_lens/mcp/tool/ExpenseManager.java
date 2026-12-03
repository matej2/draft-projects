package com.matej2.budget_lens.mcp.tool;

import com.matej2.budget_lens.model.request.BudgetRequest;
import com.matej2.budget_lens.model.response.CategoryInsightsResponse;
import com.matej2.budget_lens.model.response.CategoryResponse;
import com.matej2.budget_lens.model.response.ExpenseResponse;
import com.matej2.budget_lens.service.domain.BudgetService;
import com.matej2.budget_lens.service.domain.CategoryService;
import com.matej2.budget_lens.service.domain.ExpenseTrackingService;
import com.matej2.budget_lens.service.domain.InsightService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.util.List;

@Component
@RequiredArgsConstructor
public class ExpenseManager {
    private final ExpenseTrackingService expenseTrackingService;
    private final CategoryService categoryService;
    private final BudgetService budgetService;
    private final InsightService insightService;

    private final DateTimeFormatter yearMonthFormatter;

    @Tool(description = "Get expenses where expense date is between start date and end date")
    public List<ExpenseResponse> getExpensesForDateRange(
            @ToolParam(description = "Page for expense list pagination. Starting with 0") Integer page,
            @ToolParam(description = "Item count for expense list pagination") Integer perPage,
            @ToolParam(description = "First date for date range in dd-MM-yyyy format (e.g. 30-11-2026)")
            String startDate,
            @ToolParam(description = "Second date for date range in dd-MM-yyyy format (e.g. 30-11-2026)")
            String endDate) {

        DateTimeFormatter formatter = DateTimeFormatter
                .ofPattern("dd-MM-uuuu")
                .withResolverStyle(ResolverStyle.STRICT);

        LocalDate localDateStart = LocalDate.parse(startDate, formatter);
        LocalDate localDateEnd = LocalDate.parse(endDate, formatter);

        return expenseTrackingService.getExpenseByDate(localDateStart, localDateEnd, page, perPage);
    }

    @Tool(description = "Get all categories")
    public List<CategoryResponse> getCategories() {
        return categoryService.getAllCategories();
    }

    @Tool(description = "Save a new budget")
    public void saveBudget(
            @ToolParam(description = "Description for budget, constructed using month and category descriptor or any unique expense notes.") String note,
            @ToolParam(description = "Suggested  budget quota for category") BigDecimal quota,
            @ToolParam(description = "Category id from category list") Integer categoryId,
            @ToolParam(description = "Frequency of budget. One of (id, description): (1, 'Yearly'), (2, 'Monthly'), (3, 'Weekly'), (4, 'Daily')") Integer frequencyId
    ) {
        BudgetRequest budgetRequest = new BudgetRequest(
                note,
                quota,
                categoryId,
                frequencyId
        );
        budgetService.save(budgetRequest);
    }

    @Tool(description = "Get expense insights for month of the year and category. Insights are updated every 15 minutes, it might not provide real time data.")
    public List<CategoryInsightsResponse> getInsights(
            @ToolParam(description = "Year and month (e.g. 2026-11)") String yearMonth,
            @ToolParam(description = "Category id") Integer categoryId
    ) {
        YearMonth expenseYearMonth = YearMonth.parse(yearMonth, yearMonthFormatter);
        CategoryResponse categoryResponse = new CategoryResponse(categoryId, "");

        return insightService.getInsightByYearMonthAndCategory(expenseYearMonth, categoryResponse);
    }
}
