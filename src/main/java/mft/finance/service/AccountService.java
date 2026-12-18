package mft.finance.service;

import mft.finance.model.Account;
import mft.finance.repository.AccountRepository;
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
public class AccountService {
    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Transactional(readOnly = true)
    public List<Account> findAll() {
        return accountRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Page<Account> findAll(int page, int size, String sortField) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(sortField));
        return accountRepository.findAll(pageable);
    }

    @Transactional(readOnly = true)
    public Account findById(UUID id) {
        return accountRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Account not found"));
    }

    public Account create(Account account) {
        accountRepository.save(account);
        return account;
    }

    public Account update(UUID id, Account account) {
        findById(id);
        accountRepository.save(account);
        return account;
    }

    public Account patch(UUID id, Account account) {
        findById(id);
        accountRepository.save(account);
        return account;
    }

    public void deleteById(UUID id) {
        findById(id);
        accountRepository.deleteById(id);
    }
}
