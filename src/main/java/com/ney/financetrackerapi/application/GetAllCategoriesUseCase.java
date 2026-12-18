package com.ney.financetrackerapi.application;

import com.ney.financetrackerapi.dto.CategoryOutput;
import com.ney.financetrackerapi.repository.CategoryRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class GetAllCategoriesUseCase {
    private final CategoryRepository repository;

    public GetAllCategoriesUseCase(CategoryRepository repository) {
        this.repository = repository;
    }

    public Page<CategoryOutput> execute(String sortBy, Pageable pageable) {
        Sort sortCategory = switch (sortBy.toUpperCase()) {
            case "NAME" -> Sort.by("name").and(Sort.by("type"));
            case "TYPE" -> Sort.by("type").and(Sort.by("name"));

            default -> throw new IllegalStateException("Unexpected value: " + sortBy);
        };

        PageRequest categoryPage = PageRequest.of(
                pageable.getPageNumber(),
                pageable.getPageSize(),
                sortCategory
        );

        return repository.findAll(categoryPage).map(CategoryOutput::from);
    }
}
