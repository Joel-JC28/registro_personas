package com.registro.personal.service;

import com.registro.personal.model.Persona;
import org.springframework.stereotype.Service;

@Service
public class PersonaService {

    public void guardarPersona(Persona persona){

        System.out.println("Registro almacenado correctamente");

    }
}