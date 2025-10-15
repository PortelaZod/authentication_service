package com.mrzod_services.authentication.service;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;

public interface JsonWebTokenService {

    String generate(Authentication authentication);

    boolean isValid(String token, UserDetails userDetails);

    String extractUserEmail(String token);

}
