package in.myapp.cashflow.security;

import java.util.Collection;
import java.util.List;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

public class AuthenticatedUser implements UserDetails {
	
	private static final long serialVersionUID = 1L;

	private Long userId;
	private String username;
	private String role;

	public AuthenticatedUser(Long userId, String username, String role) {
		super();
		this.userId = userId;
		this.username = username;
		this.role = role;
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return List.of(new SimpleGrantedAuthority("ROLE_"+role));
	}

	@Override
	public String getPassword() {
		return null;
	}

	@Override
	public String getUsername() {
		return this.username;
	}
	
	public Long getUserId() {
        return this.userId;
    }

	public String getRole() {
		return this.role;
	}
}
