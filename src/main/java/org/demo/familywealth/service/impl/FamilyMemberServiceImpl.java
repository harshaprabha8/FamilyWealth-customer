package org.demo.familywealth.service.impl;

import lombok.RequiredArgsConstructor;

import org.demo.familywealth.dto.request.AddFamilyMemberRequest;
import org.demo.familywealth.dto.request.DeleteFamilyMemberRequest;
import org.demo.familywealth.dto.request.UpdateFamilyMemberRequest;
import org.demo.familywealth.dto.response.ApiResponse;
import org.demo.familywealth.entity.DeletedFamilyMember;
import org.demo.familywealth.entity.User;
import org.demo.familywealth.exception.UserAlreadyExistsException;
import org.demo.familywealth.repository.DeletedFamilyMemberRepository;
import org.demo.familywealth.repository.UserRepository;
import org.demo.familywealth.service.EmailService;
import org.demo.familywealth.service.FamilyMemberService;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FamilyMemberServiceImpl
        implements FamilyMemberService {

    private final UserRepository userRepository;

    private final DeletedFamilyMemberRepository
            deletedFamilyMemberRepository;

    private final PasswordEncoder passwordEncoder;

    private final EmailService emailService;


    // =====================================================
    // ADD FAMILY MEMBER
    // =====================================================

    @Override
    public ApiResponse addFamilyMember(
            String familyAccountNumber,
            AddFamilyMemberRequest request) {

        // -------------------------------------------------
        // CHECK DUPLICATE EMAIL
        // -------------------------------------------------

        if (request.email() != null
                && !request.email().isBlank()
                && userRepository.existsByEmail(
                request.email())) {

            throw new UserAlreadyExistsException(
                    "Email already registered");
        }


        // -------------------------------------------------
        // CHECK PASSWORD CONFIRMATION
        // -------------------------------------------------

        if (!request.password().equals(
                request.confirmPassword())) {

            throw new IllegalArgumentException(
                    "Password and Confirm Password do not match");
        }


        // -------------------------------------------------
        // CREATE FAMILY MEMBER
        // -------------------------------------------------

        User member = User.builder()

                .fullName(
                        request.fullName())

                .email(
                        request.email())

                .phoneNumber(
                        request.phoneNumber())

                .password(
                        passwordEncoder.encode(
                                request.password()))

                .role(
                        "FAMILY_MEMBER")

                .familyAccountNumber(
                        familyAccountNumber)

                .relationship(
                        request.relationship())

                .dateOfBirth(
                        request.dateOfBirth())

                .gender(
                        request.gender())

                .occupation(
                        request.occupation())

                .aadhaarNumber(
                        request.aadhaarNumber())

                .panNumber(
                        request.panNumber())

                .photo(
                        request.photo())

                .build();


        // -------------------------------------------------
        // SAVE FAMILY MEMBER
        // -------------------------------------------------

        userRepository.save(member);


        // -------------------------------------------------
        // FIND FAMILY HEAD
        // -------------------------------------------------

        User familyHead =
                userRepository
                        .findByFamilyAccountNumberAndRole(
                                familyAccountNumber,
                                "FAMILY_HEAD")
                        .orElse(null);


        // -------------------------------------------------
        // SEND EMAIL NOTIFICATIONS
        // -------------------------------------------------

        if (familyHead != null) {

            // Email to Family Head
            sendFamilyHeadAddedEmail(
                    familyHead,
                    member);

            // Email to New Family Member
            sendNewMemberWelcomeEmail(
                    member,
                    request.password());
        }


        return new ApiResponse(
                "Family Member Added Successfully");
    }


    // =====================================================
    // EMAIL - FAMILY HEAD AFTER MEMBER ADDED
    // =====================================================

    private void sendFamilyHeadAddedEmail(
            User familyHead,
            User member) {

        if (familyHead.getEmail() == null
                || familyHead.getEmail().isBlank()) {

            return;
        }

        String subject =
                "Family Member Added - Family Wealth";

        String body =
                "Dear "
                        + familyHead.getFullName()
                        + ",\n\n"

                        + "A new family member has been "
                        + "successfully added to your "
                        + "Family Wealth account.\n\n"

                        + "Member Name: "
                        + member.getFullName()
                        + "\n"

                        + "Relationship: "
                        + member.getRelationship()
                        + "\n"

                        + "Family Account Number: "
                        + member.getFamilyAccountNumber()
                        + "\n\n"

                        + "The family member has been "
                        + "notified with their login "
                        + "credentials.\n\n"

                        + "Regards,\n"
                        + "Family Wealth Team";


        try {

            emailService.sendEmail(
                    familyHead.getEmail(),
                    subject,
                    body);

        } catch (Exception e) {

            System.err.println(
                    "Failed to send email to Family Head: "
                            + e.getMessage());
        }
    }


    // =====================================================
    // EMAIL - NEW FAMILY MEMBER
    // =====================================================

    private void sendNewMemberWelcomeEmail(
            User member,
            String password) {

        if (member.getEmail() == null
                || member.getEmail().isBlank()) {

            return;
        }

        String subject =
                "Welcome to Family Wealth";

        String body =
                "Dear "
                        + member.getFullName()
                        + ",\n\n"

                        + "Welcome to Family Wealth!\n\n"

                        + "You have been successfully added "
                        + "as a family member under "
                        + "Family Account Number: "
                        + member.getFamilyAccountNumber()
                        + ".\n\n"

                        + "Your login credentials are:\n\n"

                        + "Family Account Number: "
                        + member.getFamilyAccountNumber()
                        + "\n"

                        + "Password: "
                        + password
                        + "\n\n"

                        + "You can use these credentials "
                        + "to log in to the Family Wealth "
                        + "application.\n\n"

                        + "Please keep your login credentials "
                        + "secure.\n\n"

                        + "Regards,\n"
                        + "Family Wealth Team";


        try {

            emailService.sendEmail(
                    member.getEmail(),
                    subject,
                    body);

        } catch (Exception e) {

            System.err.println(
                    "Failed to send welcome email to "
                            + "family member: "
                            + e.getMessage());
        }
    }


    // =====================================================
    // GET ACTIVE FAMILY MEMBERS
    // =====================================================

    @Override
    public List<User> getFamilyMembers(
            String familyAccountNumber) {

        return userRepository
                .findAllByFamilyAccountNumber(
                        familyAccountNumber);
    }


    // =====================================================
    // UPDATE FAMILY MEMBER / FAMILY HEAD
    // =====================================================

    @Override
    public ApiResponse updateFamilyMember(
            String familyAccountNumber,
            String memberId,
            UpdateFamilyMemberRequest request) {

        User member =
                userRepository.findById(memberId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Family member not found"));


        // -------------------------------------------------
        // CHECK FAMILY OWNERSHIP
        // -------------------------------------------------

        if (!familyAccountNumber.equals(
                member.getFamilyAccountNumber())) {

            throw new RuntimeException(
                    "Family member does not belong to this family account");
        }


        // -------------------------------------------------
        // UPDATE FULL NAME
        // -------------------------------------------------

        if (request.fullName() != null) {

            member.setFullName(
                    request.fullName());
        }


        // -------------------------------------------------
        // UPDATE RELATIONSHIP
        // -------------------------------------------------

        if (request.relationship() != null) {

            member.setRelationship(
                    request.relationship());
        }


        // -------------------------------------------------
        // UPDATE DATE OF BIRTH
        // -------------------------------------------------

        if (request.dateOfBirth() != null) {

            member.setDateOfBirth(
                    request.dateOfBirth());
        }


        // -------------------------------------------------
        // UPDATE GENDER
        // -------------------------------------------------

        if (request.gender() != null) {

            member.setGender(
                    request.gender());
        }


        // -------------------------------------------------
        // UPDATE PHONE NUMBER
        // -------------------------------------------------

        if (request.phoneNumber() != null) {

            member.setPhoneNumber(
                    request.phoneNumber());
        }


        // -------------------------------------------------
        // UPDATE EMAIL
        // -------------------------------------------------

        if (request.email() != null) {

            member.setEmail(
                    request.email());
        }


        // -------------------------------------------------
        // UPDATE OCCUPATION
        // -------------------------------------------------

        if (request.occupation() != null) {

            member.setOccupation(
                    request.occupation());
        }


        // -------------------------------------------------
        // UPDATE AADHAAR
        // -------------------------------------------------

        if (request.aadhaarNumber() != null) {

            member.setAadhaarNumber(
                    request.aadhaarNumber());
        }


        // -------------------------------------------------
        // UPDATE PAN
        // -------------------------------------------------

        if (request.panNumber() != null) {

            member.setPanNumber(
                    request.panNumber());
        }


        // -------------------------------------------------
        // UPDATE PHOTO
        // -------------------------------------------------

        if (request.photo() != null) {

            member.setPhoto(
                    request.photo());
        }


        // -------------------------------------------------
        // SAVE
        // -------------------------------------------------

        userRepository.save(member);


        return new ApiResponse(
                "Family Member Updated Successfully");
    }


    // =====================================================
    // DELETE / ARCHIVE FAMILY MEMBER
    // =====================================================

    @Override
    public ApiResponse deleteFamilyMember(
            String id,
            DeleteFamilyMemberRequest request) {

        // -------------------------------------------------
        // FIND MEMBER
        // -------------------------------------------------

        User member =
                userRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Family member not found"));


        // -------------------------------------------------
        // FAMILY HEAD CANNOT BE DELETED
        // -------------------------------------------------

        if ("FAMILY_HEAD".equalsIgnoreCase(
                member.getRole())) {

            throw new RuntimeException(
                    "Family Head cannot be deleted");
        }


        // -------------------------------------------------
        // COPY MEMBER INTO ARCHIVE
        // -------------------------------------------------

        DeletedFamilyMember deletedMember =
                DeletedFamilyMember.builder()

                        .originalUserId(
                                member.getId())

                        .fullName(
                                member.getFullName())

                        .email(
                                member.getEmail())

                        .phoneNumber(
                                member.getPhoneNumber())

                        .role(
                                member.getRole())

                        .familyAccountNumber(
                                member.getFamilyAccountNumber())

                        .relationship(
                                member.getRelationship())

                        .dateOfBirth(
                                member.getDateOfBirth())

                        .gender(
                                member.getGender())

                        .occupation(
                                member.getOccupation())

                        .aadhaarNumber(
                                member.getAadhaarNumber())

                        .panNumber(
                                member.getPanNumber())

                        .photo(
                                member.getPhoto())

                        .deletionReason(
                                request.reason())

                        .deletedAt(
                                LocalDateTime.now())

                        .build();


        // -------------------------------------------------
        // SAVE TO ARCHIVE
        // -------------------------------------------------

        deletedFamilyMemberRepository.save(
                deletedMember);


        // -------------------------------------------------
        // FIND FAMILY HEAD
        // -------------------------------------------------

        User familyHead =
                userRepository
                        .findByFamilyAccountNumberAndRole(
                                member.getFamilyAccountNumber(),
                                "FAMILY_HEAD")
                        .orElse(null);


        // -------------------------------------------------
        // REMOVE FROM ACTIVE USERS
        // -------------------------------------------------

        userRepository.delete(member);


        // -------------------------------------------------
        // SEND EMAIL TO FAMILY HEAD
        // -------------------------------------------------

        if (familyHead != null) {

            sendFamilyHeadDeletedEmail(
                    familyHead,
                    member,
                    request.reason());
        }


        // -------------------------------------------------
        // SEND EMAIL TO DELETED MEMBER
        // -------------------------------------------------

        sendDeletedMemberEmail(
                member,
                request.reason());


        return new ApiResponse(
                "Family Member Archived Successfully");
    }


    // =====================================================
    // EMAIL - FAMILY HEAD AFTER MEMBER DELETION
    // =====================================================

    private void sendFamilyHeadDeletedEmail(
            User familyHead,
            User member,
            String reason) {

        if (familyHead.getEmail() == null
                || familyHead.getEmail().isBlank()) {

            return;
        }

        String subject =
                "Family Member Removed - Family Wealth";

        String body =
                "Dear "
                        + familyHead.getFullName()
                        + ",\n\n"

                        + "The following family member has "
                        + "been removed from your "
                        + "Family Wealth account.\n\n"

                        + "Member Name: "
                        + member.getFullName()
                        + "\n"

                        + "Relationship: "
                        + member.getRelationship()
                        + "\n"

                        + "Family Account Number: "
                        + member.getFamilyAccountNumber()
                        + "\n\n"

                        + "Reason for removal:\n"
                        + reason
                        + "\n\n"

                        + "The family member has been removed "
                        + "from the active family account.\n\n"

                        + "Regards,\n"
                        + "Family Wealth Team";


        try {

            emailService.sendEmail(
                    familyHead.getEmail(),
                    subject,
                    body);

        } catch (Exception e) {

            System.err.println(
                    "Failed to send deletion email "
                            + "to Family Head: "
                            + e.getMessage());
        }
    }


    // =====================================================
    // EMAIL - DELETED FAMILY MEMBER
    // =====================================================

    private void sendDeletedMemberEmail(
            User member,
            String reason) {

        if (member.getEmail() == null
                || member.getEmail().isBlank()) {

            return;
        }

        String subject =
                "Family Account Update - Family Wealth";

        String body =
                "Dear "
                        + member.getFullName()
                        + ",\n\n"

                        + "This is to inform you that you "
                        + "have been removed from the "
                        + "Family Wealth family account.\n\n"

                        + "Family Account Number: "
                        + member.getFamilyAccountNumber()
                        + "\n\n"

                        + "Reason for removal:\n"
                        + reason
                        + "\n\n"

                        + "Your access to this family account "
                        + "has been removed.\n\n"

                        + "If you believe this action was taken "
                        + "incorrectly, please contact the "
                        + "Family Wealth team.\n\n"

                        + "Regards,\n"
                        + "Family Wealth Team";


        try {

            emailService.sendEmail(
                    member.getEmail(),
                    subject,
                    body);

        } catch (Exception e) {

            System.err.println(
                    "Failed to send deletion email "
                            + "to family member: "
                            + e.getMessage());
        }
    }


    // =====================================================
    // GET ARCHIVED FAMILY MEMBERS
    // =====================================================

    @Override
    public List<DeletedFamilyMember>
    getDeletedFamilyMembers(
            String familyAccountNumber) {

        return deletedFamilyMemberRepository
                .findByFamilyAccountNumber(
                        familyAccountNumber);
    }

}