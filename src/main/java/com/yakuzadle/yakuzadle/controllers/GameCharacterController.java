package com.yakuzadle.yakuzadle.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.yakuzadle.yakuzadle.DTO.GameCharacterDTO;
import com.yakuzadle.yakuzadle.services.GameCharacterService;

import jakarta.validation.Valid;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("api/characters")
public class GameCharacterController {

     private final GameCharacterService service;

    public GameCharacterController(GameCharacterService service) {
        this.service = service;
    }

    @GetMapping
    public List<GameCharacterDTO> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public GameCharacterDTO getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public GameCharacterDTO create(@Valid @RequestBody GameCharacterDTO character) {
        return service.create(character);
    }

    @PutMapping("/{id}")
    public GameCharacterDTO update(@PathVariable Long id, @Valid @RequestBody GameCharacterDTO character) {
        return service.update(id, character);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
    
}
