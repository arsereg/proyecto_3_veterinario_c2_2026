package com.ginomarin.veterinario.repository;

import com.ginomarin.veterinario.models.entities.Clinica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClinicaRepository extends JpaRepository<Clinica, Long> {

    Optional<Clinica> findByDoctor_Email(String doctorEmail);


}
