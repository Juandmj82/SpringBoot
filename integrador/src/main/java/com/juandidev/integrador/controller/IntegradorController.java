package com.juandidev.integrador.controller;

/*Un turista norteamericano decidió recorrer en auto diferentes países de América Latina. A la hora de cargar
combustible, para su sorpresa, se encontró con que en la mayor parte de los países no se utiliza la medida
“galones” sino que se utiliza “litros” a la hora de reabastecerse.
Para poder solicitar correctamente la cantidad de litros que necesita, requiere el desarrollo de una API que,
al enviarle la cantidad de galones otorgue como respuesta el equivalente en litros.
Para el desarrollo tener en cuenta que: 1 galón es equivalente a 3,78541 litros.*/

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class IntegradorController {

    @GetMapping("/convertir/{galones}")
    public String galonesALitros(@PathVariable double galones){
        //convertimo glones a litros
        double litros = galones * 3.78541;
        return "La cantidad de litros equivalente a: " + galones + " galones" + " es de: " + litros + " litros";
    }
}
