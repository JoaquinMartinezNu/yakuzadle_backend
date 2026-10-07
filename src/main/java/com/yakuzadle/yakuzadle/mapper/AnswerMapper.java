package com.yakuzadle.yakuzadle.mapper;

import com.yakuzadle.yakuzadle.DTO.AnswerDTO;
import com.yakuzadle.yakuzadle.DTO.GameCharacterDTO;
import com.yakuzadle.yakuzadle.entity.Answer;
import com.yakuzadle.yakuzadle.entity.GameCharacter;

public class AnswerMapper {
    
    public static AnswerDTO toDTO(Answer answer){

        GameCharacterDTO game = GameCharacterMapper.toDTO(answer.getPersonaje());

        return new AnswerDTO(answer.getId(),answer.getFecha(),game);
    }

    public static Answer toEntity(AnswerDTO answer){

        GameCharacter game = GameCharacterMapper.toEntity(answer.getPersonaje());

        return new Answer(answer.getId(),answer.getFecha(),game);
    }
/*
    public static GameDTO toDTO(Game game){  
        return new GameDTO(game.getId(), game.getNameTitle(), game.getReleaseDate(),game.getIcon());
    }

    public static Game toEntity(GameDTO game){  
        return new Game(game.getId(), game.getNameTitle(), game.getReleaseDate(),game.getIcon());
    }


*/

}
