package com.yakuzadle.yakuzadle.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.yakuzadle.yakuzadle.entity.AppUser;
import java.util.Optional;

public interface UserRepository extends JpaRepository<AppUser, Long> {
 
    Optional<AppUser> findByUsername(String username);
 
    boolean existsByUsername(String username);
}
 

