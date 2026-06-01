package com.ginomarin.veterinario.controller;


import com.ginomarin.veterinario.models.dtos.ClinicaDTO;
import com.ginomarin.veterinario.models.entities.Clinica;
import com.ginomarin.veterinario.service.ClinicaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/clinica")
public class ClinicaController {

    private final ClinicaService clinicaService;

    public ClinicaController(ClinicaService clinicaService) {
        this.clinicaService = clinicaService;
    }

    @PostMapping("/")
    public Clinica crearClinica(@RequestBody Clinica unaClinica){
        return clinicaService.crearClinica(unaClinica);
    }

    @PatchMapping("/")
    public String asociarVeterinarioAClinica(@RequestParam Long idclinica, @RequestParam Long idDoctor){
        return clinicaService.asociarClinicaADoctor(idclinica, idDoctor);
    }

    @GetMapping("/")
    public ResponseEntity<ClinicaDTO> buscarClinicaPorDoctorEmail(@RequestParam String emailVeterinario){
        return clinicaService.buscarClinicaPorDoctor(emailVeterinario);
    }


}
