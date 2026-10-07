package com.yakuzadle.yakuzadle.services;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.yakuzadle.yakuzadle.DTO.GameDTO;

import com.yakuzadle.yakuzadle.entity.Game;
import com.yakuzadle.yakuzadle.mapper.GameMapper;

import com.yakuzadle.yakuzadle.repositories.GameRepository;


public class GameService {
    
    private final GameRepository gameRepository;

    public GameService(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    @Transactional(readOnly = true)
    public List<GameDTO> findAll() {
        return gameRepository.findAll().stream()
                .map(GameMapper::toDTO)
                .toList();
    }

    @Transactional
    public GameDTO create(GameDTO dto) {
        Game game = new Game();
        game.setNameTitle(dto.getNameTitle());
        game.setReleaseDate(dto.getReleaseDate());
        game.setIcon(dto.getIcon());
        return GameMapper.toDTO(gameRepository.save(game));
    }

    // findById, update y delete siguen la misma estructura


    @Transactional(readOnly = true)
    public GameDTO findById(Long id) {
        return GameMapper.toDTO(getGameOrThrow(id));
    }

    private Game getGameOrThrow(Long id) {
        return gameRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "No existe el personaje con id " + id));
    }

    @Transactional
    public GameDTO update(Long id, GameDTO dto){

        Game game = getGameOrThrow(id);
        applyDtoToEntity(game,dto);
        return GameMapper.toDTO(game);
    }

    private void applyDtoToEntity(Game game, GameDTO dto) {
       game.setIcon(dto.getIcon());
       game.setNameTitle(dto.getNameTitle());
       game.setReleaseDate(dto.getReleaseDate());
    }

    @Transactional
    public void delete(Long id) {
        if (!gameRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "No existe el personaje con id " + id);
        }
        gameRepository.deleteById(id);
    }



}
