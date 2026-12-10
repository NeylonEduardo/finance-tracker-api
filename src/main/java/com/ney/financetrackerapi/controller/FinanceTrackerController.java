package com.ney.financetrackerapi.controller;

import com.ney.financetrackerapi.application.*;
import com.ney.financetrackerapi.domain.AccountId;
import com.ney.financetrackerapi.domain.CategoryId;
import com.ney.financetrackerapi.dto.*;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Controller
@RequestMapping("/finance")
public class FinanceTrackerController {
    private final CreateAccountUseCase createAccountUseCase;
    private final CreateCategoryUseCase createCategoryUseCase;
    private final CreateTransactionUseCase createTransactionUseCase;
    private final GetAllAccountsUseCase getAllAccountsUseCase;
    private final GetAllCategoriesUseCase getAllCategoriesUseCase;
    private final GetAllTransactionsUseCase getAllTransactionsUseCase;
    private final CalculateTotalAccountBalanceUseCase calculateTotalAccountBalanceUseCase;
    private final DeleteAccountUseCase deleteAccountUseCase;
    private final DeleteCategoryUseCase deleteCategoryUseCase;
    private final UpdateAccountUseCase updateAccountUseCase;

    public FinanceTrackerController(CreateAccountUseCase createAccountUseCase, GetAllAccountsUseCase getAllAccountsUseCase, CreateCategoryUseCase createCategoryUseCase, GetAllCategoriesUseCase getAllCategoriesUseCase, CreateTransactionUseCase createTransactionUseCase, GetAllTransactionsUseCase getAllTransactionsUseCase, CalculateTotalAccountBalanceUseCase calculateTotalAccountBalanceUseCase, DeleteAccountUseCase deleteAccountUseCase, DeleteCategoryUseCase deleteCategoryUseCase, UpdateAccountUseCase updateAccountUseCase) {
        this.createAccountUseCase = createAccountUseCase;
        this.getAllAccountsUseCase = getAllAccountsUseCase;
        this.createCategoryUseCase = createCategoryUseCase;
        this.getAllCategoriesUseCase = getAllCategoriesUseCase;
        this.createTransactionUseCase = createTransactionUseCase;
        this.getAllTransactionsUseCase = getAllTransactionsUseCase;
        this.calculateTotalAccountBalanceUseCase = calculateTotalAccountBalanceUseCase;
        this.deleteAccountUseCase = deleteAccountUseCase;
        this.deleteCategoryUseCase = deleteCategoryUseCase;
        this.updateAccountUseCase = updateAccountUseCase;
    }

    @PostMapping("/account")
    public ResponseEntity<AccountOutput> createAccount(@RequestBody @Valid AccountRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(createAccountUseCase.execute(request));
    }

    @PostMapping("/category")
    public ResponseEntity<CategoryOutput> createCategory(@RequestBody @Valid CategoryRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(createCategoryUseCase.execute(request));
    }

    @PostMapping("/transaction")
    public ResponseEntity<TransactionOutput> createTransaction(@RequestBody @Valid TransactionRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(createTransactionUseCase.execute(request));
    }

    @GetMapping("/accounts")
    public ResponseEntity<PageResponse<AccountOutput>> getAllAccounts(@RequestParam(defaultValue = "NAME") String sortBy, Pageable pageable) {
        return ResponseEntity
                .ok()
                .body(PageResponse.from(getAllAccountsUseCase.execute(sortBy, pageable)));
    }

    @GetMapping("/categories")
    public ResponseEntity<PageResponse<CategoryOutput>> getAllCategories(@RequestParam(defaultValue = "NAME") String sortBy, Pageable pageable) {
        return ResponseEntity
                .ok()
                .body(PageResponse.from(getAllCategoriesUseCase.execute(sortBy, pageable)));
    }

    @GetMapping("/transactions")
    public ResponseEntity<PageResponse<TransactionOutput>> getAllTransaction(Pageable pageable, @RequestParam(defaultValue = "description") String sortBy) {
        return ResponseEntity
                .ok()
                .body(PageResponse.from(getAllTransactionsUseCase.execute(pageable, sortBy)));
    }

    @GetMapping("/balance/{id}")
    public ResponseEntity<AccountBalanceOutput> calculateAccountBalance(@PathVariable UUID id) {
        return ResponseEntity.ok(
                calculateTotalAccountBalanceUseCase.execute(new AccountId(id))
        );
    }

    @DeleteMapping("/account/{id}")
    public ResponseEntity<Void> deleteAccount(@PathVariable UUID id) {
        deleteAccountUseCase.execute(new AccountId(id));

        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/category/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable UUID id) {
        deleteCategoryUseCase.execute(new CategoryId(id));

        return ResponseEntity.noContent().build();
    }

    @PutMapping("/account/{id}")
    public ResponseEntity<AccountOutput> updateAccount(@PathVariable UUID id, @RequestBody @Valid UpdateAccountRequest request) {
        return ResponseEntity.ok(updateAccountUseCase.execute(new AccountId(id), request));
    }
}
