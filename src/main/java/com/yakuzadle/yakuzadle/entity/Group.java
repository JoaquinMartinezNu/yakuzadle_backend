package com.yakuzadle.yakuzadle.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity 
@Table(name = "faction_groups")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Group {
    
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private Long id;
    @Column(unique=true, name="name_title")
    @NotBlank(message = "Name is mandatory")
    private String name;
    @Column(name="icon")
    private String icon;   
}
