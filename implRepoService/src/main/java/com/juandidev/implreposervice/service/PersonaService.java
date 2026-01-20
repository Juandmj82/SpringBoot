package com.juandidev.implreposervice.service;

import com.juandidev.implreposervice.model.Persona;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonaService implements IPersonaService{
    @Override
    public void crearPersona(Persona per) {
        System.out.println("Persona creada");
    }

    @Override
    public List<Persona> traerPersonas() {
        //se debe crear la logica para devolver la lista de personas
        return List.of();
    }
}
