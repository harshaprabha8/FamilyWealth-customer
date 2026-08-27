package org.demo.familywealth.dto.response;

public record LoginResponse(

        String token,
        String fullName,
        String email,
        String familyAccountNumber

) {
}