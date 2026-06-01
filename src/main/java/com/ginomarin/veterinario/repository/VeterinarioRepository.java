package com.ginomarin.veterinario.repository;

import com.ginomarin.veterinario.models.entities.Veterinario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VeterinarioRepository extends JpaRepository<Veterinario, Long> {

    Veterinario findByEmail(String email);


}
