package in.myapp.cashflow.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import in.myapp.cashflow.entity.ApprovalStatus;
import in.myapp.cashflow.entity.TransactionType;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class CashFlowDTOs {
	
	public static class AccountResponse {
        private Long id;
        private Long userId;
        private BigDecimal balance;
        private Boolean active;
        private LocalDateTime createdAt;
		public AccountResponse() {
			super();
		}
		public AccountResponse(Long id, Long userId, BigDecimal balance, Boolean active, LocalDateTime createdAt) {
			super();
			this.id = id;
			this.userId = userId;
			this.balance = balance;
			this.active = active;
			this.createdAt = createdAt;
		}
		public Long getId() {
			return id;
		}
		public void setId(Long id) {
			this.id = id;
		}
		public Long getUserId() {
			return userId;
		}
		public void setUserId(Long userId) {
			this.userId = userId;
		}
		public BigDecimal getBalance() {
			return balance;
		}
		public void setBalance(BigDecimal balance) {
			this.balance = balance;
		}
		public Boolean getActive() {
			return active;
		}
		public void setActive(Boolean active) {
			this.active = active;
		}
		public LocalDateTime getCreatedAt() {
			return createdAt;
		}
		public void setCreatedAt(LocalDateTime createdAt) {
			this.createdAt = createdAt;
		}
    }
	
	public static class InitiateTransactionRequest {
        @NotBlank(message = "targetUserId is required")
        private Long targetUserId;

        @NotNull(message = "type is required")
        private TransactionType type;

        @NotNull @Positive
        @DecimalMax("999999.9999")
        private BigDecimal amount;

        @Size(max = 255)
        private String description;

		public InitiateTransactionRequest() {
			super();
		}

		public InitiateTransactionRequest(@NotBlank(message = "targetUserId is required") Long targetUserId,
				@NotNull(message = "type is required") TransactionType type,
				@NotNull @Positive @DecimalMax("999999.9999") BigDecimal amount, @Size(max = 255) String description) {
			super();
			this.targetUserId = targetUserId;
			this.type = type;
			this.amount = amount;
			this.description = description;
		}

		public Long getTargetUserId() {
			return targetUserId;
		}

		public void setTargetUserId(Long targetUserId) {
			this.targetUserId = targetUserId;
		}

		public TransactionType getType() {
			return type;
		}

		public void setType(TransactionType type) {
			this.type = type;
		}

		public BigDecimal getAmount() {
			return amount;
		}

		public void setAmount(BigDecimal amount) {
			this.amount = amount;
		}

		public String getDescription() {
			return description;
		}

		public void setDescription(String description) {
			this.description = description;
		}
    }
	
	public static class ApprovalRequest {
        @NotNull
        private Boolean approve;

        @Size(max = 255)
        private String reason;

		public ApprovalRequest() {
			super();
		}

		public ApprovalRequest(@NotNull Boolean approve, @Size(max = 255) String reason) {
			super();
			this.approve = approve;
			this.reason = reason;
		}

		public Boolean isApprove() {
			return approve;
		}

		public void setApprove(Boolean approve) {
			this.approve = approve;
		}

		public String getReason() {
			return reason;
		}

		public void setReason(String reason) {
			this.reason = reason;
		}

    }
	
	public static class TransactionResponse {
        private Long id;
        private Long accountId;
        private TransactionType type;
        private BigDecimal amount;
        private BigDecimal balanceAfter;
        private String description;
        private ApprovalStatus approvalStatus;
        private Long initiatedByUserId;
        private String initiatedByRole;
        private Long approvedByUserId;
        private LocalDateTime approvedAt;
        private String rejectionReason;
        private LocalDateTime createdAt;
        private LocalDateTime completedAt;
		public TransactionResponse() {
			super();
		}
		public TransactionResponse(Long id, Long accountId, TransactionType type, BigDecimal amount,
				BigDecimal balanceAfter, String description, ApprovalStatus approvalStatus, Long initiatedByUserId,
				String initiatedByRole, Long approvedByUserId, LocalDateTime approvedAt, String rejectionReason,
				LocalDateTime createdAt, LocalDateTime completedAt) {
			super();
			this.id = id;
			this.accountId = accountId;
			this.type = type;
			this.amount = amount;
			this.balanceAfter = balanceAfter;
			this.description = description;
			this.approvalStatus = approvalStatus;
			this.initiatedByUserId = initiatedByUserId;
			this.initiatedByRole = initiatedByRole;
			this.approvedByUserId = approvedByUserId;
			this.approvedAt = approvedAt;
			this.rejectionReason = rejectionReason;
			this.createdAt = createdAt;
			this.completedAt = completedAt;
		}
		public Long getId() {
			return id;
		}
		public void setId(Long id) {
			this.id = id;
		}
		public Long getAccountId() {
			return accountId;
		}
		public void setAccountId(Long accountId) {
			this.accountId = accountId;
		}
		public TransactionType getType() {
			return type;
		}
		public void setType(TransactionType type) {
			this.type = type;
		}
		public BigDecimal getAmount() {
			return amount;
		}
		public void setAmount(BigDecimal amount) {
			this.amount = amount;
		}
		public BigDecimal getBalanceAfter() {
			return balanceAfter;
		}
		public void setBalanceAfter(BigDecimal balanceAfter) {
			this.balanceAfter = balanceAfter;
		}
		public String getDescription() {
			return description;
		}
		public void setDescription(String description) {
			this.description = description;
		}
		public ApprovalStatus getApprovalStatus() {
			return approvalStatus;
		}
		public void setApprovalStatus(ApprovalStatus approvalStatus) {
			this.approvalStatus = approvalStatus;
		}
		public Long getInitiatedByUserId() {
			return initiatedByUserId;
		}
		public void setInitiatedByUserId(Long initiatedByUserId) {
			this.initiatedByUserId = initiatedByUserId;
		}
		public String getInitiatedByRole() {
			return initiatedByRole;
		}
		public void setInitiatedByRole(String initiatedByRole) {
			this.initiatedByRole = initiatedByRole;
		}
		public Long getApprovedByUserId() {
			return approvedByUserId;
		}
		public void setApprovedByUserId(Long approvedByUserId) {
			this.approvedByUserId = approvedByUserId;
		}
		public LocalDateTime getApprovedAt() {
			return approvedAt;
		}
		public void setApprovedAt(LocalDateTime approvedAt) {
			this.approvedAt = approvedAt;
		}
		public String getRejectionReason() {
			return rejectionReason;
		}
		public void setRejectionReason(String rejectionReason) {
			this.rejectionReason = rejectionReason;
		}
		public LocalDateTime getCreatedAt() {
			return createdAt;
		}
		public void setCreatedAt(LocalDateTime createdAt) {
			this.createdAt = createdAt;
		}
		public LocalDateTime getCompletedAt() {
			return completedAt;
		}
		public void setCompletedAt(LocalDateTime completedAt) {
			this.completedAt = completedAt;
		} 
    }
	
	public static class BalanceResponse {
        private Long accountId;
        private Long userId;
        private BigDecimal balance;
        private LocalDateTime asOf;
		public BalanceResponse() {
			super();
		}
		public BalanceResponse(Long accountId, Long userId, BigDecimal balance, LocalDateTime asOf) {
			super();
			this.accountId = accountId;
			this.userId = userId;
			this.balance = balance;
			this.asOf = asOf;
		}
		public Long getAccountId() {
			return accountId;
		}
		public void setAccountId(Long accountId) {
			this.accountId = accountId;
		}
		public Long getUserId() {
			return userId;
		}
		public void setUserId(Long userId) {
			this.userId = userId;
		}
		public BigDecimal getBalance() {
			return balance;
		}
		public void setBalance(BigDecimal balance) {
			this.balance = balance;
		}
		public LocalDateTime getAsOf() {
			return asOf;
		}
		public void setAsOf(LocalDateTime asOf) {
			this.asOf = asOf;
		}
        
	}
	

}
