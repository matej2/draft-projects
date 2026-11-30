package com.matej2.budget_lens.config;

import com.matej2.budget_lens.service.domain.ExpenseTrackingService;
import com.matej2.budget_lens.tool.ExpenseManager;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class McpConfig {
    @Bean
    ToolCallbackProvider authorTools(ExpenseTrackingService expenseTrackingService) {
        return MethodToolCallbackProvider
                .builder()
                .toolObjects(new ExpenseManager(expenseTrackingService))
                .build();
    }
}
