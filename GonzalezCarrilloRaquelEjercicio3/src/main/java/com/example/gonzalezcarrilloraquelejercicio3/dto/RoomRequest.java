package com.example.gonzalezcarrilloraquelejercicio3.dto;

import jakarta.validation.constraints.*;

public record RoomRequest (
        @NotBlank(message = "El nombre de la sala es obligatoria")
        @Size(min = 2, max = 50, message = "El nombre debe contar con una longitud entre 2 y 50 caracteres ")
        String name,
        @NotNull(message = "El número de capacidad es obligatorio")
        @Min(value = 1 ,message = "La capacidad debe ser de al menos de 1")
        @Max(value = 100, message = "La capacidad máxima es 100")
        Integer capacity,
        @NotNull(message = "Es obligatorio indicar si tiene projector o no (true o false)")
        Boolean projector
){}