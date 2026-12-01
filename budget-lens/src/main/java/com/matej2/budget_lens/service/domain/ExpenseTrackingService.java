package com.matej2.budget_lens.service.domain;

import com.matej2.budget_lens.mapper.ExpenseMapper;
import com.matej2.budget_lens.model.entity.Expense;
import com.matej2.budget_lens.model.integration.AiCategorizationResponse;
import com.matej2.budget_lens.model.request.ExpenseRequest;
import com.matej2.budget_lens.model.response.ExpenseResponse;
import com.matej2.budget_lens.repository.domain.CategoryRepository;
import com.matej2.budget_lens.repository.domain.ExpenseRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class ExpenseTrackingService {
    private final ExpenseRepository expenseRepository;
    private final ExpenseMapper expenseMapper = ExpenseMapper.INSTANCE;

    private final CategoryRepository  categoryRepository;

    @Transactional
    public synchronized void addExpense(ExpenseRequest expense){

        Expense existingExpense = expenseMapper.expenseRequestToExpense(expense);
        this.expenseRepository.save(expenseMapper.expenseRequestToExpense(expense));

        log.info("Saved expense: {}", existingExpense.getNote());
    }

    public synchronized List<ExpenseResponse> getExpenseList(Pageable pageable) {
        return this.expenseRepository.findAll(pageable).stream()
                .map(expenseMapper::expenseToExpenseResponse)
                .toList();
    }

    public List<ExpenseResponse> getExpenseListDisplay(Pageable pageable) {
        return this.expenseRepository.findAll(pageable).stream()
                .map(expenseMapper::expenseToExpenseResponseDisplay)
                .toList();
    }

    @Transactional
    public synchronized void updateExpense(Integer expenseId, ExpenseRequest expenseRequest) {
        Expense mappedExpense = expenseMapper.expenseRequestToExpense(expenseRequest);

        mappedExpense.setId(expenseId);

        this.expenseRepository.save(mappedExpense);
        log.info("Updated expense: {}", mappedExpense.getNote());
    }

    public List<ExpenseResponse> getExpenseByDate(LocalDate startDate, LocalDate endDate, Integer pageNumber, Integer perPage) {
        PageRequest page = PageRequest.of(pageNumber, perPage);
        return this.getExpenseByDate(startDate, endDate, page);
    }

    public List<ExpenseResponse> getExpenseByDate(LocalDate startDate, LocalDate endDate, Pageable pageable) {
        List<Expense> filteredExpense = this.expenseRepository.findByExpenseDateBetween(startDate, endDate, pageable).getContent();

        return filteredExpense.stream().map(expenseMapper::expenseToExpenseResponse).toList();
    }

    public ExpenseResponse getExpenseById(Integer id) {
        return this.expenseRepository.findById(id).stream().map(expenseMapper::expenseToExpenseResponse).findFirst().orElseThrow();
    }

    @Transactional
    public synchronized void deleteExpense(Integer id) {
        expenseRepository.deleteById(id);
        log.info("Delete expense with id: {}", id);
    }

    public Expense applyAiCategorization(AiCategorizationResponse expenseRequest) {

        return expenseRepository.findById(expenseRequest.expenseId()).orElseThrow();
    }
}
