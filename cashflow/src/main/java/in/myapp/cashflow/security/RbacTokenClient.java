package in.myapp.cashflow.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class RbacTokenClient {
	
	private RestTemplate restTemplate;
    private String validateUrl;
    
    public RbacTokenClient(
            RestTemplate restTemplate,
            @Value("${rbac.service.url}") String rbacBaseUrl,
            @Value("${rbac.service.validate-endpoint}") String validateEndpoint) {
        this.restTemplate = restTemplate;
        this.validateUrl  = rbacBaseUrl + validateEndpoint;
    }

    public TokenValidationResult validate(String bearerToken) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.set("Authorization", bearerToken);
            ResponseEntity<TokenValidationResult> response = restTemplate.exchange(
                    validateUrl, HttpMethod.POST,
                    new HttpEntity<>(headers), TokenValidationResult.class);

            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null)
                return response.getBody();

        } catch (Exception e) {
        	e.getMessage();
        }
        return TokenValidationResult.invalid("RBAC service unavailable");
    }

    public record TokenValidationResult(
            boolean valid, Long userId, String username, String role, String message) {
        public static TokenValidationResult invalid(String reason) {
            return new TokenValidationResult(false, null, null, null, reason);
        }
    }

}
