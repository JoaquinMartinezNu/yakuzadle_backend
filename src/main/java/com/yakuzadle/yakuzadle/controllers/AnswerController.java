package com.yakuzadle.yakuzadle.controllers;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.yakuzadle.yakuzadle.services.AnswerService;
import com.yakuzadle.yakuzadle.util.ResponseCharacter;

@CrossOrigin(origins = "*")
@RestController 
@RequestMapping ("/api/answer")
public class AnswerController {

    private final AnswerService service;

    public AnswerController(AnswerService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public ResponseCharacter getTodayAnswer(@PathVariable Long id){
        return service.getClue(id);
    }
    
    

}
