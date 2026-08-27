package org.demo.familywealth.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.demo.familywealth.dto.request.LoginRequest;
import org.demo.familywealth.dto.request.RegisterRequest;
import org.demo.familywealth.dto.response.ApiResponse;
import org.demo.familywealth.dto.response.LoginResponse;
import org.demo.familywealth.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse> register(
            @Valid @RequestBody RegisterRequest request) {

        return ResponseEntity.ok(
                authService.register(request)
        );
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @Valid @RequestBody LoginRequest request) {

        return ResponseEntity.ok(
                authService.login(request)
        );
    }
}
