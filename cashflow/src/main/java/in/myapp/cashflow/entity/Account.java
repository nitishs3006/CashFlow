package in.myapp.cashflow.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;


@Entity
@Table(name="accounts")
public class Account {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="accountid")
	private Long id;
	
	@Column(name="userid", nullable = false, unique = true)
	private Long userid;
	
	@Column(name="balance")
	private BigDecimal balance;
	
	@Column(name="accountstatus")
	private Boolean status;
	
	@CreationTimestamp
	@Column(name="createdat")
	private LocalDateTime createdAt;
	
	@CreationTimestamp
	@Column(name="updatedat")
	private LocalDateTime updatedAt;
	
	@OneToMany(mappedBy = "account", cascade=CascadeType.ALL, fetch=FetchType.EAGER)
	private List<Transaction> transactions;

	public Account() {
		super();
	}

	public Account(Long id, Long userid, BigDecimal balance, Boolean status, LocalDateTime createdAt,
			LocalDateTime updatedAt, List<Transaction> transactions) {
		super();
		this.id = id;
		this.userid = userid;
		this.balance = balance;
		this.status = status;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
		this.transactions = transactions;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getUserid() {
		return userid;
	}

	public void setUserid(Long userid) {
		this.userid = userid;
	}

	public BigDecimal getBalance() {
		return balance;
	}

	public void setBalance(BigDecimal balance) {
		this.balance = balance;
	}

	public Boolean getStatus() {
		return status;
	}

	public void setStatus(Boolean status) {
		this.status = status;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}

	public List<Transaction> getTransactions() {
		return transactions;
	}

	public void setTransactions(List<Transaction> transactions) {
		this.transactions = transactions;
	}
	
	

}
