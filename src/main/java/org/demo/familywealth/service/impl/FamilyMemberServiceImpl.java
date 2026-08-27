package org.demo.familywealth.service.impl;

import lombok.RequiredArgsConstructor;

import org.demo.familywealth.dto.request.AddFamilyMemberRequest;
import org.demo.familywealth.dto.response.ApiResponse;
import org.demo.familywealth.entity.User;
import org.demo.familywealth.exception.UserAlreadyExistsException;
import org.demo.familywealth.repository.UserRepository;
import org.demo.familywealth.service.FamilyMemberService;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FamilyMemberServiceImpl
        implements FamilyMemberService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public ApiResponse addFamilyMember(
            String familyAccountNumber,
            AddFamilyMemberRequest request) {

        // Check whether the email is already registered
        if (request.email() != null &&
                !request.email().isBlank() &&
                userRepository.existsByEmail(
                        request.email())) {

            throw new UserAlreadyExistsException(
                    "Email already registered");
        }

        // Check password confirmation
        if (!request.password()
                .equals(request.confirmPassword())) {

            throw new IllegalArgumentException(
                    "Password and Confirm Password do not match");
        }

        // Create Family Member
        User member = User.builder()
                .fullName(request.fullName())
                .email(request.email())
                .phoneNumber(request.phoneNumber())
                .password(
                        passwordEncoder.encode(
                                request.password()))
                .role("FAMILY_MEMBER")
                .familyAccountNumber(
                        familyAccountNumber)
                .relationship(request.relationship())
                .dateOfBirth(request.dateOfBirth())
                .gender(request.gender())
                .occupation(request.occupation())
                .aadhaarNumber(request.aadhaarNumber())
                .panNumber(request.panNumber())
                .photo(request.photo())
                .build();

        userRepository.save(member);

        return new ApiResponse(
                "Family Member Added Successfully");
    }

    @Override
    public List<User> getFamilyMembers(
            String familyAccountNumber) {

        return userRepository
                .findAllByFamilyAccountNumber(
                        familyAccountNumber);
    }
}