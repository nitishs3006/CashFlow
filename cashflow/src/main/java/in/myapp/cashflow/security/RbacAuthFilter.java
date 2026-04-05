package in.myapp.cashflow.security;

import java.io.IOException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class RbacAuthFilter  extends OncePerRequestFilter {

    private RbacTokenClient rbacTokenClient;

	public RbacAuthFilter(RbacTokenClient rbacTokenClient) {
		super();
		this.rbacTokenClient = rbacTokenClient;
	}

	@Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        String authHeader = request.getHeader("Authorization");

        if (authHeader == null || !authHeader.startsWith("Bearer ") ||
            SecurityContextHolder.getContext().getAuthentication() != null) {
            filterChain.doFilter(request, response);
            return;
        }

        RbacTokenClient.TokenValidationResult result = rbacTokenClient.validate(authHeader);

        if (result.valid()) {
            AuthenticatedUser user = new AuthenticatedUser(
                    result.userId(), result.username(), result.role());
            UsernamePasswordAuthenticationToken authToken =
                    new UsernamePasswordAuthenticationToken(
                            user, null, user.getAuthorities());
            authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
            SecurityContextHolder.getContext().setAuthentication(authToken);
        } else {
            result.message();
        }

        filterChain.doFilter(request, response);
    }

}
