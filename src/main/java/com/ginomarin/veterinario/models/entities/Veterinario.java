package com.ginomarin.veterinario.models.entities;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table( indexes = {
        @Index(name = "email_id", columnList = "email, id", unique = true)
})
public class Veterinario {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(nullable = false)
    private Long id;

    @Column(name = "nombre", nullable = false)
    String nombre;

    @Column(name = "email", nullable = false)
    String email;

    @OneToOne(mappedBy = "doctor")
    Clinica lugarDeTrabajo;


}
