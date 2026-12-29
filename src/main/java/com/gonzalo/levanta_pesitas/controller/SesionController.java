package com.gonzalo.levanta_pesitas.controller;


import com.gonzalo.levanta_pesitas.model.Sesion;
import com.gonzalo.levanta_pesitas.service.SesionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/sesion")
public class SesionController {

    private final SesionService sesionService;

    public SesionController(SesionService sesionService){
        this.sesionService = sesionService;
    }

    @GetMapping
    public String mostrarSesion(Model model){
        List<Sesion>sesions = sesionService.listar();
        model.addAttribute("sesions", sesions);
        return "sesion";
    }

    @GetMapping("/registrar")
    public String mostrarFormulario(){
        return "registrarSesion";
    }

    @PostMapping
    public String guardar(@RequestParam int duracion){
        sesionService.guardar(duracion);
        return "redirect:/sesion";
    }

}
