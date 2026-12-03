package com.matej2.budget_lens.config;

import com.matej2.budget_lens.mcp.tool.ExpenseManager;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class McpConfig {
    @Bean
    ToolCallbackProvider authorTools(
            ExpenseManager expenseManager
    ) {
        return MethodToolCallbackProvider
                .builder()
                .toolObjects(expenseManager)
                .build();
    }
}
