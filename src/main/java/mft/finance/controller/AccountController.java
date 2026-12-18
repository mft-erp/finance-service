package mft.finance.controller;


import jakarta.validation.Valid;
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
    public ResponseEntity<List<Account>> findAll() {
        return ResponseEntity.ok(accountService.findAll());
    }

    @GetMapping
    public ResponseEntity<Account> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String active) {
        return ResponseEntity.ok((Account) accountService.findAll(page, size, active));
    }

    // ========================================
    // GET BY ID
    // ========================================
    @GetMapping("/{id}")
    public ResponseEntity<Account> findById(@PathVariable UUID id) {
        return ResponseEntity.ok(accountService.findById(id));
    }

    // ========================================
    // POST
    // ========================================

    @PostMapping
    public ResponseEntity<Account> create(@Valid @RequestBody Account account) {
        return ResponseEntity.ok(accountService.create(account));
    }

    // ========================================
    // PUT
    // ========================================
    @PutMapping("/{id}")
    public ResponseEntity<Account> update(@PathVariable UUID id, @Valid @RequestBody Account account) {
        return ResponseEntity.ok(accountService.update(id, account));
    }

    // ========================================
    // PATCH
    // ========================================

    @PatchMapping("/{id}")
    public ResponseEntity<Account> patch(@PathVariable UUID id, @Valid @RequestBody Account account) {
        return ResponseEntity.ok(accountService.patch(id, account));
    }

    // ========================================
    // DELETE
    // ========================================

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        accountService.findById(id);
        return ResponseEntity
                .noContent()
                .build();
    }
}

