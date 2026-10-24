package com.querynest.gateway.adapters;

import com.querynest.gateway.dtos.RegisterRequestDTO;
import com.querynest.gateway.entities.Role;
import com.querynest.gateway.entities.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
public class UserAdapter {

    public static User toUser(RegisterRequestDTO theDTO, PasswordEncoder passwordEncoder) {
        return User.builder()
                .username(theDTO.getUsername())
                .fullName(theDTO.getFullName())
                .passwordHash(passwordEncoder.encode(theDTO.getPassword()))
                .roles(Set.of(Role.USER))
                .build();
    }

    public static UserDetails toUserDetails(User theEntity) {
        return org.springframework.security.core.userdetails.User.builder()
                .username(theEntity.getUsername())
                .password(theEntity.getPasswordHash())
                .roles(theEntity.getRoles().stream().map(Role::name).toArray(String[]::new))
                .build();
    }
}
