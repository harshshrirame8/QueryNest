package com.querynest.gateway.services;


import com.querynest.gateway.dtos.LoginRequestDTO;
import com.querynest.gateway.dtos.LoginResponseDTO;
import com.querynest.gateway.dtos.RegisterRequestDTO;
import com.querynest.gateway.exceptions.RegistrationFailedException;
import org.springframework.security.core.AuthenticationException;


public interface IUserService {
    void registerUser(RegisterRequestDTO registerRequestDTO) throws RegistrationFailedException;
    LoginResponseDTO loginUser(LoginRequestDTO loginRequestDTO) throws AuthenticationException;
}
