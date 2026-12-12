package mft.finance.service;

import mft.finance.model.FiscalPeriod;
import mft.finance.repository.FiscalPeriodRepository;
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
    public FiscalPeriod findById(UUID id) {
        return fiscalPeriodRepository.findById(id).orElseThrow(() -> new RuntimeException("FiscalPeriod Not Found"));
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

    public void deleteById(UUID id) {
        findById(id);
        fiscalPeriodRepository.deleteById(id);
    }
}
