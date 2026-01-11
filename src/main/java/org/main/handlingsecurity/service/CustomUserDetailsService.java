package org.main.handlingsecurity.service;

import lombok.RequiredArgsConstructor;
import org.main.handlingsecurity.model.User;
import org.main.handlingsecurity.repository.UserRepo;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;


@RequiredArgsConstructor
@Service
public class CustomUserDetailsService implements UserDetailsService {

    // inject the user repository
    private final UserRepo userRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Fetch the user from the database using the provided username
        User existingUser = userRepo.findByUsername(username);

        // If no user is found, throw an exception to indicate authentication failure
        if(existingUser == null){
            throw new UsernameNotFoundException(username);
        }

        // Create a set to hold the user's authorities (roles/permissions)
        Set<GrantedAuthority> grantedAuthorities = new HashSet<>();
        // Add the user's role as a GrantedAuthority (e.g., "USER" or "ADMIN")
        grantedAuthorities.add(new SimpleGrantedAuthority(existingUser.getRole()));

        // This object is used by Spring Security for authentication and authorization
        return new org.springframework.security.core.userdetails.User(existingUser.getUsername(), existingUser.getPassword(), grantedAuthorities);
        // Return a Spring Security User object with username, encoded password, and authorities
    }
}