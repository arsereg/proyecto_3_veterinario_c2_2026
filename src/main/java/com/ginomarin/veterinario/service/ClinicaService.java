package com.ginomarin.veterinario.service;

import com.ginomarin.veterinario.mappers.ClinicaMapper;
import com.ginomarin.veterinario.models.dtos.ClinicaDTO;
import com.ginomarin.veterinario.models.entities.Clinica;
import com.ginomarin.veterinario.models.entities.Veterinario;
import com.ginomarin.veterinario.repository.ClinicaRepository;
import com.ginomarin.veterinario.repository.VeterinarioRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ClinicaService {

    private final ClinicaRepository clinicaRepository;
    private final VeterinarioRepository veterinarioRepository;
    private final ClinicaMapper clinicaMapper;

    public ClinicaService(ClinicaRepository clinicaRepository, VeterinarioRepository veterinarioRepository, ClinicaMapper clinicaMapper) {
        this.clinicaRepository = clinicaRepository;
        this.veterinarioRepository = veterinarioRepository;
        this.clinicaMapper = clinicaMapper;
    }

    public Clinica crearClinica(Clinica unaClinica){
        return this.clinicaRepository.save(unaClinica);
    }


    public String asociarClinicaADoctor(Long idclinica, long idDoctor) {
        Optional<Veterinario> doctor = veterinarioRepository.findById(idDoctor);
        if(doctor.isEmpty()){
            return "Ese doctor no existe";
        }
        Optional<Clinica> unaClinica = clinicaRepository.findById(idclinica);
        if(unaClinica.isEmpty()){
            return "Esa clinica no existe";
        }

        unaClinica.get().setDoctor(doctor.get());
        clinicaRepository.save(unaClinica.get());
        return "Se asoció la clinica " + unaClinica.get().getNombre() + " al doctor " + doctor.get().getNombre();
    }

    public ResponseEntity<ClinicaDTO> buscarClinicaPorDoctor(String unVeterinario) {
        Optional<Clinica> unaClinica = clinicaRepository.findByDoctor_Email(unVeterinario);
        if(unaClinica.isEmpty()){
            return null;
        }
        return ResponseEntity.status(201).body(clinicaMapper.clinicaToDTo(unaClinica.get()));
    }
}
