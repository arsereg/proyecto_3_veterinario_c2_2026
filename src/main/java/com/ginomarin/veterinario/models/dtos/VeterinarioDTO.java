package com.ginomarin.veterinario.models.dtos;


import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VeterinarioDTO {
    private Long id;
    String nombre;
    String email;
    Long lugarDeTrabajo;
}
