package com.gonzalo.levanta_pesitas.controller;

import com.gonzalo.levanta_pesitas.service.EjercicioService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller

public class EjercicioController {

    private final EjercicioService ejercicioService;

    public EjercicioController(EjercicioService ejercicioService){
        this.ejercicioService = ejercicioService;
    }

    @GetMapping("/ejercicio")
    public String mostrarEjercicio(){
        return "ejercicio";
    }


    @GetMapping("/nuevoEjercicio")
    public String mostrarFormulario(){
        return "nuevoEjercicio";
    }

    @PostMapping("/ejercicio")
    public String guardar(@RequestParam String nombre){
        ejercicioService.guardar(nombre);
        return "redirect:/ejercicio";
    }
}
