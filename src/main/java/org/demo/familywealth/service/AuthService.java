package org.demo.familywealth.service;


import org.demo.familywealth.dto.request.LoginRequest;
import org.demo.familywealth.dto.request.RegisterRequest;
import org.demo.familywealth.dto.response.ApiResponse;
import org.demo.familywealth.dto.response.LoginResponse;

public interface AuthService {

    ApiResponse register(RegisterRequest request);

    LoginResponse login(LoginRequest request);

}