package org.demo.familywealth.service;

import org.demo.familywealth.dto.request.AddFamilyMemberRequest;
import org.demo.familywealth.dto.request.DeleteFamilyMemberRequest;
import org.demo.familywealth.dto.request.UpdateFamilyMemberRequest;
import org.demo.familywealth.dto.response.ApiResponse;
import org.demo.familywealth.entity.DeletedFamilyMember;
import org.demo.familywealth.entity.User;

import java.util.List;

public interface FamilyMemberService {

    // Add Family Member
    ApiResponse addFamilyMember(
            String familyAccountNumber,
            AddFamilyMemberRequest request
    );


    // Get Active Family Members
    List<User> getFamilyMembers(
            String familyAccountNumber
    );


    // Update Family Member
    ApiResponse updateFamilyMember(
            String familyAccountNumber,
            String id,
            UpdateFamilyMemberRequest request
    );


    // Delete / Archive Family Member
    ApiResponse deleteFamilyMember(
            String id,
            DeleteFamilyMemberRequest request
    );


    // Get Archived Family Members
    List<DeletedFamilyMember> getDeletedFamilyMembers(
            String familyAccountNumber
    );

}