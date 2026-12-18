package com.ney.financetrackerapi.application;

import com.ney.financetrackerapi.dto.AccountOutput;
import com.ney.financetrackerapi.repository.AccountRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class GetAllAccountsUseCase {
    AccountRepository repository;

    public GetAllAccountsUseCase(AccountRepository repository) {
        this.repository = repository;
    }

    public Page<AccountOutput> execute(String sortBy, Pageable pageable) {
        Sort sortAccount = switch (sortBy.toUpperCase()) {
            case "NAME" -> Sort.by("name").and(Sort.by("type"));
            case "TYPE" -> Sort.by("type").and(Sort.by("accountBalance"));
            case "BALANCE" -> Sort.by("accountBalance").and(Sort.by("name"));

            default -> throw new IllegalStateException("Unexpected value: " + sortBy);
        };

        PageRequest sortPage = PageRequest.of(
                pageable.getPageNumber(),
                pageable.getPageSize(),
                sortAccount
        );

        return repository.findAll(sortPage).map(AccountOutput::from);
    }
}