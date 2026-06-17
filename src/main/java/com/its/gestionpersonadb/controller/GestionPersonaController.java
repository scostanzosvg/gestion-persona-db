package com.its.gestionpersonadb.controller;

import com.its.gestionpersonadb.dto.PersonaCreateDTO;
import com.its.gestionpersonadb.dto.PersonaDTO;
import com.its.gestionpersonadb.service.GestionPersonaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/persone")
public class GestionPersonaController {

    @Autowired
    private GestionPersonaService gestionPersonaService;

    @GetMapping("/get-all")
    public List<PersonaDTO> getAll() {
        return gestionPersonaService.ottieniTutte();
    }

    @GetMapping("/cerca/{id}")
    public PersonaDTO getById(@PathVariable Long id) {
        return gestionPersonaService.ottieniPerId(id);
    }

    @PostMapping("/inserisci")
    public PersonaDTO create(@RequestBody PersonaCreateDTO dto) {
        return gestionPersonaService.creaPersona(dto);
    }

    @PutMapping("/modifica/{id}")
    public PersonaDTO update(@PathVariable Long id, @RequestBody PersonaCreateDTO dto) {
        return gestionPersonaService.aggiornaPersona(id, dto);
    }

    @DeleteMapping("/elimina/{id}")
    public void delete(@PathVariable Long id) {
        gestionPersonaService.cancellaPersona(id);
    }
}