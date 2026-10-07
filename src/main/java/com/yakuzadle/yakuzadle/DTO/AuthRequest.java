package com.yakuzadle.yakuzadle.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
 
public record AuthRequest(
        @NotBlank(message = "El usuario es obligatorio")
        @Size(max = 50)
        String username,
 
        @NotBlank(message = "La contraseña es obligatoria")
        @Size(min = 6, max = 72, message = "La contraseña debe tener entre 6 y 72 caracteres")
        String password
) {}
 
