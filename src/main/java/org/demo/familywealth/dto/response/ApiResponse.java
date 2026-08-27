package org.demo.familywealth.dto.response;

public record ApiResponse(
        String message,
        String familyAccountNumber
) {

    public ApiResponse(String message) {
        this(message, null);
    }
}