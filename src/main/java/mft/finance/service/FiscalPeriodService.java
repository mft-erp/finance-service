package mft.finance.service;

import mft.finance.dto.request.FiscalPeriodRequest;
import mft.finance.dto.response.FiscalPeriodResponse;
import mft.finance.mapper.FiscalPeriodMapper;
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
    private final FiscalPeriodMapper fiscalPeriodMapper;

    public FiscalPeriodService(FiscalPeriodRepository fiscalPeriodRepository, FiscalPeriodMapper fiscalPeriodMapper) {
        this.fiscalPeriodRepository = fiscalPeriodRepository;
        this.fiscalPeriodMapper = fiscalPeriodMapper;
    }

    @Transactional(readOnly = true)
    public List<FiscalPeriodResponse> findAll() {
        return fiscalPeriodMapper.toDtoList(fiscalPeriodRepository.findAll());
    }

    @Transactional(readOnly = true)
    public Page<FiscalPeriodResponse> findAll(int page, int size, String sortField){
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(sortField));
        return fiscalPeriodRepository.findAll(pageable).map(fiscalPeriodMapper::toDto);
    }

    @Transactional(readOnly = true)
    public FiscalPeriodResponse findById(UUID id) {
        return fiscalPeriodMapper.toDto(getFiscalPeriod(id));
    }

    public FiscalPeriodResponse create(FiscalPeriodRequest request) {
        FiscalPeriod fiscalPeriod = fiscalPeriodMapper.toEntity(request);
        return  fiscalPeriodMapper.toDto(fiscalPeriodRepository.save(fiscalPeriod));
    }

    public FiscalPeriodResponse update(UUID id, FiscalPeriodRequest request) {
        FiscalPeriod  period = getFiscalPeriod(id);
        fiscalPeriodMapper.updateEntity(request,period);
        return   fiscalPeriodMapper.toDto(fiscalPeriodRepository.save(period));

    }

    public FiscalPeriodResponse patch(UUID id, FiscalPeriodRequest request) {
       return update(id, request);
    }

    public void deleteById(UUID id) {
        fiscalPeriodRepository.delete(getFiscalPeriod(id));
    }

    private FiscalPeriod getFiscalPeriod(UUID id){
        return fiscalPeriodRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("FiscalPeriod Not Found"));
    }
}
