package org.demo.familywealth.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record AddFamilyMemberRequest(

        @NotBlank(message = "Full Name is required")
        @Size(min = 3, max = 50)
        String fullName,

        @NotBlank(message = "Relationship is required")
        String relationship,

        @NotBlank(message = "Date of Birth is required")
        String dateOfBirth,

        @NotBlank(message = "Gender is required")
        String gender,

        @NotBlank(message = "Phone Number is required")
        @Pattern(
                regexp = "^[6-9][0-9]{9}$",
                message = "Phone number must be 10 digits and start with 6-9"
        )
        String phoneNumber,

        @Email(message = "Invalid email format")
        String email,

        @Size(max = 100)
        String occupation,

        @NotBlank(message = "Aadhaar Number is required")
        @Pattern(
                regexp = "^[0-9]{12}$",
                message = "Aadhaar number must be 12 digits"
        )
        String aadhaarNumber,

        @NotBlank(message = "PAN Number is required")
        @Pattern(
                regexp = "^[A-Z]{5}[0-9]{4}[A-Z]{1}$",
                message = "Invalid PAN format"
        )
        String panNumber,

        String photo,

        @NotBlank(message = "Password is required")
        @Pattern(
                regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&]).{8,20}$",
                message = "Password must contain uppercase, lowercase, number and special character"
        )
        String password,

        @NotBlank(message = "Confirm Password is required")
        String confirmPassword
) {
}