package com.ecommerce.controller;

import com.ecommerce.domain.USER_ROLE;
import com.ecommerce.request.LoginOtpRequest;
import com.ecommerce.repository.UserRepository;
import com.ecommerce.request.LoginRequest;
import com.ecommerce.response.ApiResponse;
import com.ecommerce.response.AuthResponse;
import com.ecommerce.response.SignupRequest;
import com.ecommerce.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final UserRepository userRepository;

    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> createUserHandler(@RequestBody SignupRequest request) throws Exception {

        String jwt=authService.createUser(request);

        AuthResponse response=new AuthResponse();
        response.setToken(jwt);
        response.setRole(USER_ROLE.ROLE_CUSTOMER);
        response.setMessage("Register Successfully");

        return ResponseEntity.ok(response);
    }

    @PostMapping(value = "/OtpSent")
    public ResponseEntity<ApiResponse> sentOtpHandler(@RequestBody LoginOtpRequest req) throws Exception {

        authService.sentLoginOtp(req.getEmail(),req.getRole());

        ApiResponse response = new ApiResponse();
        response.setMessage("Otp sent successfully");
        return ResponseEntity.ok(response);
    }

    @PostMapping(value = "/signin")
    public ResponseEntity<AuthResponse> signInHandler(@RequestBody LoginRequest req)  {

       AuthResponse authResponse= authService.signin(req);
        return ResponseEntity.ok(authResponse);
    }

}
