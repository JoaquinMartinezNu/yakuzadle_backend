package com.yakuzadle.yakuzadle.util;

import com.yakuzadle.yakuzadle.enums.Clue;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter 
@Setter 
@NoArgsConstructor 
@AllArgsConstructor 
public class ResponseCharacter {
    private boolean correct;
    private boolean name;
    private boolean sex;
    private Clue occupation;
    private Clue involvement;
    private boolean karaoke;
    private Clue colorHair;
    private Clue groups;
    private Clue firstAppereance;
    private Clue LastAppereance;
}
