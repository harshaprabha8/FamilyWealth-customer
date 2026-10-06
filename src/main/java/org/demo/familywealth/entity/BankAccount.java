package org.demo.familywealth.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "bank_accounts")
public class BankAccount {

    @Id
    private String id;

    /*
     * This is both:
     * Family Account Number
     * AND
     * Bank Account Number
     */
    private String familyAccountNumber;

    private String accountName;

    private String accountType;

    private String branch;

    private BigDecimal openingBalance;

    private BigDecimal currentBalance;

    // Nominee details
    private String nomineeName;

    private String nomineeRelationship;

    private String nomineeDateOfBirth;

    private String nomineePhoneNumber;

    // Banking services
    private boolean debitCard;

    private boolean internetBanking;

    private boolean mobileBanking;

    /*
     * PENDING
     * APPROVED
     * REJECTED
     * ACTIVE
     */
    private String status;

    // Employee verification details
    private String verifiedBy;

    private LocalDateTime verifiedAt;

    private String rejectionReason;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}