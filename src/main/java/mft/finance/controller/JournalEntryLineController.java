package mft.finance.controller;

import jakarta.validation.Valid;
import mft.finance.model.JournalEntryLine;
import mft.finance.service.JournalEntryLineService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/journalEntryLines")
public class JournalEntryLineController {

    private final JournalEntryLineService journalEntryLineService;

    public JournalEntryLineController(JournalEntryLineService journalEntryLineService) {
        this.journalEntryLineService = journalEntryLineService;
    }

    // ========================================
    // GET ALL
    // ========================================

    @GetMapping
    public ResponseEntity<List<JournalEntryLine>> findAll() {
        return ResponseEntity.ok(journalEntryLineService.findAll());
    }

    @GetMapping
    public ResponseEntity<JournalEntryLine> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String active) {
        return ResponseEntity.ok((JournalEntryLine) journalEntryLineService.findAll(page, size, active));
    }

    // ========================================
    // GET BY ID
    // ========================================

    @GetMapping("/{id}")
    public ResponseEntity<JournalEntryLine> findById(@PathVariable UUID id) {
        return ResponseEntity.ok(journalEntryLineService.findById(id));
    }
    // ========================================
    // POST
    // ========================================

    @PostMapping
    public ResponseEntity<JournalEntryLine> create(@Valid @RequestBody JournalEntryLine journalEntryLine) {
        return ResponseEntity.ok(journalEntryLineService.create(journalEntryLine));
    }

    // ========================================
    // PUT
    // ========================================

    @PutMapping("/{id}")
    public ResponseEntity<JournalEntryLine> update(@PathVariable UUID id, @Valid @RequestBody JournalEntryLine journalEntryLine) {
        return ResponseEntity.ok(journalEntryLineService.update(id, journalEntryLine));
    }
    // ========================================
    // PATCH
    // ========================================

    @PatchMapping("/{id}")
    public ResponseEntity<JournalEntryLine> patch(@PathVariable UUID id, @Valid @RequestBody JournalEntryLine journalEntryLine) {
        return ResponseEntity.ok(journalEntryLineService.patch(id, journalEntryLine));
    }

    // ========================================
    // DELETE
    // ========================================

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        journalEntryLineService.deleteById(id);
        return ResponseEntity
                .noContent()
                .build();
    }

}
