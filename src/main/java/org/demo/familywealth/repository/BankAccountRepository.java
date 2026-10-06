package org.demo.familywealth.repository;

import org.demo.familywealth.entity.BankAccount;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface BankAccountRepository
        extends MongoRepository<BankAccount, String> {

    Optional<BankAccount> findByFamilyAccountNumber(
            String familyAccountNumber
    );

    boolean existsByFamilyAccountNumber(
            String familyAccountNumber
    );
}