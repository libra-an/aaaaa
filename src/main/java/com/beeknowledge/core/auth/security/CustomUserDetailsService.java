package com.beeknowledge.core.auth.security;

import com.beeknowledge.entity.User;
import com.beeknowledge.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        log.info("Loading user by username: {}", username);

        User user;

        if (isValidUUID(username)) {
            user = userRepository.findById(UUID.fromString(username))
                    .orElseThrow(() -> new UsernameNotFoundException("User not found with ID: " + username));
        } else if (username.contains("@")) {
            user = userRepository.findByEmail(username)
                    .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + username));
        } else {
            user = userRepository.findByMssv(username)
                    .orElseThrow(() -> new UsernameNotFoundException("User not found with student ID: " + username));
        }

        log.info("User found: ID={}, Email={}, MSSV={}", user.getId(), user.getEmail(), user.getMssv());
        return new CustomUserDetails(user);
    }

    private boolean isValidUUID(String str) {
        if (str == null || str.length() != 36) return false;
        try {
            UUID.fromString(str);
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    @Transactional(readOnly = true)
    public UserDetails loadUserById(String userId) {
        log.debug("Loading user by ID: {}", userId);
        User user = userRepository.findById(UUID.fromString(userId))
                .orElseThrow(() -> new UsernameNotFoundException("User not found with ID: " + userId));
        return new CustomUserDetails(user);
    }
}
