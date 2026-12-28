package mft.finance.controller;

import jakarta.validation.Valid;
import mft.finance.dto.request.JournalEntryLineRequest;
import mft.finance.dto.response.JournalEntryLineResponse;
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
    public ResponseEntity<List<JournalEntryLineResponse>> findAll() {
        return ResponseEntity.ok(journalEntryLineService.findAll());
    }

    @GetMapping
    public ResponseEntity<JournalEntryLineResponse> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String active) {
        return ResponseEntity.ok((JournalEntryLineResponse) journalEntryLineService.findAll(page, size, active));
    }

    // ========================================
    // GET BY ID
    // ========================================

    @GetMapping("/{id}")
    public ResponseEntity<JournalEntryLineResponse> findById(@PathVariable UUID id) {
        return ResponseEntity.ok(journalEntryLineService.findById(id));
    }
    // ========================================
    // POST
    // ========================================

    @PostMapping
    public ResponseEntity<JournalEntryLineResponse> create(@Valid @RequestBody JournalEntryLineRequest journalEntryLineRequest) {
        return ResponseEntity.ok(journalEntryLineService.create(journalEntryLineRequest));
    }

    // ========================================
    // PUT
    // ========================================

    @PutMapping("/{id}")
    public ResponseEntity<JournalEntryLineResponse> update(@PathVariable UUID id, @Valid @RequestBody JournalEntryLineRequest journalEntryLineRequest) {
        return ResponseEntity.ok(journalEntryLineService.update(id, journalEntryLineRequest));
    }
    // ========================================
    // PATCH
    // ========================================

    @PatchMapping("/{id}")
    public ResponseEntity<JournalEntryLineResponse> patch(@PathVariable UUID id, @Valid @RequestBody JournalEntryLineRequest journalEntryLineRequest) {
        return ResponseEntity.ok(journalEntryLineService.patch(id, journalEntryLineRequest));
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
