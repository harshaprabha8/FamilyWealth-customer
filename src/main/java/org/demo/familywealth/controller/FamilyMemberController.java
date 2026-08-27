package org.demo.familywealth.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.demo.familywealth.dto.request.AddFamilyMemberRequest;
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

    /**
     * Add Family Member
     */
    @PostMapping("/{familyAccountNumber}")
    public ResponseEntity<ApiResponse> addFamilyMember(
            @PathVariable String familyAccountNumber,
            @Valid @RequestBody AddFamilyMemberRequest request) {

        ApiResponse response =
                familyMemberService.addFamilyMember(
                        familyAccountNumber,
                        request);

        return ResponseEntity.ok(response);
    }

    /**
     * Get all Family Members
     */
    @GetMapping("/{familyAccountNumber}")
    public ResponseEntity<List<User>> getFamilyMembers(
            @PathVariable String familyAccountNumber) {

        List<User> members =
                familyMemberService.getFamilyMembers(
                        familyAccountNumber);

        return ResponseEntity.ok(members);
    }
}