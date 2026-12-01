package com.matej2.budget_lens.config;

import com.matej2.budget_lens.service.domain.BudgetService;
import com.matej2.budget_lens.service.domain.CategoryService;
import com.matej2.budget_lens.service.domain.ExpenseTrackingService;
import com.matej2.budget_lens.tool.ExpenseManager;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class McpConfig {
    @Bean
    ToolCallbackProvider authorTools(
            ExpenseTrackingService expenseTrackingService,
            CategoryService categoryService,
            BudgetService budgetService
    ) {
        return MethodToolCallbackProvider
                .builder()
                .toolObjects(new ExpenseManager(
                        expenseTrackingService,
                        categoryService,
                        budgetService))
                .build();
    }
}
