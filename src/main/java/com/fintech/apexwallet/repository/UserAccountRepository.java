package com.fintech.apexwallet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.fintech.apexwallet.entity.UserAccount;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserAccountRepository extends JpaRepository<UserAccount, Long> {
    
    // Spring Boot apne aap SQL banayega taaki hum user ko uske naam se dhoondh sakein
    Optional<UserAccount> findByUsername(String username);
}