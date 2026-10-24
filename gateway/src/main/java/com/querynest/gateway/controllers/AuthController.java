package com.querynest.gateway.controllers;

import com.querynest.gateway.dtos.CommonResponseDTO;
import com.querynest.gateway.dtos.LoginRequestDTO;
import com.querynest.gateway.dtos.LoginResponseDTO;
import com.querynest.gateway.dtos.RegisterRequestDTO;
import com.querynest.gateway.exceptions.RegistrationFailedException;
import com.querynest.gateway.services.IUserService;
import com.querynest.gateway.services.MyUserDetailsService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/auth")
public class AuthController {
    private final IUserService userService;

    public AuthController(@Qualifier("userService") IUserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<CommonResponseDTO> register(@RequestBody RegisterRequestDTO registerRequestDTO) throws RegistrationFailedException {
        this.userService.registerUser(registerRequestDTO);
        return ResponseEntity.status(HttpStatusCode.valueOf(201)).body(
                CommonResponseDTO.builder()
                        .status(201)
                        .message("User " + registerRequestDTO.getUsername() + " registered successfully")
                        .build()
        );
    }

    @GetMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO loginRequestDTO) throws AuthenticationException{
        LoginResponseDTO responseDTO = this.userService.loginUser(loginRequestDTO);
        return ResponseEntity.status(200).body(responseDTO);
    }
}
