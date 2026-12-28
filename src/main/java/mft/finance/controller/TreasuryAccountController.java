package mft.finance.controller;

import jakarta.validation.Valid;
import mft.finance.dto.request.TreasuryAccountRequest;
import mft.finance.dto.response.TreasuryAccountResponse;
import mft.finance.service.TreasuryAccountService;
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
    public ResponseEntity<List<TreasuryAccountResponse>> findAll(){
        return  ResponseEntity.ok(treasuryAccountService.findAll());
    }

    @GetMapping
    public ResponseEntity<TreasuryAccountResponse> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sortField){
        return ResponseEntity.ok((TreasuryAccountResponse) treasuryAccountService.findAll(page, size , sortField));
    }

    // ========================================
    // GET BY ID
    // ========================================

    @GetMapping("/{id}")
    public ResponseEntity<TreasuryAccountResponse> findById(@PathVariable UUID id){
        return ResponseEntity.ok(treasuryAccountService.findById(id));
    }

    // ========================================
    // POST
    // ========================================

    @PostMapping
    public ResponseEntity<TreasuryAccountResponse> create(@Valid @RequestBody TreasuryAccountRequest treasuryAccount){
        return ResponseEntity.ok( treasuryAccountService.create(treasuryAccount));
    }

    // ========================================
    // PUT
    // ========================================

    @PutMapping("/{id}")
    public ResponseEntity<TreasuryAccountResponse> update(@PathVariable UUID id, @Valid @RequestBody TreasuryAccountRequest treasuryAccount){
        return ResponseEntity.ok(treasuryAccountService.update(id, treasuryAccount));
    }

    // ========================================
    // PATCH
    // ========================================

    @PatchMapping("/{id}")
    public ResponseEntity<TreasuryAccountResponse> patch(@PathVariable UUID id, @Valid @RequestBody TreasuryAccountRequest treasuryAccount){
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
