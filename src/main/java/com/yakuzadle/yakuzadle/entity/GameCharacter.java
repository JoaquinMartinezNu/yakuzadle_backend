package com.yakuzadle.yakuzadle.entity;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "characters")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class GameCharacter {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
 
    @Column(nullable = false)
    @NotBlank(message = "Name is mandatory")
    private String name;
    
    @NotNull
    private String sex;

    @ElementCollection
    @CollectionTable(
        name = "character_occupation",
        joinColumns = @JoinColumn(name = "character_id"),
        uniqueConstraints = @UniqueConstraint(columnNames = {"character_id", "involvement"})
    )
    private Set<String> occupation= new HashSet<>();
 
    @ElementCollection
    @CollectionTable(
        name = "character_involvement",
        joinColumns = @JoinColumn(name = "character_id"),
        uniqueConstraints = @UniqueConstraint(columnNames = {"character_id", "involvement"})
    )
    @Column(name = "involvement", nullable = false)
    private Set<String> involvement = new HashSet<>();
    
    private boolean karaoke;
 
    @ElementCollection
    @CollectionTable(
        name = "character_hair",
        joinColumns = @JoinColumn(name = "character_id"),
        uniqueConstraints = @UniqueConstraint(columnNames = {"character_id", "color_hair"})
    )
    private Set<String> colorHair;


    @ManyToMany
    @JoinTable(
        name = "affiliations",
        joinColumns = @JoinColumn(name = "character_id"),
        inverseJoinColumns = @JoinColumn(name = "group_id")
    )
    private Set<Group> groups = new HashSet<>();

    @ManyToMany
    @JoinTable(
        name = "appearances",
        joinColumns = @JoinColumn(name = "character_id"),
        inverseJoinColumns = @JoinColumn(name = "game_id")
    )
    private Set<Game> games = new HashSet<>();

    private String icon;
}
