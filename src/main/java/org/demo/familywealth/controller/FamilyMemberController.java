package org.demo.familywealth.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.demo.familywealth.dto.request.AddFamilyMemberRequest;
import org.demo.familywealth.dto.request.DeleteFamilyMemberRequest;
import org.demo.familywealth.dto.request.UpdateFamilyMemberRequest;
import org.demo.familywealth.dto.response.ApiResponse;
import org.demo.familywealth.entity.DeletedFamilyMember;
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


    // =====================================================
    // ADD FAMILY MEMBER
    // =====================================================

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


    // =====================================================
    // GET ACTIVE FAMILY MEMBERS
    // =====================================================

    @GetMapping("/{familyAccountNumber}")
    public ResponseEntity<List<User>> getFamilyMembers(
            @PathVariable String familyAccountNumber) {

        List<User> members =
                familyMemberService.getFamilyMembers(
                        familyAccountNumber
                );

        return ResponseEntity.ok(members);
    }


    // =====================================================
    // UPDATE FAMILY MEMBER
    // =====================================================

    @PutMapping("/{familyAccountNumber}/{id}")
    public ResponseEntity<ApiResponse> updateFamilyMember(
            @PathVariable String familyAccountNumber,
            @PathVariable String id,
            @Valid @RequestBody UpdateFamilyMemberRequest request) {

        ApiResponse response =
                familyMemberService.updateFamilyMember(
                        familyAccountNumber,
                        id,
                        request
                );

        return ResponseEntity.ok(response);
    }


    // =====================================================
    // GET ARCHIVED FAMILY MEMBERS
    // =====================================================

    @GetMapping("/deleted/{familyAccountNumber}")
    public ResponseEntity<List<DeletedFamilyMember>>
    getDeletedFamilyMembers(
            @PathVariable String familyAccountNumber) {

        List<DeletedFamilyMember> members =
                familyMemberService.getDeletedFamilyMembers(
                        familyAccountNumber
                );

        return ResponseEntity.ok(members);
    }


    // =====================================================
    // DELETE / ARCHIVE FAMILY MEMBER
    // =====================================================

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteFamilyMember(
            @PathVariable String id,
            @Valid @RequestBody DeleteFamilyMemberRequest request) {

        ApiResponse response =
                familyMemberService.deleteFamilyMember(
                        id,
                        request
                );

        return ResponseEntity.ok(response);
    }

}