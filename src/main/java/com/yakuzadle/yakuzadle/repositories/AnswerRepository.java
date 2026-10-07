package com.yakuzadle.yakuzadle.repositories;

import java.time.LocalDate;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.yakuzadle.yakuzadle.entity.Answer;

public interface AnswerRepository extends JpaRepository<Answer, Long>{
    
    Optional<Answer> findByFecha(LocalDate fecha);

}
