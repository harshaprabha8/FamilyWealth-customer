package org.demo.familywealth.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record UpdateFamilyMemberRequest(

        @Size(min = 3, max = 50)
        @Pattern(regexp = "^[a-zA-Z ]+$")
        String fullName,

        String relationship,

        String dateOfBirth,

        String gender,

        @Pattern(regexp = "^[6-9][0-9]{9}$")
        String phoneNumber,

        @Email
        @Size(max = 100)
        String email,

        @Size(max = 100)
        String occupation,

        @Pattern(regexp = "^[0-9]{12}$")
        String aadhaarNumber,

        @Pattern(regexp = "^[A-Z]{5}[0-9]{4}[A-Z]{1}$")
        String panNumber,

        String photo
) {
}