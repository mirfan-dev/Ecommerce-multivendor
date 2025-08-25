package com.ecommerce.service;

import com.ecommerce.domain.USER_ROLE;
import com.ecommerce.request.LoginRequest;
import com.ecommerce.response.AuthResponse;
import com.ecommerce.response.SignupRequest;

public interface AuthService {

    public String createUser(SignupRequest request) throws Exception;

    public void sentLoginOtp(String email, USER_ROLE role) throws Exception;

    public AuthResponse signin(LoginRequest loginRequest);
}
