package mft.finance.service;

import mft.finance.model.FiscalPeriod;
import mft.finance.model.TreasuryAccount;
import mft.finance.repository.FiscalPeriodRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class FiscalPeriodService {
    private final FiscalPeriodRepository fiscalPeriodRepository;

    public FiscalPeriodService(FiscalPeriodRepository fiscalPeriodRepository) {
        this.fiscalPeriodRepository = fiscalPeriodRepository;
    }

    @Transactional(readOnly = true)
    public List<FiscalPeriod> findAll() {
        return fiscalPeriodRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Page<FiscalPeriod> findAll(int page, int size, String sortField){
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(sortField));
        return fiscalPeriodRepository.findAll(pageable);
    }

    @Transactional(readOnly = true)
    public FiscalPeriod findById(UUID id) {
        return fiscalPeriodRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("FiscalPeriod Not Found"));
    }

    public FiscalPeriod create(FiscalPeriod fiscalPeriod) {
        fiscalPeriodRepository.save(fiscalPeriod);
        return fiscalPeriod;
    }

    public FiscalPeriod update(UUID id, FiscalPeriod fiscalPeriod) {
        findById(id);
        fiscalPeriodRepository.save(fiscalPeriod);
        return fiscalPeriod;
    }

    public FiscalPeriod patch(UUID id, FiscalPeriod fiscalPeriod) {
        findById(id);
        return fiscalPeriodRepository.save(fiscalPeriod);
    }

    public void deleteById(UUID id) {
        findById(id);
        fiscalPeriodRepository.deleteById(id);
    }
}
