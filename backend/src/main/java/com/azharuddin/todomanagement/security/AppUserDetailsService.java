package com.azharuddin.todomanagement.security;

import com.azharuddin.todomanagement.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service // registers this class as a Spring-managed bean in the service layer
@RequiredArgsConstructor // lombok: generates a constructor for all `final` fields below, for constructor injection
public class AppUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override // UserDetailsService: called by DaoAuthenticationProvider during authentication
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByUsername(username)
                .map(AppUserDetails::new)
                .orElseThrow(() -> new UsernameNotFoundException("No user found with username: " + username));
    }
}
