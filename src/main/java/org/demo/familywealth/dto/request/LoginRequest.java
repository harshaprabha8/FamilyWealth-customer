package org.demo.familywealth.dto.request;

import jakarta.validation.constraints.NotBlank;

public record LoginRequest(

        @NotBlank(message = "Family Account Number is required")
        String familyAccountNumber,

        @NotBlank(message = "Password is required")
        String password

) {
}