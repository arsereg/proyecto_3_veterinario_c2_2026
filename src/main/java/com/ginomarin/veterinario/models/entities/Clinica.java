package com.ginomarin.veterinario.models.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;



@Entity
@Getter
@Setter
public class Clinica {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(nullable = false)
    private Long id;


    @Column(name = "nombre")
    String nombre;
    @Column(name = "telefono")
    String telefono;

    @OneToOne
    @JoinColumn(referencedColumnName = "id")
    Veterinario doctor;




}
