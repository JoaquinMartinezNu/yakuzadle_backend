package com.yakuzadle.yakuzadle.DTO;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter 
@Setter 
@NoArgsConstructor 
@AllArgsConstructor 
public class AnswerDTO {
    private Long id;
    private LocalDate fecha;
    private GameCharacterDTO personaje;
}
