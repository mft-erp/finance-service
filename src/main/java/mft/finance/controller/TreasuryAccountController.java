package mft.finance.controller;

import jakarta.validation.Valid;
import mft.finance.model.TreasuryAccount;
import mft.finance.service.TreasuryAccountService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/treasuryAccounts")
public class TreasuryAccountController {
    private final TreasuryAccountService treasuryAccountService;

    public TreasuryAccountController(TreasuryAccountService treasuryAccountService) {
        this.treasuryAccountService = treasuryAccountService;
    }

    // ========================================
    // GET ALL
    // ========================================

    @GetMapping
    public ResponseEntity<List<TreasuryAccount>> findAll(){
        return  ResponseEntity.ok(treasuryAccountService.findAll());
    }

    @GetMapping
    public ResponseEntity<TreasuryAccount> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String active){
        return ResponseEntity.ok((TreasuryAccount) treasuryAccountService.findAll(page, size , active));
    }

    // ========================================
    // GET BY ID
    // ========================================

    @GetMapping("/{id}")
    public ResponseEntity<TreasuryAccount> findById(@PathVariable UUID id){
        return ResponseEntity.ok(treasuryAccountService.findById(id));
    }

    // ========================================
    // POST
    // ========================================

    @PostMapping
    public ResponseEntity<TreasuryAccount> create(@Valid @RequestBody TreasuryAccount treasuryAccount){
        return ResponseEntity.ok( treasuryAccountService.create(treasuryAccount));
    }

    // ========================================
    // PUT
    // ========================================

    @PutMapping("/{id}")
    public ResponseEntity<TreasuryAccount> update(@PathVariable UUID id, @Valid @RequestBody TreasuryAccount treasuryAccount){
        return ResponseEntity.ok(treasuryAccountService.update(id, treasuryAccount));
    }

    // ========================================
    // PATCH
    // ========================================

    @PatchMapping("/{id}")
    public ResponseEntity<TreasuryAccount> patch(@PathVariable UUID id, @Valid @RequestBody TreasuryAccount treasuryAccount){
        return  ResponseEntity.ok(treasuryAccountService.patch(id, treasuryAccount));
    }

    // ========================================
    // DELETE
    // ========================================

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id){
        treasuryAccountService.deleteById(id);
        return ResponseEntity
                .noContent()
                .build();
    }
}
