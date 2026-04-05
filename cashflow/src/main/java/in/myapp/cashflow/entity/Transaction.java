package in.myapp.cashflow.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="transactions")
public class Transaction {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="transactionid")
	private Long id;
	
	@Enumerated(EnumType.STRING)
	@Column(name="transactiontype")
	private TransactionType type;
	
	@Enumerated(EnumType.STRING)
	@Column(name="approvalstatus")
	private ApprovalStatus approvalStatus;
	
	@CreationTimestamp
	@Column(name="createdat")
    private LocalDateTime createdAt;
	
	@CreationTimestamp
	@Column(name="completedat")
    private LocalDateTime completedAt;
	
	@Column(name="amount")
	private BigDecimal amount;
	
	@Column(name="balanceafter")
	private BigDecimal balanceAfter;
	
	@Column(name="notes")
	private String notes;
	
	@Column(name="initiatedbyid")
	private Long initiatedByUserId;
	
	@Column(name="initiatedby")
    private String initiatedByRole;
	
	@Column(name="approvedby")
    private Long approvedByUserId;
	
	@Column(name="approvedat")
    private LocalDateTime approvedAt;
	
	@Column(name="reason")
    private String rejectionReason;
	
	@ManyToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="account_id",nullable=false)
	private Account account;
	
    public Transaction() {
		super();
	}

	public Transaction(Long id, Account account, TransactionType type, ApprovalStatus approvalStatus,
			LocalDateTime createdAt, LocalDateTime completedAt, BigDecimal amount, BigDecimal balanceAfter,
			String notes, Long initiatedByUserId, String initiatedByRole, Long approvedByUserId,
			LocalDateTime approvedAt, String rejectionReason) {
		super();
		this.id = id;
		this.account = account;
		this.type = type;
		this.approvalStatus = approvalStatus;
		this.createdAt = createdAt;
		this.completedAt = completedAt;
		this.amount = amount;
		this.balanceAfter = balanceAfter;
		this.notes = notes;
		this.initiatedByUserId = initiatedByUserId;
		this.initiatedByRole = initiatedByRole;
		this.approvedByUserId = approvedByUserId;
		this.approvedAt = approvedAt;
		this.rejectionReason = rejectionReason;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Account getAccount() {
		return account;
	}

	public void setAccount(Account account) {
		this.account = account;
	}

	public TransactionType getType() {
		return type;
	}

	public void setType(TransactionType type) {
		this.type = type;
	}

	public ApprovalStatus getApprovalStatus() {
		return approvalStatus;
	}

	public void setApprovalStatus(ApprovalStatus approvalStatus) {
		this.approvalStatus = approvalStatus;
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

	public String getNotes() {
		return notes;
	}

	public void setNotes(String notes) {
		this.notes = notes;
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
    
    

}
