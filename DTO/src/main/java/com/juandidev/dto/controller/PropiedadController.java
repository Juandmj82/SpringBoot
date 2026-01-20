package com.juandidev.dto.controller;

import com.juandidev.dto.dto.PropiedadDTO;
import com.juandidev.dto.model.Inquilino;
import com.juandidev.dto.model.Propiedad;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PropiedadController {

    @GetMapping ("/api/propiedad/{id}")
    public PropiedadDTO devolverPropiedad(@PathVariable Long id){
        //a través del id buscamos la propiedad y el inquilino asociado

        Propiedad prop = new Propiedad(12345L, "Casa", "huertas club", 200.0, 2300.000 );
        Inquilino inqui = new Inquilino(1L, "1234", "Diego", "Merchán", "Músico");

        PropiedadDTO propiDTO = new PropiedadDTO(
                prop.getIdPropiedad(),
                prop.getTipoPropiedad(),
                prop.getDireccion(),
                prop.getValorAlquiler(),
                inqui.getNombre(),
                inqui.getApellido()
        );

        return propiDTO;
    }

}
