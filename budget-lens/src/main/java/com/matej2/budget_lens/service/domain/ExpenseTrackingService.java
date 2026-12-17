package com.matej2.budget_lens.service.domain;

import com.matej2.budget_lens.mapper.ExpenseMapper;
import com.matej2.budget_lens.model.entity.Expense;
import com.matej2.budget_lens.model.entity.User;
import com.matej2.budget_lens.model.integration.AiCategorizationResponse;
import com.matej2.budget_lens.model.request.ExpenseRequest;
import com.matej2.budget_lens.model.response.ExpenseResponse;
import com.matej2.budget_lens.repository.domain.CategoryRepository;
import com.matej2.budget_lens.repository.domain.ExpenseRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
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

    private User currentUser() {
        return (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    }

    @Transactional
    public synchronized void addExpense(ExpenseRequest expense){

        Expense existingExpense = expenseMapper.expenseRequestToExpense(expense);
        existingExpense.setOwner(currentUser());
        this.expenseRepository.save(existingExpense);

        log.info("Saved expense: {}", existingExpense.getNote());
    }

    public synchronized List<ExpenseResponse> getExpenseList(Pageable pageable) {
        return this.expenseRepository.findAllByOwner(currentUser(), pageable).stream()
                .map(expenseMapper::expenseToExpenseResponse)
                .toList();
    }

    public List<ExpenseResponse> getExpenseListDisplay(Pageable pageable, Authentication authentication) {
        return this.expenseRepository.findAllByOwner((User) authentication.getPrincipal(), pageable).stream()
                .map(expenseMapper::expenseToExpenseResponseDisplay)
                .toList();
    }

    @Transactional
    public synchronized void updateExpense(Integer expenseId, ExpenseRequest expenseRequest) {
        Expense mappedExpense = expenseMapper.expenseRequestToExpense(expenseRequest);
        Expense existing = expenseRepository.findByIdAndOwner(expenseId, currentUser()).orElseThrow();
        mappedExpense.setId(existing.getId());
        mappedExpense.setOwner(existing.getOwner());

        this.expenseRepository.save(mappedExpense);
        log.info("Updated expense: {}", mappedExpense.getNote());
    }

    public List<ExpenseResponse> getExpenseByDate(LocalDate startDate, LocalDate endDate, Integer pageNumber, Integer perPage) {
        PageRequest page = PageRequest.of(pageNumber, perPage);
        return this.getExpenseByDate(startDate, endDate, page);
    }

    public List<ExpenseResponse> getExpenseByDate(LocalDate startDate, LocalDate endDate, Pageable pageable) {
        List<Expense> filteredExpense = this.expenseRepository.findByOwnerAndExpenseDateBetween(currentUser(), startDate, endDate, pageable).getContent();

        return filteredExpense.stream().map(expenseMapper::expenseToExpenseResponse).toList();
    }

    public ExpenseResponse getExpenseById(Integer id) {
        return this.expenseRepository.findByIdAndOwner(id, currentUser()).stream().map(expenseMapper::expenseToExpenseResponse).findFirst().orElseThrow();
    }

    @Transactional
    public synchronized void deleteExpense(Integer id) {
        Expense expense = expenseRepository.findByIdAndOwner(id, currentUser()).orElseThrow();
        expenseRepository.delete(expense);
        log.info("Delete expense with id: {}", id);
    }

    public Expense applyAiCategorization(AiCategorizationResponse expenseRequest) {

        return expenseRepository.findById(expenseRequest.expenseId()).orElseThrow();
    }
}
