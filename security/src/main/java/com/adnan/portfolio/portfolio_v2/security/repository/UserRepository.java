package com.adnan.portfolio.portfolio_v2.security.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.adnan.portfolio.portfolio_v2.security.entity.Users;

public interface UserRepository extends JpaRepository<Users, Integer>{
    Users findByUsername(String username);
    
}
