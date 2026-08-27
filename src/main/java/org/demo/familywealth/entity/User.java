package org.demo.familywealth.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "users")
public class User {

    @Id
    private String id;

    private String fullName;

    private String email;

    private String phoneNumber;

    private String password;

    private String role;

    private String familyAccountNumber;

    // Family Member Details
    private String relationship;

    private String dateOfBirth;

    private String gender;

    private String occupation;

    // Identity Verification
    private String aadhaarNumber;

    private String panNumber;

    private String photo;
}