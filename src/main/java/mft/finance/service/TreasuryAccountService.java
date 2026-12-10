package mft.finance.service;

import mft.finance.model.TreasuryAccount;
import mft.finance.repository.TreasuryAccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class TreasuryAccountService {
    private final TreasuryAccountRepository treasuryAccountRepository;

    public TreasuryAccountService(TreasuryAccountRepository treasuryAccountRepository) {
        this.treasuryAccountRepository = treasuryAccountRepository;
    }

    @Transactional(readOnly = true)
    public List<TreasuryAccount> findAll() {
        return treasuryAccountRepository.findAll();
    }

    @Transactional(readOnly = true)
    public TreasuryAccount findById(UUID id) {
        return treasuryAccountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("TreasuryAccount Not Found"));
    }

    public TreasuryAccount create(TreasuryAccount treasuryAccount) {
        treasuryAccountRepository.save(treasuryAccount);
        return  treasuryAccount;
    }

    public TreasuryAccount update(UUID id,TreasuryAccount treasuryAccount) {
        findById(id);
        treasuryAccountRepository.save(treasuryAccount);
        return  treasuryAccount;
    }

    public  void deleteById(UUID id) {
        findById(id);
        treasuryAccountRepository.deleteById(id);
    }

    public TreasuryAccount findById(Long treasuryAccountId) {
        return null;
    }
}
