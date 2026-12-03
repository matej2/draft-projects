package com.matej2.budget_lens.mcp.prompt;

import org.springframework.ai.mcp.annotation.McpPrompt;
import org.springframework.stereotype.Component;

@Component
public class ExpensePromptProvider {
    @McpPrompt(
            name = "explain-expense",
            description = "Read expense list and explain how expenses can be optimized"
    )
    public String explainExpenseInsights(String text) {
        return String.format("""
                You are a financial advisor. Your client will send you their expenses. Based on this expense list, you will suggest client how to optimize their spending. You will try to find ways to save money. You will try to find expenses that are not required (leisure).
                
                Write response as multiple paragraph, tone of writing should be simple, but detailed. Response should be logically divided into paragraphs, each paragraph should be formed in a way that is easy to read. Only reply with information that can be verified, do not make things up.
                
                <input>
                %s
                </input>
                """, text);
    }
}
