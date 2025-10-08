package com.cts.authService.service;

import com.cts.authService.dto.UserCredentialsDto;
import com.cts.authService.repository.UserCredentialsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;

public class AuthServiceImpl implements AuthService{

    @Autowired
    PasswordEncoder passwordEncoder;

    @Autowired
    UserCredentialsRepository userCredentialsRepository;

    @Override
    public UserCredentialsDto createUser(UserCredentialsDto userCredentialsDto) {
        return null;
    }
}
