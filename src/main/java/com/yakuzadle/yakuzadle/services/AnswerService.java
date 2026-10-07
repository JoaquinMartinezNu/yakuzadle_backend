package com.yakuzadle.yakuzadle.services;

import java.time.LocalDate;
import java.util.Collections;
import java.util.Comparator;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.yakuzadle.yakuzadle.DTO.AnswerDTO;
import com.yakuzadle.yakuzadle.DTO.GameCharacterDTO;
import com.yakuzadle.yakuzadle.DTO.GameDTO;
import com.yakuzadle.yakuzadle.DTO.GroupDTO;
import com.yakuzadle.yakuzadle.entity.Answer;

import com.yakuzadle.yakuzadle.enums.Clue;
import com.yakuzadle.yakuzadle.mapper.AnswerMapper;
import com.yakuzadle.yakuzadle.mapper.GameCharacterMapper;
import com.yakuzadle.yakuzadle.repositories.AnswerRepository;
import com.yakuzadle.yakuzadle.util.ResponseCharacter;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service 
public class AnswerService {

    private final AnswerRepository repository;
    private final GameCharacterService gameCharacterService;
    private static final Comparator<GameDTO> porFechaYId = Comparator.comparing(GameDTO::getReleaseDate).thenComparing(GameDTO::getId);

    public AnswerService(AnswerRepository repository, GameCharacterService gameCharacterService) {
        this.repository = repository;
        this.gameCharacterService = gameCharacterService;
    }
    

    private AnswerDTO getTodayAnswer(){
        
        LocalDate today = LocalDate.now();

        Answer todayAnswer = repository.findByFecha(today).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "No existe respuesta para " + today) );

        return AnswerMapper.toDTO(todayAnswer);

    }

    @Transactional(readOnly = true)
    public ResponseCharacter getClue(Long id){        
        
        ResponseCharacter response = new ResponseCharacter();
        
        GameCharacterDTO todayCharacter = getTodayAnswer().getPersonaje();
        
        response.setCorrect(todayCharacter.getId().equals(id));


        GameCharacterDTO character = gameCharacterService.findById(id);

        boolean valueName = todayCharacter.getName().equalsIgnoreCase(character.getName());
        boolean valuekaraoke = todayCharacter.isKaraoke() == character.isKaraoke();
        boolean valueSex = todayCharacter.getSex().equalsIgnoreCase(character.getSex());

        response.setName(valueName);
        response.setKaraoke(valuekaraoke);
        response.setSex(valueSex);

        Clue valueInvolvement = compareSets(todayCharacter.getInvolvement(),character.getInvolvement());
        Clue valueColorHair = compareSets(todayCharacter.getColorHair(),character.getColorHair());
        Clue valueOccupation = compareSets(todayCharacter.getOccupation(),character.getOccupation());

        response.setInvolvement(valueInvolvement);
        response.setColorHair(valueColorHair);
        response.setOccupation(valueOccupation);

        Set<Long> gruposToday = todayCharacter.getGroups().stream().map(GroupDTO::getId).collect(Collectors.toSet());
        Set<Long> gruposGuess = character.getGroups().stream().map(GroupDTO::getId).collect(Collectors.toSet());

        Clue valueGroups = compareSets(gruposToday,gruposGuess);
        response.setGroups(valueGroups);

        Optional<GameDTO> firstGameToday = todayCharacter.getGames().stream().min(porFechaYId);
        Optional<GameDTO> lastGameToday = todayCharacter.getGames().stream().max(porFechaYId);

        Optional<GameDTO> firstGameGuess = character.getGames().stream().min(porFechaYId);
        Optional<GameDTO> lastGameGuess = character.getGames().stream().max(porFechaYId);

        response.setFirstAppereance(compareGames(firstGameToday, firstGameGuess));
        response.setLastAppereance(compareGames(lastGameToday, lastGameGuess));


        return response;
    }

    private <T> Clue compareSets(Set<T> objetivo, Set<T> intento) {

        if (objetivo.equals(intento)) {
            return Clue.TRUE;                 // coinciden todos
        }
        if (!Collections.disjoint(objetivo, intento)) {
            return Clue.CLOSE;                 // al menos uno en común
        }
        return Clue.FALSE;                    // ninguno en común
    }


    private Clue compareGames(Optional<GameDTO> objetivo, Optional<GameDTO> intento) {
        if (objetivo.isEmpty() && intento.isEmpty()) {
            return Clue.TRUE;      // ninguno tiene juegos: coinciden
        }
        if (objetivo.isEmpty() || intento.isEmpty()) {
            return Clue.FALSE;     // solo uno tiene juegos
        }
        return compareGames(objetivo.get(), intento.get());
    }

    private Clue compareGames(GameDTO objetivo, GameDTO intento){

        if(objetivo.getId().equals(intento.getId())){
            return Clue.TRUE;               // Es el mismo juego
        }

        if(objetivo.getReleaseDate().isAfter(intento.getReleaseDate())){
            return Clue.LATER;              // El juego es mas nuevo
        }

        if(objetivo.getReleaseDate().isBefore(intento.getReleaseDate())){
            return Clue.EARLIER;              // El juego es mas viejo
        }

        return Clue.SAME_DATE;                  // Es misma fecha pero diferente juego
    }
    


}
