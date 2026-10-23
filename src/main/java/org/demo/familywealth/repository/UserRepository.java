package org.demo.familywealth.repository;

import org.demo.familywealth.entity.User;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository
        extends MongoRepository<User, String> {

    Optional<User> findByEmail(String email);

    // Used for Family Head login
    Optional<User> findByFamilyAccountNumberAndRole(
            String familyAccountNumber,
            String role);

    // Used for normal family account login
    Optional<User> findByFamilyAccountNumber(
            String familyAccountNumber);

    boolean existsByEmail(String email);

    boolean existsByFamilyAccountNumber(
            String familyAccountNumber);

    List<User> findByFullNameContainingIgnoreCase(
            String fullName);

    // Used to get all members of a family
    List<User> findAllByFamilyAccountNumber(
            String familyAccountNumber);
}