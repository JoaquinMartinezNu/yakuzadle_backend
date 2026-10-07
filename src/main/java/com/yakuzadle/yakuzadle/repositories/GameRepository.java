package com.yakuzadle.yakuzadle.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.yakuzadle.yakuzadle.entity.Game;

public interface GameRepository extends JpaRepository<Game, Long> {
    
}
