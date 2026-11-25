package com.querynest.gateway.utils;

import com.querynest.gateway.dtos.LoginRequestDTO;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.*;

import java.time.Instant;
import java.util.List;

public class JwtTokenGenerator {
    public static Jwt generateJwtToken(Authentication authentication, JwtEncoder jwtEncoder,Long userId ) {
        List<String> roles = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .toList();
        Instant now = Instant.now();
        JwtClaimsSet claimsSet = JwtClaimsSet.builder()
                .issuer("query-nest-auth")
                .subject(authentication.getName())
                .issuedAt(now)
                .expiresAt(now.plusSeconds(900000))
                .claim("authorities", roles)
                .claim("id", userId)
                .build();
        JwsHeader header = JwsHeader
                .with(MacAlgorithm.HS256)
                .build();
        return jwtEncoder.encode(JwtEncoderParameters.from(header,claimsSet));
    }
}
