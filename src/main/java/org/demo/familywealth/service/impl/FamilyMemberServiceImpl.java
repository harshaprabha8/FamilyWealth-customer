package org.demo.familywealth.service.impl;

import lombok.RequiredArgsConstructor;

import org.demo.familywealth.dto.request.AddFamilyMemberRequest;
import org.demo.familywealth.dto.request.UpdateFamilyMemberRequest;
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
public class FamilyMemberServiceImpl implements FamilyMemberService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;


    // ============================================================
    // ADD FAMILY MEMBER
    // ============================================================

    @Override
    public ApiResponse addFamilyMember(
            String familyAccountNumber,
            AddFamilyMemberRequest request) {

        if (request.email() != null
                && !request.email().isBlank()
                && userRepository.existsByEmail(request.email())) {

            throw new UserAlreadyExistsException(
                    "Email already registered"
            );
        }

        if (!request.password()
                .equals(request.confirmPassword())) {

            throw new IllegalArgumentException(
                    "Password and Confirm Password do not match"
            );
        }

        User member = User.builder()
                .fullName(request.fullName())
                .email(request.email())
                .phoneNumber(request.phoneNumber())
                .password(
                        passwordEncoder.encode(
                                request.password()
                        )
                )
                .role("FAMILY_MEMBER")
                .familyAccountNumber(familyAccountNumber)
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
                "Family Member Added Successfully"
        );
    }


    // ============================================================
    // GET ALL FAMILY MEMBERS
    // ============================================================

    @Override
    public List<User> getFamilyMembers(
            String familyAccountNumber) {

        return userRepository.findAllByFamilyAccountNumber(
                familyAccountNumber
        );
    }


    // ============================================================
    // UPDATE FAMILY MEMBER
    // ============================================================

    @Override
    public ApiResponse updateFamilyMember(
            String familyAccountNumber,
            String memberId,
            UpdateFamilyMemberRequest request) {

        User member = userRepository.findById(memberId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Family member not found"
                        )
                );

        if (!familyAccountNumber.equals(
                member.getFamilyAccountNumber())) {

            throw new RuntimeException(
                    "Family member does not belong to this family account"
            );
        }

        // Personal details

        if (request.fullName() != null) {
            member.setFullName(request.fullName());
        }

        if (request.relationship() != null) {
            member.setRelationship(request.relationship());
        }

        if (request.dateOfBirth() != null) {
            member.setDateOfBirth(request.dateOfBirth());
        }

        if (request.gender() != null) {
            member.setGender(request.gender());
        }

        if (request.phoneNumber() != null) {
            member.setPhoneNumber(request.phoneNumber());
        }

        if (request.email() != null) {
            member.setEmail(request.email());
        }

        if (request.occupation() != null) {
            member.setOccupation(request.occupation());
        }

        // Identity details

        if (request.aadhaarNumber() != null) {
            member.setAadhaarNumber(
                    request.aadhaarNumber()
            );
        }

        if (request.panNumber() != null) {
            member.setPanNumber(
                    request.panNumber()
            );
        }

        if (request.photo() != null) {
            member.setPhoto(
                    request.photo()
            );
        }

        userRepository.save(member);

        return new ApiResponse(
                "Family Member Updated Successfully"
        );
    }


    // ============================================================
    // DELETE FAMILY MEMBER
    // ============================================================

    @Override
    public ApiResponse deleteFamilyMember(
            String familyAccountNumber,
            String memberId) {

        User member = userRepository.findById(memberId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Family member not found"
                        )
                );

        // Make sure the member belongs
        // to the logged-in family account.

        if (!familyAccountNumber.equals(
                member.getFamilyAccountNumber())) {

            throw new RuntimeException(
                    "Family member does not belong to this family account"
            );
        }

        // Never allow deletion of Family Head.

        if ("FAMILY_HEAD".equalsIgnoreCase(
                member.getRole())) {

            throw new RuntimeException(
                    "Family Head cannot be deleted"
            );
        }

        // Delete member.

        userRepository.delete(member);

        return new ApiResponse(
                "Family Member Deleted Successfully"
        );
    }
}