package org.demo.familywealth.service.impl;

import lombok.RequiredArgsConstructor;

import org.demo.familywealth.dto.request.LoginRequest;
import org.demo.familywealth.dto.request.RegisterRequest;
import org.demo.familywealth.dto.response.ApiResponse;
import org.demo.familywealth.dto.response.LoginResponse;
import org.demo.familywealth.entity.User;
import org.demo.familywealth.exception.InvalidCredentialsException;
import org.demo.familywealth.exception.UserAlreadyExistsException;
import org.demo.familywealth.repository.UserRepository;
import org.demo.familywealth.security.JwtUtil;
import org.demo.familywealth.service.AuthService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final JwtUtil jwtUtil;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public ApiResponse register(RegisterRequest request) {

        if (!request.password().equals(request.confirmPassword())) {

            throw new IllegalArgumentException(
                    "Password and Confirm Password do not match");
        }

        if (userRepository.existsByEmail(request.email())) {

            throw new UserAlreadyExistsException(
                    "Email already registered");
        }

        // Generate a unique family account number
        String familyAccountNumber;

        do {

            familyAccountNumber =
                    generateFamilyAccountNumber();

        } while (
                userRepository.existsByFamilyAccountNumber(
                        familyAccountNumber));

        // Create Family Head
        User user = User.builder()
                .fullName(request.fullName())
                .email(request.email())
                .phoneNumber(request.phoneNumber())
                .password(
                        passwordEncoder.encode(
                                request.password()))
                .role("FAMILY_HEAD")
                .familyAccountNumber(
                        familyAccountNumber)
                .build();

        userRepository.save(user);

        return new ApiResponse(
                "Registration Successful",
                familyAccountNumber);
    }

    /**
     * Generates a 12-digit random family account number.
     * The first digit will never be 0.
     */
    private String generateFamilyAccountNumber() {

        long firstDigit =
                1 + (long) (Math.random() * 9);

        long remainingDigits =
                (long) (Math.random() * 100_000_000_000L);

        return String.format(
                "%d%011d",
                firstDigit,
                remainingDigits);
    }

    @Override
    public LoginResponse login(LoginRequest request) {

        /*
         * Login is performed only by the Family Head.
         *
         * Family members have the same family account number,
         * so we must also check the role to identify the
         * correct user.
         */
        User user = userRepository
                .findByFamilyAccountNumberAndRole(
                        request.familyAccountNumber(),
                        "FAMILY_HEAD")
                .orElseThrow(() ->
                        new InvalidCredentialsException(
                                "Invalid Family Account Number or Password"));

        /*
         * Check the entered password against the
         * encrypted password stored in MongoDB.
         */
        if (!passwordEncoder.matches(
                request.password(),
                user.getPassword())) {

            throw new InvalidCredentialsException(
                    "Invalid Family Account Number or Password");
        }

        /*
         * Generate JWT after successful authentication.
         */
        String token =
                jwtUtil.generateToken(
                        user.getEmail());

        return new LoginResponse(
                token,
                user.getFullName(),
                user.getEmail(),
                user.getFamilyAccountNumber());
    }
}