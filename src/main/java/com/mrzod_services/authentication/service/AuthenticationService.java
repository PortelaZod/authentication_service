package com.mrzod_services.authentication.service;

import com.mrzod_services.authentication.dto.AuthenticationDto;
import com.mrzod_services.authentication.entity.User;

public interface AuthenticationService {

    User register(AuthenticationDto authenticationDto);

    String login(AuthenticationDto dto);

}
