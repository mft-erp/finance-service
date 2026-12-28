package mft.finance.service;

import mft.finance.dto.request.TreasuryAccountRequest;
import mft.finance.dto.response.TreasuryAccountResponse;
import mft.finance.mapper.TreasuryAccountMapper;
import mft.finance.model.TreasuryAccount;
import mft.finance.repository.AccountRepository;
import mft.finance.repository.TreasuryAccountRepository;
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
public class TreasuryAccountService {
    private final TreasuryAccountRepository treasuryAccountRepository;
    private final TreasuryAccountMapper treasuryAccountMapper;
    private final AccountRepository accountRepository;

    public TreasuryAccountService(TreasuryAccountRepository treasuryAccountRepository, TreasuryAccountMapper treasuryAccountMapper, AccountRepository accountRepository) {
        this.treasuryAccountRepository = treasuryAccountRepository;
        this.treasuryAccountMapper = treasuryAccountMapper;
        this.accountRepository = accountRepository;
    }

    @Transactional(readOnly = true)
    public List<TreasuryAccountResponse> findAll() {
        return treasuryAccountMapper.toDtoList(treasuryAccountRepository.findAll());
    }

    @Transactional(readOnly = true)
    public Page<TreasuryAccountResponse> findAll(int page, int size, String sortField){
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(sortField));
        return treasuryAccountRepository.findAll(pageable).map(treasuryAccountMapper::toDto);
    }

    @Transactional(readOnly = true)
    public TreasuryAccountResponse findById(UUID id) {
        return treasuryAccountMapper.toDto(getTreasuryAccount(id));
    }

    public TreasuryAccountResponse create(TreasuryAccountRequest request) {
        TreasuryAccount treasuryAccount = treasuryAccountMapper.toEntity(request);
        setRelations(treasuryAccount , request);
        return treasuryAccountMapper.toDto(treasuryAccountRepository.save(treasuryAccount));

    }

    public TreasuryAccountResponse update(UUID id,TreasuryAccountRequest request) {
        TreasuryAccount treasuryAccount = getTreasuryAccount(id);
        treasuryAccountMapper.updateEntity(request,treasuryAccount);
        setRelations(treasuryAccount , request);
        return treasuryAccountMapper.toDto(treasuryAccountRepository.save(treasuryAccount));
    }


    public TreasuryAccountResponse patch(UUID id, TreasuryAccountRequest request) {
        return update(id, request);
    }

    public  void deleteById(UUID id) {
       treasuryAccountRepository.delete(getTreasuryAccount(id));
    }

    private TreasuryAccount getTreasuryAccount(UUID id){
        return treasuryAccountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("TreasuryAccount Not Found"));
    }

    private void setRelations(TreasuryAccount treasuryAccount , TreasuryAccountRequest request){
        treasuryAccount.setLedgerAccount(accountRepository.findById(request.getLedgerAccountId())
                .orElseThrow(() -> new RuntimeException("Account Not Found")));
    }
}
