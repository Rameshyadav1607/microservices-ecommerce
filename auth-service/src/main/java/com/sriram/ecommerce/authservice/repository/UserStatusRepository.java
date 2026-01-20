package com.sriram.ecommerce.authservice.repository;

import com.sriram.ecommerce.authservice.model.UserStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface UserStatusRepository extends JpaRepository<UserStatus, Integer> {
    Optional<UserStatus> findByStatusCodeIgnoreCase(String statusCode);
}