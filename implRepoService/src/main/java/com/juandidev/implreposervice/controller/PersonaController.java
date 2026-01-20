package com.juandidev.implreposervice.controller;

import com.juandidev.implreposervice.service.IPersonaService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor // crea el constructor sin necesidad de hacerlo manualmente
@RequestMapping("/personas")
public class PersonaController {

    private final IPersonaService personaServ; //inyección por constructor


}
