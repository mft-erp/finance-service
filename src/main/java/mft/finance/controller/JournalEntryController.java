package mft.finance.controller;

import jakarta.validation.Valid;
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

    public ResponseEntity<List<JournalEntry>> findAll() {
        return ResponseEntity.ok(journalEntryService.findAll());
    }

    @GetMapping
    public ResponseEntity<JournalEntry> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String active) {
        return ResponseEntity.ok((JournalEntry) journalEntryService.findAll(page, size, active));
    }

    // ========================================
    // GET BY ID
    // ========================================

    @GetMapping
    public ResponseEntity<JournalEntry> findById(@PathVariable UUID id) {
        return ResponseEntity.ok(journalEntryService.findById(id));
    }

    // ========================================
    // POST
    // ========================================

    @PostMapping
    public ResponseEntity<JournalEntry> create(@Valid @RequestBody JournalEntry journalEntry) {
        return ResponseEntity.ok(journalEntryService.create(journalEntry));
    }

    // ========================================
    // PUT
    // ========================================

    @PutMapping("/{id}")
    public ResponseEntity<JournalEntry> update(@PathVariable UUID id, @Valid @RequestBody JournalEntry journalEntry) {
        return ResponseEntity.ok(journalEntryService.update(id, journalEntry));
    }

    // ========================================
    // PATCH
    // ========================================

    @PatchMapping("/{id}")
    public ResponseEntity<JournalEntry> patch(@PathVariable UUID id, @Valid @RequestBody JournalEntry journalEntry) {
        return ResponseEntity.ok(journalEntryService.patch(id, journalEntry));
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
