package mft.finance.controller;


import jakarta.validation.Valid;
import mft.finance.dto.request.AccountRequest;
import mft.finance.dto.response.AccountResponse;
import mft.finance.model.Account;
import mft.finance.service.AccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }
    // ========================================
    // GET ALL
    // ========================================

    @GetMapping
    public ResponseEntity<List<AccountResponse>> findAll() {
        return ResponseEntity.ok(accountService.findAll());
    }

    @GetMapping
    public ResponseEntity<AccountResponse> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String active) {
        return ResponseEntity.ok((AccountResponse) accountService.findAll(page, size, active));
    }

    // ========================================
    // GET BY ID
    // ========================================
    @GetMapping("/{id}")
    public ResponseEntity<AccountResponse> findById(@PathVariable UUID id) {
        return ResponseEntity.ok(accountService.findById(id));
    }

    // ========================================
    // POST
    // ========================================

    @PostMapping
    public ResponseEntity<AccountResponse> create(@Valid @RequestBody AccountRequest accountRequest) {
        return ResponseEntity.ok(accountService.create(accountRequest));
    }

    // ========================================
    // PUT
    // ========================================
    @PutMapping("/{id}")
    public ResponseEntity<AccountResponse> update(@PathVariable UUID id, @Valid @RequestBody AccountRequest accountRequest) {
        return ResponseEntity.ok(accountService.update(id, accountRequest));
    }

    // ========================================
    // PATCH
    // ========================================

    @PatchMapping("/{id}")
    public ResponseEntity<AccountResponse> patch(@PathVariable UUID id, @Valid @RequestBody AccountRequest accountRequest) {
        return ResponseEntity.ok(accountService.patch(id, accountRequest));
    }

    // ========================================
    // DELETE
    // ========================================

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        accountService.deleteById(id);
        return ResponseEntity
                .noContent()
                .build();
    }
}

