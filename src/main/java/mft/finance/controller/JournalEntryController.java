package mft.finance.controller;

import jakarta.validation.Valid;
import mft.finance.dto.request.JournalEntryRequest;
import mft.finance.dto.response.JournalEntryResponse;
import mft.finance.model.JournalEntry;
import mft.finance.service.JournalEntryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/journalEntries")
public class JournalEntryController {
    private final JournalEntryService journalEntryService;

    public JournalEntryController(JournalEntryService journalEntryService) {
        this.journalEntryService = journalEntryService;
    }
    // ========================================
    // GET ALL
    // ========================================

    public ResponseEntity<List<JournalEntryResponse>> findAll() {
        return ResponseEntity.ok(journalEntryService.findAll());
    }

    @GetMapping
    public ResponseEntity<JournalEntryResponse> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String active) {
        return ResponseEntity.ok((JournalEntryResponse) journalEntryService.findAll(page, size, active));
    }

    // ========================================
    // GET BY ID
    // ========================================

    @GetMapping
    public ResponseEntity<JournalEntryResponse> findById(@PathVariable UUID id) {
        return ResponseEntity.ok(journalEntryService.findById(id));
    }

    // ========================================
    // POST
    // ========================================

    @PostMapping
    public ResponseEntity<JournalEntryResponse> create(@Valid @RequestBody JournalEntryRequest journalEntryRequest) {
        return ResponseEntity.ok(journalEntryService.create(journalEntryRequest));
    }

    // ========================================
    // PUT
    // ========================================

    @PutMapping("/{id}")
    public ResponseEntity<JournalEntryResponse> update(@PathVariable UUID id, @Valid @RequestBody JournalEntryRequest journalEntryRequest) {
        return ResponseEntity.ok(journalEntryService.update(id, journalEntryRequest));
    }

    // ========================================
    // PATCH
    // ========================================

    @PatchMapping("/{id}")
    public ResponseEntity<JournalEntryResponse> patch(@PathVariable UUID id, @Valid @RequestBody JournalEntryRequest journalEntryRequest) {
        return ResponseEntity.ok(journalEntryService.patch(id, journalEntryRequest));
    }

    // ========================================
    // DELETE
    // ========================================

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        journalEntryService.deleteById(id);
        return ResponseEntity
                .noContent()
                .build();
    }
}
