package com.sriram.ecommerce.authservice.repository;

import com.sriram.ecommerce.authservice.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsersRepository extends JpaRepository<Users, Integer> {
    boolean existsByEmailId(String emailId);
}