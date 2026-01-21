package com.juandidev.jpa.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Persona {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;
    private String nombre;
    private String apellido;
    private int edad;

    //creamos el objeto de ralación, Relación uno a uno con mascota.
    @OneToOne
    @JoinColumn(name ="una_mascota_id_mascota", referencedColumnName = "idMascota")
    private Mascota unaMascota;
}
