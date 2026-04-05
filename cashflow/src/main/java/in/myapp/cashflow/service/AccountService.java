package in.myapp.cashflow.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import in.myapp.cashflow.dto.CashFlowDTOs.AccountResponse;
import in.myapp.cashflow.dto.CashFlowDTOs.BalanceResponse;
import in.myapp.cashflow.entity.Account;
import in.myapp.cashflow.exception.AccountNotFoundException;
import in.myapp.cashflow.repository.AccountRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class AccountService {
	
	private final AccountRepository accountRepository;
	
	

    public AccountService(AccountRepository accountRepository) {
		super();
		this.accountRepository = accountRepository;
	}

	@Transactional(readOnly = true)
    public BalanceResponse getBalance(Long userId) {
        Account a = findByUserId(userId);
        return new BalanceResponse(a.getId(), a.getUserid(), a.getBalance(), LocalDateTime.now());
    }

    @Transactional
    public AccountResponse createAccount(Long id) {
        if (accountRepository.existsByUserid(id)) {
            return toResponse(findByUserId(id));
        }
        
        Account account = new Account();
        account.setUserid(id);
        account.setBalance(BigDecimal.ZERO);
        account.setStatus(true);
        Account saved = accountRepository.save(account);
        return toResponse(saved);
    }

    @Transactional(readOnly = true)
    public AccountResponse getAccountByUserId(Long userId) {
        return toResponse(findByUserId(userId));
    }

    Account findByUserId(Long userId) {
        return accountRepository.findByUserid(userId)
                .orElseThrow(() -> new AccountNotFoundException(
                        "No account for userId: " + userId));
    }

    Account findById(Long accountId) {
        return accountRepository.findById(accountId)
                .orElseThrow(() -> new AccountNotFoundException(
                        "Account not found: " + accountId));
    }

    Account save(Account account) {
        return accountRepository.save(account);
    }

    public AccountResponse toResponse(Account a) {
        AccountResponse r = new AccountResponse();
        r.setId(a.getId());
        r.setUserId(a.getUserid());
        r.setBalance(a.getBalance());
        r.setActive(a.getStatus());
        r.setCreatedAt(a.getCreatedAt());
        return r;
    }

}
