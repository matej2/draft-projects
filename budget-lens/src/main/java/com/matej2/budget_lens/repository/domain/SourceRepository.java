package com.matej2.budget_lens.repository.domain;

import com.matej2.budget_lens.model.entity.Category;
import com.matej2.budget_lens.model.entity.Source;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SourceRepository extends JpaRepository<Source, Integer> {

    Optional<Source> findBySourceAndCategory(
            String source,
            Category category
    );
}