package org.demo.familywealth.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record RegisterRequest(

        @NotBlank(message = "Full Name is required")
        @Size(min = 3, max = 50)
        String fullName,

        @NotBlank(message = "Email is required")
        @Email(message = "Invalid email format")
        String email,

        @Pattern(
                regexp = "^[6-9][0-9]{9}$",
                message = "Phone number must be 10 digits and start with 6-9"
        )
        String phoneNumber,

        @NotBlank(message = "Password is required")
        @Pattern(
                regexp =
                        "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&]).{8,20}$",
                message =
                        "Password must contain uppercase, lowercase, number and special character"
        )
        String password,

        @NotBlank(message = "Confirm Password is required")
        String confirmPassword

) {
}