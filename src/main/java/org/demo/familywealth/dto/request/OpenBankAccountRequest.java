package org.demo.familywealth.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record OpenBankAccountRequest(

        @NotBlank(message = "Account Name is required")
        String accountName,

        @NotBlank(message = "Account Type is required")
        String accountType,

        @NotBlank(message = "Branch is required")
        String branch,

        @NotNull(message = "Initial Deposit is required")
        @DecimalMin(
                value = "0.0",
                inclusive = true,
                message = "Initial Deposit cannot be negative"
        )
        BigDecimal initialDeposit,

        @NotBlank(message = "Nominee Name is required")
        String nomineeName,

        @NotBlank(message = "Nominee Relationship is required")
        String nomineeRelationship,

        @NotBlank(message = "Nominee Date of Birth is required")
        String nomineeDateOfBirth,

        @NotBlank(message = "Nominee Phone Number is required")
        String nomineePhoneNumber,

        boolean debitCard,

        boolean internetBanking,

        boolean mobileBanking
) {
}