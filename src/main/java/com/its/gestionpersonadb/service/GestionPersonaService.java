package com.its.gestionpersonadb.service;

import com.its.gestionpersonadb.dto.PersonaCreateDTO;
import com.its.gestionpersonadb.dto.PersonaDTO;
import java.util.List;

public interface GestionPersonaService {


    PersonaDTO creaPersona(PersonaCreateDTO dto);

    List<PersonaDTO> ottieniTutte();


    PersonaDTO ottieniPerId(Long id);


    PersonaDTO aggiornaPersona(Long id, PersonaCreateDTO dto);

    void cancellaPersona(Long id);
}
