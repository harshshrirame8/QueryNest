package com.querynest.gateway.services;

import com.querynest.gateway.adapters.UserAdapter;
import com.querynest.gateway.dtos.LoginRequestDTO;
import com.querynest.gateway.dtos.LoginResponseDTO;
import com.querynest.gateway.dtos.RegisterRequestDTO;
import com.querynest.gateway.entities.User;
import com.querynest.gateway.exceptions.RegistrationFailedException;
import com.querynest.gateway.repositories.UserRepository;
import com.querynest.gateway.utils.JwtTokenGenerator;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service("userService")
public class UserServiceImpl implements IUserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtEncoder jwtEncoder;

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager, JwtEncoder jwtEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtEncoder = jwtEncoder;
    }

    @Override
    public void registerUser(RegisterRequestDTO registerRequestDTO) throws RegistrationFailedException {
        User user = UserAdapter.toUser(registerRequestDTO, passwordEncoder);
        try {
            this.userRepository.save(user);
        } catch (Exception e) {
            throw new RegistrationFailedException("Registration failed for user: " + registerRequestDTO.getUsername() + ".");
        }
    }

    @Override
    public LoginResponseDTO loginUser(LoginRequestDTO loginRequestDTO) throws AuthenticationException {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequestDTO.getUsername(),
                        loginRequestDTO.getPassword()
                )
        );
        Optional<User> user = this.userRepository.findByUsername(loginRequestDTO.getUsername());
        SecurityContextHolder.getContext().setAuthentication(authentication);
        Jwt jwt = JwtTokenGenerator.generateJwtToken(authentication,jwtEncoder, user.get().getId());
        return LoginResponseDTO.builder()
                .accessToken(jwt.getTokenValue())
                .createdAt(jwt.getIssuedAt())
                .expiresAt(jwt.getExpiresAt())
                .build();
    }

}
