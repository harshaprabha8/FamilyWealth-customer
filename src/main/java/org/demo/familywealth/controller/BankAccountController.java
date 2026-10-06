package org.demo.familywealth.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.demo.familywealth.dto.request.OpenBankAccountRequest;
import org.demo.familywealth.dto.response.ApiResponse;
import org.demo.familywealth.entity.BankAccount;
import org.demo.familywealth.service.BankAccountService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bank-accounts")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class BankAccountController {

    private final BankAccountService bankAccountService;


    // =====================================================
    // CUSTOMER - OPEN FAMILY BANK ACCOUNT
    // =====================================================

    @PostMapping("/{familyAccountNumber}")
    public ResponseEntity<ApiResponse> openBankAccount(

            @PathVariable String familyAccountNumber,

            @Valid
            @RequestBody
            OpenBankAccountRequest request) {

        ApiResponse response =
                bankAccountService.openBankAccount(
                        familyAccountNumber,
                        request
                );

        return ResponseEntity.ok(response);
    }


    // =====================================================
    // CUSTOMER - GET FAMILY BANK ACCOUNT
    // =====================================================

    @GetMapping("/{familyAccountNumber}")
    public ResponseEntity<BankAccount> getBankAccount(

            @PathVariable String familyAccountNumber) {

        BankAccount bankAccount =
                bankAccountService.getBankAccount(
                        familyAccountNumber
                );

        return ResponseEntity.ok(bankAccount);
    }


    // =====================================================
    // EMPLOYEE - GET PENDING APPLICATIONS
    // =====================================================

    @GetMapping("/pending")
    public ResponseEntity<List<BankAccount>> getPendingAccounts() {

        List<BankAccount> accounts =
                bankAccountService.getPendingAccounts();

        return ResponseEntity.ok(accounts);
    }


    // =====================================================
    // EMPLOYEE - APPROVE ACCOUNT
    // =====================================================

    @PutMapping("/{familyAccountNumber}/approve")
    public ResponseEntity<ApiResponse> approveBankAccount(

            @PathVariable String familyAccountNumber,

            @RequestParam String employeeId) {

        ApiResponse response =
                bankAccountService.approveBankAccount(
                        familyAccountNumber,
                        employeeId
                );

        return ResponseEntity.ok(response);
    }


    // =====================================================
    // EMPLOYEE - REJECT ACCOUNT
    // =====================================================

    @PutMapping("/{familyAccountNumber}/reject")
    public ResponseEntity<ApiResponse> rejectBankAccount(

            @PathVariable String familyAccountNumber,

            @RequestParam String employeeId,

            @RequestParam String rejectionReason) {

        ApiResponse response =
                bankAccountService.rejectBankAccount(
                        familyAccountNumber,
                        employeeId,
                        rejectionReason
                );

        return ResponseEntity.ok(response);
    }
}