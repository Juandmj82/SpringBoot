package com.juandidev.jpa.service;

import com.juandidev.jpa.dto.CertificadoMascotaDTO;
import com.juandidev.jpa.model.Mascota;

import java.util.List;

public interface IMascotaService {

    public List<Mascota> getMascotas();

    public void saveMascota (Mascota mascota);

    public void deleteMascota(Long idMascota);

    public Mascota findMascota(Long idMascota);

    public void editMascota(Long idOriginal, Long idNuevo,
                            String nuevoNombre,
                            String nuevaEspecie,
                            String nuevaRaza,
                            String nuevoColor);

    public CertificadoMascotaDTO obtenerCertificado(Long idMascota);
}


