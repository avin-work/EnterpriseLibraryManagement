package com.library.EnterpriseLibrary.SecurityConfig.JWT;

import com.library.EnterpriseLibrary.Entities.UserEntity;
import com.library.EnterpriseLibrary.Entities.Role;
import com.library.EnterpriseLibrary.Repositories.UserRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserEntity user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User Not Found"));

        return User.builder()
                .username(user.getUsername())
                .password(user.getPassword()) // Must be BCrypt hashed in DB
                .roles(user.getRole().name())
                .build();
    }
}