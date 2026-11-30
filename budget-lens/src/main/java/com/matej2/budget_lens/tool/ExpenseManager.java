package com.matej2.budget_lens.tool;

import com.matej2.budget_lens.model.response.ExpenseResponse;
import com.matej2.budget_lens.service.domain.ExpenseTrackingService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.util.List;

@RequiredArgsConstructor
public class ExpenseManager {
    private final ExpenseTrackingService expenseTrackingService;
    @Tool(description = "Get a page and number of expenses for date range")
    public List<ExpenseResponse> getExpensesForDateRange(
            @ToolParam(description = "Page for expense list pagination)") Integer page,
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
}
