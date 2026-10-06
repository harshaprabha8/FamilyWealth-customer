package org.demo.familywealth.service;

import org.demo.familywealth.dto.request.AddFamilyMemberRequest;
import org.demo.familywealth.dto.request.UpdateFamilyMemberRequest;
import org.demo.familywealth.dto.response.ApiResponse;
import org.demo.familywealth.entity.User;

import java.util.List;

public interface FamilyMemberService {

    // ADD FAMILY MEMBER
    ApiResponse addFamilyMember(
            String familyAccountNumber,
            AddFamilyMemberRequest request
    );

    // GET ALL FAMILY MEMBERS
    List<User> getFamilyMembers(
            String familyAccountNumber
    );

    // UPDATE FAMILY MEMBER
    ApiResponse updateFamilyMember(
            String familyAccountNumber,
            String memberId,
            UpdateFamilyMemberRequest request
    );

    // DELETE FAMILY MEMBER
    ApiResponse deleteFamilyMember(
            String familyAccountNumber,
            String memberId
    );
}