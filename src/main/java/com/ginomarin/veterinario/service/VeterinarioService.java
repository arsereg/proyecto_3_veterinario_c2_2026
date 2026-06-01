package com.ginomarin.veterinario.service;

import com.ginomarin.veterinario.models.entities.Veterinario;
import com.ginomarin.veterinario.repository.VeterinarioRepository;
import org.springframework.stereotype.Service;

@Service
public class VeterinarioService {

    private final VeterinarioRepository veterinarioRepository;

    public VeterinarioService(VeterinarioRepository veterinarioRepository) {
        this.veterinarioRepository = veterinarioRepository;
    }


    public Veterinario saveVeterinario(Veterinario unVeterinario){
        return veterinarioRepository.save(unVeterinario);
    }

    public Veterinario searchByEmail(String email) {
        return veterinarioRepository.findByEmail(email);
    }
}
