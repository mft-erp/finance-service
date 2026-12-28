package mft.finance.service;

import mft.finance.dto.request.AccountRequest;
import mft.finance.dto.response.AccountResponse;
import mft.finance.mapper.AccountMapper;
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
    private final AccountMapper accountMapper;

    public AccountService(AccountRepository accountRepository, AccountMapper accountMapper) {
        this.accountRepository = accountRepository;
        this.accountMapper = accountMapper;
    }

    @Transactional(readOnly = true)
    public List<AccountResponse> findAll() {
        return accountMapper.toDtoList(accountRepository.findAll());
    }

    @Transactional(readOnly = true)
    public Page<AccountResponse> findAll(int page, int size, String sortField) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(sortField));
        return accountRepository.findAll(pageable).map(accountMapper::toDto);
    }

    @Transactional(readOnly = true)
    public AccountResponse findById(UUID id) {
        return accountMapper.toDto(getAccount(id));
    }

    public AccountResponse create(AccountRequest request) {
        Account account = accountMapper.toEntity(request);
        return accountMapper.toDto(accountRepository.save(account));
    }

    public AccountResponse update(UUID id, AccountRequest request) {
        Account account = getAccount(id);
        accountMapper.updateEntity(request, account);
        return accountMapper.toDto(accountRepository.save(account));
    }

    public AccountResponse patch(UUID id, AccountRequest request) {
        return update(id, request);
    }

    public void deleteById(UUID id) {
        accountRepository.delete(getAccount(id));
    }

    private Account getAccount(UUID id) {
        return accountRepository.findById(id)
                .orElseThrow(()
                        -> new RuntimeException("Account not found"));
    }
}
