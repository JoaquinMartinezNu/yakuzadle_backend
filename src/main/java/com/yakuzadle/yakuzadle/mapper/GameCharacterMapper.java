package com.yakuzadle.yakuzadle.mapper;

import java.util.Set;
import java.util.stream.Collectors;

import com.yakuzadle.yakuzadle.DTO.GameCharacterDTO;
import com.yakuzadle.yakuzadle.DTO.GameDTO;
import com.yakuzadle.yakuzadle.DTO.GroupDTO;
import com.yakuzadle.yakuzadle.entity.Game;
import com.yakuzadle.yakuzadle.entity.GameCharacter;
import com.yakuzadle.yakuzadle.entity.Group;

public class GameCharacterMapper {
    
    public static GameCharacterDTO toDTO(GameCharacter character){

        Set<GroupDTO> groups = character.getGroups().stream().map(GroupMapper::toDTO).collect(Collectors.toSet());

        Set<GameDTO> games = character.getGames().stream().map(GameMapper::toDTO).collect(Collectors.toSet());

        return new GameCharacterDTO(character.getId(), character.getName(), character.getSex(), character.getOccupation(),
                character.getInvolvement(),character.isKaraoke(),character.getColorHair(),groups,games,character.getIcon());
    }


    public static GameCharacter toEntity(GameCharacterDTO character){

        Set<Group> groups = character.getGroups().stream().map(GroupMapper::tEntity).collect(Collectors.toSet());

        Set<Game> games = character.getGames().stream().map(GameMapper::toEntity).collect(Collectors.toSet());

        return new GameCharacter(character.getId(), character.getName(), character.getSex(), character.getOccupation(),
                character.getInvolvement(),character.isKaraoke(),character.getColorHair(),groups,games,character.getIcon());
    }



}
