package in.myapp.cashflow.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import in.myapp.cashflow.dto.CashFlowDTOs.ApprovalRequest;
import in.myapp.cashflow.dto.CashFlowDTOs.InitiateTransactionRequest;
import in.myapp.cashflow.dto.CashFlowDTOs.TransactionResponse;
import in.myapp.cashflow.entity.Account;
import in.myapp.cashflow.entity.ApprovalStatus;
import in.myapp.cashflow.entity.Transaction;
import in.myapp.cashflow.entity.TransactionType;
import in.myapp.cashflow.exception.ApprovalRequiredException;
import in.myapp.cashflow.exception.InsufficientFundsException;
import in.myapp.cashflow.exception.TransactionNotFoundException;
import in.myapp.cashflow.repository.TransactionRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TransactionService {
	
	private final TransactionRepository transactionRepository;
    private final AccountService accountService;

    public TransactionService(TransactionRepository transactionRepository, AccountService accountService) {
		super();
		this.transactionRepository = transactionRepository;
		this.accountService = accountService;
	}

	@Transactional
    public TransactionResponse initiateTransaction(InitiateTransactionRequest request,
                                                    Long initiatorUserId,
                                                    String initiatorRole) {
        if (request.getTargetUserId().equals(initiatorUserId))
            throw new IllegalStateException(
                    "Cannot initiate a transaction on your own account");

        Account account = accountService.findByUserId(request.getTargetUserId());

        if (!account.getStatus())
            throw new IllegalStateException("Account is inactive");

        if (request.getType() == TransactionType.DEBIT &&
            account.getBalance().compareTo(request.getAmount()) < 0)
            throw new InsufficientFundsException(
                    "Insufficient balance. Available: " + account.getBalance());

        Transaction tx = new Transaction();
        tx.setAccount(account);
        tx.setType(request.getType());
        tx.setAmount(request.getAmount());
        tx.setNotes(request.getDescription());
        tx.setApprovalStatus(ApprovalStatus.PENDING);
        tx.setInitiatedByUserId(initiatorUserId);
        tx.setInitiatedByRole(initiatorRole);
        Transaction saved = transactionRepository.save(tx);
        return toResponse(saved);
    }


    @Transactional
    public TransactionResponse respondToTransaction(Long transactionId,
                                                     ApprovalRequest request,
                                                     Long approvingUserId) {
        Transaction tx = findById(transactionId);

        if (!tx.getAccount().getUserid().equals(approvingUserId))
            throw new ApprovalRequiredException(
                    "Only the account owner can approve or reject this transaction");

        if (tx.getApprovalStatus() != ApprovalStatus.PENDING)
            throw new IllegalStateException(
                    "Transaction not in PENDING state: " + tx.getApprovalStatus());

        tx.setApprovedByUserId(approvingUserId);
        tx.setApprovedAt(LocalDateTime.now());

        if (request.isApprove()) {
            executeTransaction(tx);
        } else {
            if (request.getReason() == null || request.getReason().isBlank())
                throw new IllegalArgumentException("Reason required when rejecting");
            tx.setApprovalStatus(ApprovalStatus.REJECTED);
            tx.setRejectionReason(request.getReason());
        }

        return toResponse(transactionRepository.save(tx));
    }


    @Transactional
    public TransactionResponse cancelTransaction(Long transactionId,
                                                  Long requestorUserId,
                                                  String requestorRole) {
        Transaction tx = findById(transactionId);

        if (tx.getApprovalStatus() != ApprovalStatus.PENDING)
            throw new IllegalStateException("Only PENDING transactions can be cancelled");

        boolean isInitiator = tx.getInitiatedByUserId().equals(requestorUserId);
        boolean isPrivileged = "MANAGER".equals(requestorRole) || "ADMIN".equals(requestorRole);

        if (!isInitiator && !isPrivileged)
            throw new ApprovalRequiredException(
                    "Only the initiator or MANAGER/ADMIN can cancel this transaction");

        tx.setApprovalStatus(ApprovalStatus.CANCELLED);
        return toResponse(transactionRepository.save(tx));
    }


    @Transactional(readOnly = true)
    public List<TransactionResponse> getTransactionHistory(Long accountId) {
        return transactionRepository.findByAccount_Id(accountId)
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<TransactionResponse> getPendingForUser(Long userId) {
        return transactionRepository
                .findByAccount_UseridAndApprovalStatus(userId, ApprovalStatus.PENDING)
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<TransactionResponse> getMyInitiated(Long initiatorId) {
        return transactionRepository
                .findByInitiatedByUserIdAndApprovalStatus(initiatorId, ApprovalStatus.PENDING)
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public TransactionResponse getById(Long transactionId) {
        return toResponse(findById(transactionId));
    }


    private void executeTransaction(Transaction tx) {
        Account account = tx.getAccount();
        if (tx.getType() == TransactionType.CREDIT) {
            account.setBalance(account.getBalance().add(tx.getAmount()));
        } else {
            if (account.getBalance().compareTo(tx.getAmount()) < 0)
                throw new InsufficientFundsException(
                        "Insufficient funds at execution. Available: " + account.getBalance());
            account.setBalance(account.getBalance().subtract(tx.getAmount()));
        }
        accountService.save(account);
        tx.setBalanceAfter(account.getBalance());
        tx.setApprovalStatus(ApprovalStatus.COMPLETED);
        tx.setCompletedAt(LocalDateTime.now());

    }

    private Transaction findById(Long transactionId) {
        return transactionRepository.findById(transactionId)
                .orElseThrow(() -> new TransactionNotFoundException(
                        "Transaction not found: " + transactionId));
    }

    public TransactionResponse toResponse(Transaction tx) {
        TransactionResponse r = new TransactionResponse();
        r.setId(tx.getId());
        r.setAccountId(tx.getAccount().getId());
        r.setType(tx.getType());
        r.setAmount(tx.getAmount());
        r.setBalanceAfter(tx.getBalanceAfter());
        r.setDescription(tx.getNotes());
        r.setApprovalStatus(tx.getApprovalStatus());
        r.setInitiatedByUserId(tx.getInitiatedByUserId());
        r.setInitiatedByRole(tx.getInitiatedByRole());
        r.setApprovedByUserId(tx.getApprovedByUserId());
        r.setApprovedAt(tx.getApprovedAt());
        r.setRejectionReason(tx.getRejectionReason());
        r.setCreatedAt(tx.getCreatedAt());
        r.setCompletedAt(tx.getCompletedAt());
        return r;
    }

}
