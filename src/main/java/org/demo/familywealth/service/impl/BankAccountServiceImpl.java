package org.demo.familywealth.service.impl;

import lombok.RequiredArgsConstructor;

import org.demo.familywealth.dto.request.OpenBankAccountRequest;
import org.demo.familywealth.dto.response.ApiResponse;
import org.demo.familywealth.entity.BankAccount;
import org.demo.familywealth.repository.BankAccountRepository;
import org.demo.familywealth.repository.UserRepository;
import org.demo.familywealth.service.BankAccountService;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BankAccountServiceImpl
        implements BankAccountService {

    private final BankAccountRepository bankAccountRepository;

    private final UserRepository userRepository;


    // =====================================================
    // OPEN FAMILY BANK ACCOUNT
    // =====================================================

    @Override
    public ApiResponse openBankAccount(
            String familyAccountNumber,
            OpenBankAccountRequest request) {

        // -------------------------------------------------
        // 1. Check whether family exists
        // -------------------------------------------------

        boolean familyExists =
                userRepository.existsByFamilyAccountNumber(
                        familyAccountNumber
                );

        if (!familyExists) {

            throw new RuntimeException(
                    "Family account not found"
            );
        }


        // -------------------------------------------------
        // 2. Check whether bank account already exists
        // -------------------------------------------------

        boolean accountExists =
                bankAccountRepository
                        .existsByFamilyAccountNumber(
                                familyAccountNumber
                        );

        if (accountExists) {

            throw new RuntimeException(
                    "Bank account already exists for this family"
            );
        }


        // -------------------------------------------------
        // 3. Create bank account
        // -------------------------------------------------

        BankAccount bankAccount =
                BankAccount.builder()

                        /*
                         * Family Account Number is also
                         * the Bank Account Number.
                         */
                        .familyAccountNumber(
                                familyAccountNumber
                        )

                        .accountName(
                                request.accountName()
                        )

                        .accountType(
                                request.accountType()
                        )

                        .branch(
                                request.branch()
                        )

                        .openingBalance(
                                request.initialDeposit()
                        )

                        .currentBalance(
                                request.initialDeposit()
                        )

                        // Nominee
                        .nomineeName(
                                request.nomineeName()
                        )

                        .nomineeRelationship(
                                request.nomineeRelationship()
                        )

                        .nomineeDateOfBirth(
                                request.nomineeDateOfBirth()
                        )

                        .nomineePhoneNumber(
                                request.nomineePhoneNumber()
                        )

                        // Banking services
                        .debitCard(
                                request.debitCard()
                        )

                        .internetBanking(
                                request.internetBanking()
                        )

                        .mobileBanking(
                                request.mobileBanking()
                        )

                        /*
                         * Application starts as PENDING.
                         */
                        .status("PENDING")

                        .createdAt(
                                LocalDateTime.now()
                        )

                        .updatedAt(
                                LocalDateTime.now()
                        )

                        .build();


        // -------------------------------------------------
        // 4. Save to MongoDB
        // -------------------------------------------------

        bankAccountRepository.save(
                bankAccount
        );


        // -------------------------------------------------
        // 5. Return response
        // -------------------------------------------------

        return new ApiResponse(
                "Bank Account Application Submitted Successfully"
        );
    }


    // =====================================================
    // GET FAMILY BANK ACCOUNT
    // =====================================================

    @Override
    public BankAccount getBankAccount(
            String familyAccountNumber) {

        return bankAccountRepository
                .findByFamilyAccountNumber(
                        familyAccountNumber
                )
                .orElseThrow(() ->
                        new RuntimeException(
                                "Bank account not found"
                        )
                );
    }


    // =====================================================
    // GET PENDING ACCOUNTS
    // =====================================================

    @Override
    public List<BankAccount> getPendingAccounts() {

        return bankAccountRepository
                .findAll()
                .stream()
                .filter(account ->
                        "PENDING".equalsIgnoreCase(
                                account.getStatus()
                        )
                )
                .toList();
    }


    // =====================================================
    // APPROVE ACCOUNT
    // =====================================================

    @Override
    public ApiResponse approveBankAccount(
            String familyAccountNumber,
            String employeeId) {

        BankAccount bankAccount =
                bankAccountRepository
                        .findByFamilyAccountNumber(
                                familyAccountNumber
                        )
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Bank account not found"
                                )
                        );


        if (!"PENDING".equalsIgnoreCase(
                bankAccount.getStatus())) {

            throw new RuntimeException(
                    "Only pending applications can be approved"
            );
        }


        bankAccount.setStatus("ACTIVE");

        bankAccount.setVerifiedBy(
                employeeId
        );

        bankAccount.setVerifiedAt(
                LocalDateTime.now()
        );

        bankAccount.setUpdatedAt(
                LocalDateTime.now()
        );


        bankAccountRepository.save(
                bankAccount
        );


        return new ApiResponse(
                "Bank Account Approved Successfully"
        );
    }


    // =====================================================
    // REJECT ACCOUNT
    // =====================================================

    @Override
    public ApiResponse rejectBankAccount(
            String familyAccountNumber,
            String employeeId,
            String rejectionReason) {

        BankAccount bankAccount =
                bankAccountRepository
                        .findByFamilyAccountNumber(
                                familyAccountNumber
                        )
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Bank account not found"
                                )
                        );


        if (!"PENDING".equalsIgnoreCase(
                bankAccount.getStatus())) {

            throw new RuntimeException(
                    "Only pending applications can be rejected"
            );
        }


        if (
                rejectionReason == null ||
                        rejectionReason.isBlank()
        ) {

            throw new IllegalArgumentException(
                    "Rejection reason is required"
            );
        }


        bankAccount.setStatus("REJECTED");

        bankAccount.setVerifiedBy(
                employeeId
        );

        bankAccount.setVerifiedAt(
                LocalDateTime.now()
        );

        bankAccount.setRejectionReason(
                rejectionReason
        );

        bankAccount.setUpdatedAt(
                LocalDateTime.now()
        );


        bankAccountRepository.save(
                bankAccount
        );


        return new ApiResponse(
                "Bank Account Application Rejected"
        );
    }
}