package com.example.secureJwt.repository;

import com.example.secureJwt.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
    boolean existsByUsername(String username);

    @Modifying
    @Transactional
    @Query("UPDATE User u SET u.failedAttempts = :attempts WHERE u.username = :username")
    void updateFailedAttempts (String username, int attempts);


    @Modifying
    @Transactional
    @Query("UPDATE User u SET u.accountNonLocked = :nonLocked WHERE u.username = :username")
    void updateAccountLockStatus (String username, boolean nonLocked);

}
