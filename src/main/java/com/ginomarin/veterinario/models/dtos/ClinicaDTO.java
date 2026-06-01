package com.ginomarin.veterinario.models.dtos;

import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClinicaDTO {
    private Long id;
    String nombre;
    String telefono;
    Long doctor;
}
