package com.yakuzadle.yakuzadle.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;

import com.yakuzadle.yakuzadle.DTO.GameDTO;
import com.yakuzadle.yakuzadle.services.GameService;

import jakarta.validation.Valid;

public class GameController {
    
    private final GameService service;

    public GameController(GameService service) {
        this.service = service;
    }

    @GetMapping 
    public List<GameDTO> getAll(){
        return service.findAll();
    }

    @GetMapping("/{id}")
    public GameDTO getById(@PathVariable Long id) {
        return service.findById(id);
    }
    
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public GameDTO create(@Valid @RequestBody GameDTO game) {
        return service.create(game);
    }

    @PutMapping("/{id}")
    public GameDTO update(@PathVariable Long id, @Valid @RequestBody GameDTO game) {
        return service.update(id,game);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

}
