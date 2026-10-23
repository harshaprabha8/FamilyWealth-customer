package org.demo.familywealth.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record DeleteFamilyMemberRequest(

        @NotBlank(message = "Deletion reason is required")
        @Size(
                max = 500,
                message = "Deletion reason cannot exceed 500 characters"
        )
        String reason

) {
}