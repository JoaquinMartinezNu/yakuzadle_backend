package com.yakuzadle.yakuzadle.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
 
@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
public class AppUser {
 
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
 
    @Column(nullable = false, unique = true, length = 50)
    private String username;
 
    // Acá se guarda el HASH (BCrypt), nunca la contraseña en texto plano
    @Column(nullable = false, length = 100)
    private String password;
 
    // "USER" o "ADMIN" (sin el prefijo ROLE_, Spring lo agrega solo)
    @Column(nullable = false, length = 20)
    private String role = "USER";
}
 

