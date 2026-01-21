package com.juandidev.jpa.controller;

import com.juandidev.jpa.model.Persona;
import com.juandidev.jpa.service.IpersonaService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class PersonaController {

    //inyección
    private final IpersonaService persoService;

    @GetMapping("/personas/traer")
    public List<Persona> getPersonas(){
        return persoService.getPersonas();
    }

    @PostMapping("/personas/crear")
    public String savePersona(@RequestBody Persona perso){
        persoService.savePersona(perso);
        return "La persona fue creada correctamente";
    }

    @DeleteMapping("personas/borrar/{id}")
    public String deletePersona(@PathVariable Long id){
        persoService.deletePersona(id);
        return "Persona eliminada correctamente";// respuesta para probar
    }

    @PutMapping("/personas/editar/{idOriginal}")
    public Persona editPersona(@PathVariable Long idOriginal,
                               //Para que no sean obligatorios todos los parametros, usamos required
                               @RequestParam(required = false, name = "id") Long nuevoId,
                               @RequestParam(required = false, name = "nombre") String  nuevoNombre,
                               @RequestParam(required = false, name = "apellido") String nuevoApellido,
                               @RequestParam(required = false, name = "edad") int nuevaEdad)
    {
        persoService.editPersona(idOriginal, nuevoId, nuevoNombre, nuevoApellido, nuevaEdad);

        Persona perso = persoService.findPersona(nuevoId);
        return perso;

    }

    //sin modificar ID
    @PutMapping("/personas/editar")
    public Persona editPersona(@RequestBody Persona per){
        persoService.editPersona(per);
        return persoService.findPersona(per.getId());

    }

}
