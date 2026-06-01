package com.ginomarin.veterinario.mappers;

import com.ginomarin.veterinario.models.dtos.ClinicaDTO;
import com.ginomarin.veterinario.models.entities.Clinica;
import com.ginomarin.veterinario.models.entities.Veterinario;
import com.ginomarin.veterinario.repository.VeterinarioRepository;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface ClinicaMapper {



    ClinicaMapper INSTANCE = Mappers.getMapper( ClinicaMapper.class );

    ClinicaDTO clinicaToDTo(Clinica clinica);

    Clinica clinicaDtoToClinica(ClinicaDTO clinica);

    default Long map(Veterinario value){
        return value.getId();
    }

}
