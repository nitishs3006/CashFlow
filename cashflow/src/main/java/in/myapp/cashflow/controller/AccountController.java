package in.myapp.cashflow.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import in.myapp.cashflow.dto.CashFlowDTOs.AccountResponse;
import in.myapp.cashflow.dto.CashFlowDTOs.BalanceResponse;
import in.myapp.cashflow.security.AuthenticatedUser;
import in.myapp.cashflow.service.AccountService;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {
	
	private final AccountService accountService;

    public AccountController(AccountService accountService) {
		super();
		this.accountService = accountService;
	}

	@GetMapping("/balance")
    public ResponseEntity<BalanceResponse> getMyBalance(
            @AuthenticationPrincipal AuthenticatedUser principal) {
        return ResponseEntity.ok(accountService.getBalance(principal.getUserId()));
    }

    @GetMapping("/{userId}/balance")
    @PreAuthorize("hasAnyRole('STAFF','MANAGER','ADMIN')")
    public ResponseEntity<BalanceResponse> getUserBalance(@PathVariable Long userId) {
        return ResponseEntity.ok(accountService.getBalance(userId));
    }

    @PostMapping("/create-acc")
    @PreAuthorize("hasAnyRole('STAFF','MANAGER','ADMIN')")
    public ResponseEntity<AccountResponse> createAccount(
            @RequestBody CreateAccountRequest request) {
    	System.out.println("NS----------->Ulla vanten");
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(accountService.createAccount(request.userId()));
    }

    @GetMapping("/me")
    public ResponseEntity<AccountResponse> getMyAccount(
            @AuthenticationPrincipal AuthenticatedUser principal) {
        return ResponseEntity.ok(accountService.getAccountByUserId(principal.getUserId()));
    }


    @GetMapping("/user/{userId}")
    @PreAuthorize("hasAnyRole('STAFF','MANAGER','ADMIN')")
    public ResponseEntity<AccountResponse> getAccountByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(accountService.getAccountByUserId(userId));
    }

    public record CreateAccountRequest(Long userId) {}

}
