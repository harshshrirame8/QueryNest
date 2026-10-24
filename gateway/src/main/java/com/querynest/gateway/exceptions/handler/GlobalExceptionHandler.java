package com.querynest.gateway.exceptions.handler;

import com.querynest.gateway.dtos.CommonResponseDTO;
import com.querynest.gateway.exceptions.RegistrationFailedException;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(RegistrationFailedException.class)
    public ResponseEntity<CommonResponseDTO> handleRegistrationFailed(RegistrationFailedException e) {
        return ResponseEntity.status(500).body(
                CommonResponseDTO.builder()
                        .status(5001)
                        .message(e.getMessage())
                        .build()
        );
    }

    @ExceptionHandler(UsernameNotFoundException.class)
    public ResponseEntity<CommonResponseDTO> handleUsernameNotFound(UsernameNotFoundException e) {
        return ResponseEntity.status(401).body(
                CommonResponseDTO.builder()
                        .status(4001)
                        .message(e.getMessage())
                        .build()
        );
    }

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<CommonResponseDTO> handleAuthenticationException(AuthenticationException e) {
        return ResponseEntity.status(401).body(
                CommonResponseDTO.builder()
                        .status(4001)
                        .message(e.getMessage())
                        .build()
        );
    }
}
