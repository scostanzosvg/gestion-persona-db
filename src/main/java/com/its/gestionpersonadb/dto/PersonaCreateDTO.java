package com.its.gestionpersonadb.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PersonaCreateDTO {

    private String nome;
    private String cognome;
    private Integer eta;
    private String email;
    private String indirizzo;
}
