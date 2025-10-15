package com.mrzod_services.authentication.service.impl;

import com.mrzod_services.authentication.dto.AuthenticationDto;
import com.mrzod_services.authentication.entity.User;
import com.mrzod_services.authentication.enums.UserRole;
import com.mrzod_services.authentication.exception.UserEmailAlreadyInUseException;
import com.mrzod_services.authentication.repository.UserRepository;
import com.mrzod_services.authentication.service.AuthenticationService;
import com.mrzod_services.authentication.service.JsonWebTokenService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthenticationServiceImpl implements AuthenticationService {

    private final UserRepository userRepository;

    private final AuthenticationManager authenticationManager;

    private final JsonWebTokenService jsonWebTokenService;

    public AuthenticationServiceImpl(UserRepository userRepository, AuthenticationManager authenticationManager, JsonWebTokenService jsonWebTokenService) {
        this.userRepository = userRepository;
        this.authenticationManager = authenticationManager;
        this.jsonWebTokenService = jsonWebTokenService;
    }

    @Override
    public User register(AuthenticationDto authenticationDto) {
        Optional<User> optUser = userRepository.findUserByEmail(authenticationDto.email());
        if (optUser.isPresent()) {
            throw new UserEmailAlreadyInUseException("User with email already exists");
        }
        User newUser = new User(authenticationDto.email(), new BCryptPasswordEncoder().encode(authenticationDto.password()), UserRole.USER);
        return this.userRepository.save(newUser);
    }

    @Override
    public String login(AuthenticationDto dto) {

        try {
            var usernamePassword = new UsernamePasswordAuthenticationToken(dto.email(), dto.password());
            Authentication authentication = authenticationManager.authenticate(usernamePassword);
            return jsonWebTokenService.generate(authentication);
        } catch (BadCredentialsException e){
            throw new BadCredentialsException("Bad credentials");
        }


    }
}
