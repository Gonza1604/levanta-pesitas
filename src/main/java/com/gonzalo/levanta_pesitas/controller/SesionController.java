package com.gonzalo.levanta_pesitas.controller;

import com.gonzalo.levanta_pesitas.service.SesionService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/sesion")
public class SesionController {

    private final SesionService sesionService;

    public SesionController(SesionService sesionService){
        this.sesionService = sesionService;
    }

    @GetMapping
    public String mostrarSesion(){
        return "sesion";
    }

    @GetMapping("/registrar")
    public String mostrarFormulario(){
        return "registrarSesion";
    }


}
