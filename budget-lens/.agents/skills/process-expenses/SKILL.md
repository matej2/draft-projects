---
name: process-expenses
description: Loads expenses that occurred in last year, categorize them and save budgets based on categorizations. Run when user mentions "process expenses for last year" or "make an expense report for last year". 
---

# Process expenses

## Instructions

1. Load all categories
2. Load all frequencies from [frequencies.md](../../shared/frequencies.md) 
1. Load expenses for last year
3. Read and analyze expenses. For each expense choose a category for each expense
4. Use MCP tool to save new budgets. Decide what should be the frequency and categories.
5. Return a report that includes how many expenses did you analyze and which budgets did you added


# Common Issues

### MCP Connection Failed

If you see "Connection refused":
1. Verify MCP server is running: Check Settings > Extensions
2. Try reconnecting: Settings > Extensions > [Your Service] >
   Reconnect