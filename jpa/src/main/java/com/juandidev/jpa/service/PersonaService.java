package com.juandidev.jpa.service;

import com.juandidev.jpa.model.Persona;
import com.juandidev.jpa.repository.IpersonaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PersonaService implements IpersonaService {

    private final IpersonaRepository personaRepo;


    @Override
    public List<Persona> getPersonas() {
        List<Persona> listaPersonas = personaRepo.findAll();
        return listaPersonas;
    }

    @Override
    public void savePersona(Persona perso) {
        personaRepo.save(perso);

    }

    @Override
    public void deletePersona(Long id) {
        personaRepo.deleteById(id);

    }

    @Override
    public Persona findPersona(Long id) {
        Persona perso = personaRepo.findById(id).orElse(null); // si no lo encuentra devuelve null
        return perso;
    }

    @Override
    public void editPersona(Long idOriginal, Long idNuevo, String nuevoNombre, String nuevoApellido, int nuevaEdad) {
        //busco la persona o el objeto original
        Persona perso = this.findPersona(idOriginal);
        //modificación
        perso.setId(idNuevo);
        perso.setNombre(nuevoNombre);
        perso.setApellido(nuevoApellido);
        perso.setEdad(nuevaEdad);

        //guardar cambios
        this.savePersona(perso);

    }

    @Override
    public void editPersona(Persona per) {
        this.savePersona(per);
    }
}
