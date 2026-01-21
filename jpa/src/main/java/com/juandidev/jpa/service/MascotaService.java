package com.juandidev.jpa.service;

import com.juandidev.jpa.dto.CertificadoMascotaDTO;
import com.juandidev.jpa.model.Mascota;
import com.juandidev.jpa.repository.IMascotaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MascotaService implements IMascotaService {

    private final IMascotaRepository mascotaRepo;

    @Override
    public List<Mascota> getMascotas() {
        List<Mascota> listaMascotas = mascotaRepo.findAll();
        return listaMascotas;
    }

    @Override
    public void saveMascota(Mascota mascota) {
        mascotaRepo.save(mascota);
    }

    @Override
    public void deleteMascota(Long idMascota) {
        mascotaRepo.deleteById(idMascota);

    }

    @Override
    public Mascota findMascota(Long idMascota) {
        Mascota masco = mascotaRepo.findById(idMascota).orElse(null);
        return masco;
    }

    @Override
    public void editMascota(Long idOriginal, Long idNuevo, String nuevoNombre, String nuevaEspecie, String nuevaRaza, String nuevoColor) {
        Mascota masco = this.findMascota(idOriginal);

        masco.setIdMascota(idNuevo);
        masco.setNombre(nuevoNombre);
        masco.setEspecie(nuevaEspecie);
        masco.setRaza(nuevaRaza);
        masco.setColor(nuevoColor);

        this.saveMascota(masco);

    }

    @Override
    public CertificadoMascotaDTO obtenerCertificado(Long idMascota) {
        //buscamos la mascota
        Mascota masco = this.findMascota(idMascota);

        //
        return new CertificadoMascotaDTO(
                masco.getNombre(),
                masco.getEspecie(),
                masco.getPropietario().getNombre(),
                masco.getPropietario().getApellido()
        );
    }
}
