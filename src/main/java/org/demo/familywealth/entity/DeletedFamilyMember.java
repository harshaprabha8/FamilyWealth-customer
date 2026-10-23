package org.demo.familywealth.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "deleted_family_members")
public class DeletedFamilyMember {

    @Id
    private String id;

    private String originalUserId;

    private String fullName;

    private String email;

    private String phoneNumber;

    private String role;

    private String familyAccountNumber;

    private String relationship;

    private String dateOfBirth;

    private String gender;

    private String occupation;

    private String aadhaarNumber;

    private String panNumber;

    private String photo;

    private String deletionReason;

    private LocalDateTime deletedAt;
}