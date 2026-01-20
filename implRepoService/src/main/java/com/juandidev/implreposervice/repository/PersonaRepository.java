package com.juandidev.implreposervice.repository;


import com.juandidev.implreposervice.model.Persona;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonaRepository extends JpaRepository<Persona, Long> {
}
