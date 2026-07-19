package com.sms.sms_backend.auth.service;

import com.sms.sms_backend.auth.entity.RoleName;
import com.sms.sms_backend.auth.repository.UserRepository;
import com.sms.sms_backend.auth.entity.User;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DatabaseUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public DatabaseUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsernameIgnoreCase(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        RoleName roleName = user.getRole() == null || user.getRole().getName() == null
                ? RoleName.STUDENT
                : user.getRole().getName();
        boolean active = !"INACTIVE".equalsIgnoreCase(String.valueOf(user.getStatus()));

        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(),
                active,
                true,
                true,
                true,
                List.of(new SimpleGrantedAuthority("ROLE_" + roleName.name())));
    }
}
