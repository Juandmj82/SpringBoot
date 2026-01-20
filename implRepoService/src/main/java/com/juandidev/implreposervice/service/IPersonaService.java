package com.juandidev.implreposervice.service;

import com.juandidev.implreposervice.model.Persona;

import java.util.List;

public interface IPersonaService {
    public void crearPersona(Persona per);
    public List<Persona> traerPersonas();


}
