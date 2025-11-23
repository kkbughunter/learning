package com.application.backend.repository;

import com.application.backend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmailAndCompanyId(String email, Integer companyId);
    Optional<User> findByUsernameAndCompanyId(String username, Integer companyId);
    boolean existsByEmailAndCompanyId(String email, Integer companyId);
    boolean existsByUsernameAndCompanyId(String username, Integer companyId);
}