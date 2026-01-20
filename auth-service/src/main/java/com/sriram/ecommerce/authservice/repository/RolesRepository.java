package com.sriram.ecommerce.authservice.repository;

import com.sriram.ecommerce.authservice.model.Roles;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RolesRepository extends JpaRepository<Roles, Integer> {
}