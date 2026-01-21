package com.juandidev.jpa.controller;

import com.juandidev.jpa.dto.CertificadoMascotaDTO;
import com.juandidev.jpa.model.Mascota;
import com.juandidev.jpa.service.IMascotaService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class MascotaController {

    private final IMascotaService mascotaService;

    @GetMapping("/mascotas/traer")
    public List<Mascota> getMascotas(){
        return mascotaService.getMascotas();
    }

    @PostMapping("/mascotas/crear")
    public String saveMascota(@RequestBody Mascota masco){
        mascotaService.saveMascota(masco);
        return "La Mascota fue creada correctamente";
    }

    @DeleteMapping("mascotas/borrar/{id}")
    public String deleteMascota(@PathVariable Long id){
        mascotaService.deleteMascota(id);
        return "La mascota ha sido eliminada correctamente";
    }

    @PutMapping("/mascotas/editar/{idOriginal}")
    public Mascota editMascota(@PathVariable Long idOriginal,
                               //Para que no sean obligatorios todos los parametros, usamos required
                               @RequestParam(required = false, name = "id") Long nuevoId,
                               @RequestParam(required = false, name = "nombre") String  nuevoNombre,
                               @RequestParam(required = false, name = "especie") String nuevaEspecie,
                               @RequestParam(required = false, name = "raza") String nuevaRaza,
                               @RequestParam(required = false, name = "color")String nuevoColor)
    {
        mascotaService.editMascota(idOriginal, nuevoId, nuevoNombre, nuevaEspecie, nuevaRaza, nuevoColor);

        Mascota masco = mascotaService.findMascota(nuevoId);
        return masco;

    }

    @GetMapping("/mascotas/certificado/{id}")
    public CertificadoMascotaDTO getCertificado(@PathVariable Long id){
        return mascotaService.obtenerCertificado(id);
    }










}
