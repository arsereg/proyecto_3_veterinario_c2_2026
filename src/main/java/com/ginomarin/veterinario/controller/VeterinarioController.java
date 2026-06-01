package com.ginomarin.veterinario.controller;

import com.ginomarin.veterinario.models.entities.Veterinario;
import com.ginomarin.veterinario.service.VeterinarioService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/veterinario")
public class VeterinarioController {

    private final VeterinarioService veterinarioService;

    public VeterinarioController(VeterinarioService veterinarioService) {
        this.veterinarioService = veterinarioService;
    }

    @PostMapping("/")
    public Veterinario crearVeterinario(@RequestBody Veterinario unVeterinario){
        return veterinarioService.saveVeterinario(unVeterinario);
    }


    @GetMapping("/")
    public Veterinario buscarVeterinarioByEmail(@RequestParam String email){
        return veterinarioService.searchByEmail(email);
    }


}
