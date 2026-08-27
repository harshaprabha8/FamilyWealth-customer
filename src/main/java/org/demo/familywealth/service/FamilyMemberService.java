package org.demo.familywealth.service;

import org.demo.familywealth.dto.request.AddFamilyMemberRequest;
import org.demo.familywealth.dto.response.ApiResponse;
import org.demo.familywealth.entity.User;

import java.util.List;

public interface FamilyMemberService {

    ApiResponse addFamilyMember(
            String familyAccountNumber,
            AddFamilyMemberRequest request);

    List<User> getFamilyMembers(
            String familyAccountNumber);
}