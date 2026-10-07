package com.yakuzadle.yakuzadle.mapper;


import com.yakuzadle.yakuzadle.DTO.GameDTO;
import com.yakuzadle.yakuzadle.entity.Game;

public class GameMapper {
    
    public static GameDTO toDTO(Game game){  
        return new GameDTO(game.getId(), game.getNameTitle(), game.getReleaseDate(),game.getIcon());
    }

    public static Game toEntity(GameDTO game){  
        return new Game(game.getId(), game.getNameTitle(), game.getReleaseDate(),game.getIcon());
    }

}
