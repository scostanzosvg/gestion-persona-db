package com.its.gestionpersonadb.service.serviceImpl;

import com.its.gestionpersonadb.dto.PersonaCreateDTO;
import com.its.gestionpersonadb.dto.PersonaDTO;
import com.its.gestionpersonadb.entity.Persona;
import com.its.gestionpersonadb.repository.PersonaRepository;
import com.its.gestionpersonadb.service.GestionPersonaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class GestionPersonaServiceImpl implements GestionPersonaService {

    @Autowired
    private PersonaRepository personaRepository;

    @Override
    public PersonaDTO creaPersona(PersonaCreateDTO dto) {

        Persona persona = new Persona();
        persona.setNome(dto.getNome());
        persona.setCognome(dto.getCognome());
        persona.setEta(dto.getEta());
        persona.setEmail(dto.getEmail());
        persona.setIndirizzo(dto.getIndirizzo());


        Persona personaSalvata = personaRepository.save(persona);


        return convertiInDTO(personaSalvata);
    }

    @Override
    public List<PersonaDTO> ottieniTutte() {
        List<Persona> persone = personaRepository.findAll();
        List<PersonaDTO> dtos = new ArrayList<>();

        for (Persona p : persone) {
            dtos.add(convertiInDTO(p));
        }
        return dtos;
    }

    @Override
    public PersonaDTO ottieniPerId(Long id) {

        Persona persona = personaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Persona non trovata con id: " + id));
        return convertiInDTO(persona);
    }

    @Override
    public PersonaDTO aggiornaPersona(Long id, PersonaCreateDTO dto) {

        Persona personaEsistente = personaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Persona non trovata con id: " + id));


        personaEsistente.setNome(dto.getNome());
        personaEsistente.setCognome(dto.getCognome());
        personaEsistente.setEta(dto.getEta());
        personaEsistente.setEmail(dto.getEmail());
        personaEsistente.setIndirizzo(dto.getIndirizzo());


        Persona personaAggiornata = personaRepository.save(personaEsistente);

        return convertiInDTO(personaAggiornata);
    }

    @Override
    public void cancellaPersona(Long id) {
        if (!personaRepository.existsById(id)) {
            throw new RuntimeException("Persona non trovata con id: " + id);
        }
        personaRepository.deleteById(id);
    }


    private PersonaDTO convertiInDTO(Persona persona) {
        PersonaDTO dto = new PersonaDTO();
        dto.setId(persona.getId());
        dto.setNomeCompleto(persona.getNome() + " " + persona.getCognome());
        dto.setEmail(persona.getEmail());
        return dto;
    }
}
