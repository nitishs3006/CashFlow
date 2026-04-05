package in.myapp.cashflow.controller;


import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import in.myapp.cashflow.dto.CashFlowDTOs.ApprovalRequest;
import in.myapp.cashflow.dto.CashFlowDTOs.InitiateTransactionRequest;
import in.myapp.cashflow.dto.CashFlowDTOs.TransactionResponse;
import in.myapp.cashflow.security.AuthenticatedUser;
import in.myapp.cashflow.service.AccountService;
import in.myapp.cashflow.service.TransactionService;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {
	
	private final TransactionService transactionService;
    private final AccountService accountService;
    
    

    public TransactionController(TransactionService transactionService, AccountService accountService) {
		super();
		this.transactionService = transactionService;
		this.accountService = accountService;
	}

	@PostMapping("/initiate")
    @PreAuthorize("hasAnyRole('STAFF','MANAGER','ADMIN')")
    public ResponseEntity<TransactionResponse> initiateTransaction(
            @Valid @RequestBody InitiateTransactionRequest request,
            @AuthenticationPrincipal AuthenticatedUser principal) {

        return ResponseEntity.status(HttpStatus.CREATED).body(
                transactionService.initiateTransaction(
                        request, principal.getUserId(), principal.getRole()));
    }


    @PostMapping("/{transactionId}/respond")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<TransactionResponse> respondToTransaction(
            @PathVariable Long transactionId,
            @Valid @RequestBody ApprovalRequest request,
            @AuthenticationPrincipal AuthenticatedUser principal) {

        return ResponseEntity.ok(
                transactionService.respondToTransaction(
                        transactionId, request, principal.getUserId()));
    }

    @PostMapping("/{transactionId}/cancel")
    @PreAuthorize("hasAnyRole('STAFF','MANAGER','ADMIN')")
    public ResponseEntity<TransactionResponse> cancelTransaction(
            @PathVariable Long transactionId,
            @AuthenticationPrincipal AuthenticatedUser principal) {

        return ResponseEntity.ok(
                transactionService.cancelTransaction(
                        transactionId, principal.getUserId(), principal.getRole()));
    }


    @GetMapping("/{transactionId}")
    public ResponseEntity<TransactionResponse> getTransaction(
            @PathVariable Long transactionId) {
        return ResponseEntity.ok(transactionService.getById(transactionId));
    }


    @GetMapping("/pending/mine")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<List<TransactionResponse>> myPendingApprovals(
            @AuthenticationPrincipal AuthenticatedUser principal) {
        return ResponseEntity.ok(
                transactionService.getPendingForUser(principal.getUserId()));
    }


    @GetMapping("/pending/initiated")
    @PreAuthorize("hasAnyRole('STAFF','MANAGER','ADMIN')")
    public ResponseEntity<List<TransactionResponse>> myInitiatedPending(
            @AuthenticationPrincipal AuthenticatedUser principal) {
        return ResponseEntity.ok(
                transactionService.getMyInitiated(principal.getUserId()));
    }

    @GetMapping("/history/{accountId}")
    public ResponseEntity<List<TransactionResponse>> getHistoryByAccountId(
            @PathVariable Long accountId) {
        return ResponseEntity.ok(
                transactionService.getTransactionHistory(accountId));
    }


    @GetMapping("/history/user/{userId}")
    @PreAuthorize("hasAnyRole('STAFF','MANAGER','ADMIN')")
    public ResponseEntity<List<TransactionResponse>> getHistoryByUserId(
            @PathVariable Long userId) {
        Long accountId = accountService.getAccountByUserId(userId).getId();
        return ResponseEntity.ok(
                transactionService.getTransactionHistory(accountId));
    }

}
