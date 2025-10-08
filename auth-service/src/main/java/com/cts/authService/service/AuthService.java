package com.cts.authService.service;

import com.cts.authService.dto.UserCredentialsDto;
import com.cts.authService.entity.UserCredentials;

public interface AuthService {

    UserCredentialsDto createUser(UserCredentialsDto userCredentialsDto);
}
