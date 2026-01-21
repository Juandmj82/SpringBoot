package com.juandidev.jpa.service;

import com.juandidev.jpa.model.Persona;

import java.util.List;

public interface IpersonaService {
    //método para traer a todas las personas
    public List<Persona> getPersonas();

    //crear
    public void savePersona(Persona perso);

    //elimicar
    public void deletePersona(Long id);

    //encontrar una sola persona
    public Persona findPersona(Long id);

    //edición... dependiendo si hay modificación o no de ID se implementa de diferentes formas,
    //lo ideal es que el id no se modifique

    public void editPersona(Long idOriginal, Long idNuevo,
                            String nuevoNombre,
                            String nuevoApellido,
                            int nuevaEdad);


    void editPersona(Persona per);
}
