package com.matej2.budget_lens.mapper;

import com.matej2.budget_lens.model.entity.Category;
import com.matej2.budget_lens.model.entity.Source;
import com.matej2.budget_lens.repository.domain.SourceRepository;
import com.matej2.budget_lens.service.domain.CategoryService;
import lombok.RequiredArgsConstructor;
import org.mapstruct.Mapper;
import org.mapstruct.Named;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

@Mapper
@RequiredArgsConstructor
public abstract class CommonMapperUtils {
    private final CategoryService categoryService;
    private final SourceRepository sourceRepository;

    public CommonMapperUtils(SourceRepository sourceRepository, CategoryService categoryService) {
        this.sourceRepository = sourceRepository;
        this.categoryService = categoryService;
    }

    @Named("toBigDecimal")
    static BigDecimal toBigDecimal(Float input) {
        return new BigDecimal(input);
    }

    @Named("toLocalDate")
    static LocalDate toLocalDate(String input) {
        return LocalDate.parse(input);
    }

    @Named("toPercent")
    static Double toPercent(Double input) {
        if (input == null) {
            return null;
        }
        BigDecimal decimalInput = BigDecimal.valueOf(input * 100);
        return CommonMapperUtils.round(0, decimalInput);
    }

    @Named("toTwoDecimals")
    static Double toTwoDecimals(BigDecimal number) {
        return CommonMapperUtils.round(2, number);
    }

    private static Double round(Integer places, BigDecimal number) {
        BigDecimal rounded = number.setScale(places, RoundingMode.HALF_UP);
        return rounded.doubleValue();
    }

    @Named("toSource")
    public Source findOrCreateSource(String sourceName) {
        return sourceRepository.findBySource(sourceName)
                .orElseGet(() -> {
                    Category uncategorizedCategory = this.categoryService.getUncategorizedCategory();

                    Source source = new Source();
                    source.setSource(sourceName);

                    source.setCategory(uncategorizedCategory);

                    return sourceRepository.save(source);
                });
    }

}
