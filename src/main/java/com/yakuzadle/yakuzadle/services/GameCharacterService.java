package com.yakuzadle.yakuzadle.services;


import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
 
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
 
import com.yakuzadle.yakuzadle.DTO.GameCharacterDTO;
import com.yakuzadle.yakuzadle.DTO.GameDTO;
import com.yakuzadle.yakuzadle.DTO.GroupDTO;
import com.yakuzadle.yakuzadle.entity.GameCharacter;
import com.yakuzadle.yakuzadle.entity.Game;
import com.yakuzadle.yakuzadle.entity.Group;
import com.yakuzadle.yakuzadle.mapper.GameCharacterMapper;
import com.yakuzadle.yakuzadle.repositories.CharacterRepository;
import com.yakuzadle.yakuzadle.repositories.GameRepository;
import com.yakuzadle.yakuzadle.repositories.GroupRepository;


@Service 
public class GameCharacterService {
    private final CharacterRepository characterRepository;
    private final GroupRepository groupRepository;
    private final GameRepository gameRepository;

    public GameCharacterService(CharacterRepository characterRepository,
                            GroupRepository groupRepository,
                            GameRepository gameRepository) {
        this.characterRepository = characterRepository;
        this.groupRepository = groupRepository;
        this.gameRepository = gameRepository;
    }

        // ---------- LECTURA ----------
 
    @Transactional(readOnly = true)
    public List<GameCharacterDTO> findAll() {
        return characterRepository.findAll().stream()
                .map(GameCharacterMapper::toDTO)
                .toList();
    }
 
    @Transactional(readOnly = true)
    public GameCharacterDTO findById(Long id) {
        return GameCharacterMapper.toDTO(getCharacterOrThrow(id));
    }

    private GameCharacter getCharacterOrThrow(Long id) {
        return characterRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "No existe el personaje con id " + id));
    }


    @Transactional
    public GameCharacterDTO create(GameCharacterDTO dto) {
        GameCharacter character = new GameCharacter();
        applyDtoToEntity(character, dto);
        GameCharacter saved = characterRepository.save(character);
        return GameCharacterMapper.toDTO(saved);
    }

    @Transactional
    public GameCharacterDTO update(Long id, GameCharacterDTO dto) {
        GameCharacter character = getCharacterOrThrow(id);
        applyDtoToEntity(character, dto);
        // No hace falta save(): la entidad está "gestionada" dentro de la transacción
        // y Hibernate detecta los cambios y los guarda al terminar el método.
        return GameCharacterMapper.toDTO(character);
    }

    @Transactional
    public void delete(Long id) {
        if (!characterRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "No existe el personaje con id " + id);
        }
        characterRepository.deleteById(id);
    }




    private void applyDtoToEntity(GameCharacter character, GameCharacterDTO dto) {
        character.setName(dto.getName());
        character.setSex(dto.getSex());
        character.setOccupation(dto.getOccupation());
        character.setKaraoke(dto.isKaraoke());
        character.setColorHair(dto.getColorHair());
 
        character.getInvolvement().clear();
        if (dto.getInvolvement() != null) {
            character.getInvolvement().addAll(dto.getInvolvement());
        }
 
        character.getGroups().clear();
        character.getGroups().addAll(resolveGroups(dto.getGroups()));
 
        character.getGames().clear();
        character.getGames().addAll(resolveGames(dto.getGames()));
    }

    private Set<Group> resolveGroups(Set<GroupDTO> groupDTOs) {
        if (groupDTOs == null || groupDTOs.isEmpty()) {
            return new HashSet<>();
        }
        Set<Long> ids = groupDTOs.stream()
                .map(GroupDTO::getId)
                .collect(Collectors.toSet());
 
        List<Group> found = groupRepository.findAllById(ids);
        if (found.size() != ids.size()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Uno o más grupos no existen");
        }
        return new HashSet<>(found);
    }
 
    private Set<Game> resolveGames(Set<GameDTO> gameDTOs) {
        if (gameDTOs == null || gameDTOs.isEmpty()) {
            return new HashSet<>();
        }
        Set<Long> ids = gameDTOs.stream()
                .map(GameDTO::getId)
                .collect(Collectors.toSet());
 
        List<Game> found = gameRepository.findAllById(ids);
        if (found.size() != ids.size()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Uno o más juegos no existen");
        }
        return new HashSet<>(found);
    }




}
