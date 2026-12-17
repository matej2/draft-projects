package com.matej2.budget_lens.service.domain;

import com.matej2.budget_lens.mapper.ExpenseMapper;
import com.matej2.budget_lens.model.csv.CSVImportRow;
import com.matej2.budget_lens.model.entity.Category;
import com.matej2.budget_lens.model.entity.Expense;
import com.matej2.budget_lens.model.entity.Source;
import com.matej2.budget_lens.model.entity.User;
import com.matej2.budget_lens.repository.UserRepository;
import com.matej2.budget_lens.repository.domain.ExpenseRepository;
import com.matej2.budget_lens.repository.domain.SourceRepository;
import com.matej2.budget_lens.utils.CsvUtils;
import com.matej2.budget_lens.utils.SecurityUtils;
import com.opencsv.CSVReader;
import com.opencsv.bean.CsvToBeanBuilder;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import static com.matej2.budget_lens.utils.CsvUtils.getCsvReader;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class FileProcessorService {
    private final CategoryService categoryService;
    private final ExpenseMapper expenseMapper = ExpenseMapper.INSTANCE;
    private final ExpenseRepository expenseRepository;
    private final SourceRepository sourceRepository;
    private final UserRepository userRepository;

    public void saveExpenseListFromFile(MultipartFile file, Authentication authentication) throws IOException {
        User authenticatedUser = SecurityUtils.toRegisteredUser((org.springframework.security.core.userdetails.User) Objects.requireNonNull(authentication.getPrincipal()));

        User existingUser = Optional.of(userRepository.findByEmail(authenticatedUser.getEmail())).get().orElseThrow();

        if (CsvUtils.hasCSVFormat(file)) {

            List<CSVImportRow> result;

            try(CSVReader reader = getCsvReader(file.getInputStream())) {
                result = new CsvToBeanBuilder<CSVImportRow>(reader)
                        .withType(CSVImportRow.class)
                        .build()
                        .parse();
            }

            Category uncategorizedCategory = this.categoryService.getUncategorizedCategory();

            List<Expense> expenseList = result.stream()
                    .map(r-> {

                        String sourceName = r.getSource();

                        Source source = sourceRepository
                                .findBySourceAndCategory(sourceName, uncategorizedCategory)
                                .orElseGet(() -> {
                                    Source newSource = new Source();
                                    newSource.setSource(sourceName);
                                    newSource.setCategory(uncategorizedCategory);
                                    sourceRepository.save(newSource);
                                    return newSource;
                                });

                        Expense mappedExpense = expenseMapper.csvImportRowToExpense(r);
                        mappedExpense.setSource(source);
                        mappedExpense.setOwner(existingUser);
                        return mappedExpense;
                    })
                    .toList();

            this.expenseRepository.saveAll(expenseList);
        }
        log.info("Imported expense data from file: file name {}, file size {}, content type: {}", file.getOriginalFilename(), file.getSize(), file.getContentType());
    }
}
