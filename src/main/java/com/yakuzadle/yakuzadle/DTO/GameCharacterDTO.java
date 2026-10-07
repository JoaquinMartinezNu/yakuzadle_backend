package com.yakuzadle.yakuzadle.DTO;

import java.util.HashSet;
import java.util.Set;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter 
@Setter 
@NoArgsConstructor 
@AllArgsConstructor 
public class GameCharacterDTO {
    private Long id;
    private String name;
    @NotBlank
    @NotNull 
    private String sex;
    private Set<String> occupation;
    private Set<String> involvement;
    private boolean karaoke;
    private Set<String> colorHair;
    private Set<GroupDTO> groups = new HashSet<>();
    private Set<GameDTO> games = new HashSet<>();
    private String icon;
}
