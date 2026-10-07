package com.yakuzadle.yakuzadle.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.yakuzadle.yakuzadle.entity.GameCharacter;

public interface CharacterRepository extends JpaRepository<GameCharacter, Long> {
    
}