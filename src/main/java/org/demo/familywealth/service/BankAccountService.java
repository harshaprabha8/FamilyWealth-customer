package org.demo.familywealth.service;

import org.demo.familywealth.dto.request.OpenBankAccountRequest;
import org.demo.familywealth.dto.response.ApiResponse;
import org.demo.familywealth.entity.BankAccount;

import java.util.List;

public interface BankAccountService {

    ApiResponse openBankAccount(
            String familyAccountNumber,
            OpenBankAccountRequest request
    );

    BankAccount getBankAccount(
            String familyAccountNumber
    );

    List<BankAccount> getPendingAccounts();

    ApiResponse approveBankAccount(
            String familyAccountNumber,
            String employeeId
    );

    ApiResponse rejectBankAccount(
            String familyAccountNumber,
            String employeeId,
            String rejectionReason
    );
}