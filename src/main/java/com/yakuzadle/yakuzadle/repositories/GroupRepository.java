package com.yakuzadle.yakuzadle.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.yakuzadle.yakuzadle.entity.Group;

public interface GroupRepository extends JpaRepository<Group, Long> {
    
}
