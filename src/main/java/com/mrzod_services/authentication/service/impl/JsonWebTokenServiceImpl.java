package com.mrzod_services.authentication.service.impl;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.mrzod_services.authentication.entity.User;
import com.mrzod_services.authentication.service.JsonWebTokenService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class JsonWebTokenServiceImpl implements JsonWebTokenService {

    private final String secret;

    private final String issuer = "mrzod_services";

    private final Algorithm algorithm;

    public JsonWebTokenServiceImpl(@Value("${jwt_secret}") String secret) {
        this.secret = secret;
        this.algorithm = Algorithm.HMAC256(secret);
    }

    @Override
    public String generate(Authentication authentication) {
        User user = (User) authentication.getPrincipal();
        try {
            return JWT.create()
                    .withIssuer(issuer)
                    .withSubject(user.getId().toString())
                    .withClaim("user_email", user.getEmail())
                    .withClaim("user_role", user.getUserRole().toString())
                    .withClaim("iat", Instant.now())
                    .sign(algorithm);
        } catch (JWTCreationException exception) {
            throw exception;
        }
    }

    @Override
    public boolean isValid(String token, UserDetails userDetails) {
        String extractedUserEmail = this.extractUserEmail(token);
        if (extractedUserEmail.equals(userDetails.getUsername())) {
            return true;
        } else {
            throw new JWTVerificationException("Invalid token");
        }
    }

    @Override
    public String extractUserEmail(String token) {
        return JWT.decode(token).getClaim("user_email").asString();
    }
}
