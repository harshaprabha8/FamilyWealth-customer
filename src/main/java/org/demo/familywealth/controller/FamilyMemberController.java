package org.demo.familywealth.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.demo.familywealth.dto.request.AddFamilyMemberRequest;
import org.demo.familywealth.dto.request.UpdateFamilyMemberRequest;
import org.demo.familywealth.dto.response.ApiResponse;
import org.demo.familywealth.entity.User;
import org.demo.familywealth.service.FamilyMemberService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/family-members")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class FamilyMemberController {

    private final FamilyMemberService familyMemberService;


    // ============================================================
    // ADD FAMILY MEMBER
    // ============================================================

    @PostMapping("/{familyAccountNumber}")
    public ResponseEntity<ApiResponse> addFamilyMember(
            @PathVariable String familyAccountNumber,
            @Valid @RequestBody AddFamilyMemberRequest request) {

        ApiResponse response =
                familyMemberService.addFamilyMember(
                        familyAccountNumber,
                        request
                );

        return ResponseEntity.ok(response);
    }


    // ============================================================
    // GET ALL FAMILY MEMBERS
    // ============================================================

    @GetMapping("/{familyAccountNumber}")
    public ResponseEntity<List<User>> getFamilyMembers(
            @PathVariable String familyAccountNumber) {

        List<User> members =
                familyMemberService.getFamilyMembers(
                        familyAccountNumber
                );

        return ResponseEntity.ok(members);
    }


    // ============================================================
    // UPDATE FAMILY MEMBER
    // ============================================================

    @PutMapping("/{familyAccountNumber}/{memberId}")
    public ResponseEntity<ApiResponse> updateFamilyMember(
            @PathVariable String familyAccountNumber,
            @PathVariable String memberId,
            @Valid @RequestBody UpdateFamilyMemberRequest request) {

        ApiResponse response =
                familyMemberService.updateFamilyMember(
                        familyAccountNumber,
                        memberId,
                        request
                );

        return ResponseEntity.ok(response);
    }


    // ============================================================
    // DELETE FAMILY MEMBER
    // ============================================================

    @DeleteMapping("/{familyAccountNumber}/{memberId}")
    public ResponseEntity<ApiResponse> deleteFamilyMember(
            @PathVariable String familyAccountNumber,
            @PathVariable String memberId) {

        ApiResponse response =
                familyMemberService.deleteFamilyMember(
                        familyAccountNumber,
                        memberId
                );

        return ResponseEntity.ok(response);
    }
}