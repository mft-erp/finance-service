package mft.finance.controller;

import jakarta.validation.Valid;
import mft.finance.dto.request.FiscalPeriodRequest;
import mft.finance.dto.response.FiscalPeriodResponse;
import mft.finance.model.FiscalPeriod;
import mft.finance.service.FiscalPeriodService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/fiscalPeriods")
public class FiscalPeriodController {

    private final FiscalPeriodService fiscalPeriodService;

    public FiscalPeriodController(FiscalPeriodService fiscalPeriodService) {
        this.fiscalPeriodService = fiscalPeriodService;
    }

    // ========================================
    // GET ALL
    // ========================================

    @GetMapping
    public ResponseEntity<List<FiscalPeriodResponse>> findAll(){
        return  ResponseEntity.ok(fiscalPeriodService.findAll());
    }

    @GetMapping
    public ResponseEntity<FiscalPeriodResponse> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sortField){
        return ResponseEntity.ok((FiscalPeriodResponse) fiscalPeriodService.findAll(page, size , sortField));
    }

    // ========================================
    // GET BY ID
    // ========================================

    @GetMapping("/{id}")
    public ResponseEntity<FiscalPeriodResponse> findById(@PathVariable UUID id){
        return ResponseEntity.ok(fiscalPeriodService.findById(id));
    }

    // ========================================
    // POST
    // ========================================

    @PostMapping
    public ResponseEntity<FiscalPeriodResponse> create(@Valid @RequestBody FiscalPeriodRequest fiscalPeriod){
        return ResponseEntity.ok( fiscalPeriodService.create(fiscalPeriod));
    }

    // ========================================
    // PUT
    // ========================================

    @PutMapping("/{id}")
    public ResponseEntity<FiscalPeriodResponse> update(@PathVariable UUID id, @Valid @RequestBody FiscalPeriodRequest fiscalPeriod){
        return ResponseEntity.ok(fiscalPeriodService.update(id, fiscalPeriod));
    }

    // ========================================
    // PATCH
    // ========================================

    @PatchMapping("/{id}")
    public ResponseEntity<FiscalPeriodResponse> patch(@PathVariable UUID id, @Valid @RequestBody FiscalPeriodRequest fiscalPeriod){
        return  ResponseEntity.ok(fiscalPeriodService.patch(id, fiscalPeriod));
    }

    // ========================================
    // DELETE
    // ========================================

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id){
        fiscalPeriodService.deleteById(id);
        return ResponseEntity
                .noContent()
                .build();
    }
}
