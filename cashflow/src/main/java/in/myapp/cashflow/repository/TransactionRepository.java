package in.myapp.cashflow.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import in.myapp.cashflow.entity.ApprovalStatus;
import in.myapp.cashflow.entity.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction,Long> {
	List<Transaction> findByAccount_Id(Long accountId);
    List<Transaction> findByAccount_UseridAndApprovalStatus(Long userId, ApprovalStatus status);
    List<Transaction> findByInitiatedByUserIdAndApprovalStatus(Long initiatorId, ApprovalStatus status);
}
