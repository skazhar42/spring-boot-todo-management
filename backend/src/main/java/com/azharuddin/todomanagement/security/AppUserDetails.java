package com.azharuddin.todomanagement.security;

import com.azharuddin.todomanagement.user.User;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import lombok.Getter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

@Getter // lombok: generates getId(), getUsername(), getPassword(), getRole(), isEnabled()
public class AppUserDetails implements UserDetails {

    private final UUID id;
    private final String username;
    private final String password;
    private final String role;
    private final boolean enabled;

    public AppUserDetails(User user) {
        this.id = user.getId();
        this.username = user.getUsername();
        this.password = user.getPasswordHash();
        this.role = user.getRole().name();
        this.enabled = user.isEnabled();
    }

    @Override // UserDetails: authorities Spring Security checks hasRole()/hasAuthority() against
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + role));
    }

    @Override // UserDetails: whether the account has expired
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override // UserDetails: whether the account is locked
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override // UserDetails: whether the credentials (password) have expired
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override // UserDetails: whether the account is enabled at all
    public boolean isEnabled() {
        return enabled;
    }
}
