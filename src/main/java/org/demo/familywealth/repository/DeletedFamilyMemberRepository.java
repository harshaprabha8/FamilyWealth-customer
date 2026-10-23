package org.demo.familywealth.repository;

import org.demo.familywealth.entity.DeletedFamilyMember;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface DeletedFamilyMemberRepository
        extends MongoRepository<DeletedFamilyMember, String> {

    List<DeletedFamilyMember> findByFamilyAccountNumber(
            String familyAccountNumber);
}