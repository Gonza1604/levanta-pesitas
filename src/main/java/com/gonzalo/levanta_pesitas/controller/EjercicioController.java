package com.gonzalo.levanta_pesitas.controller;

import com.gonzalo.levanta_pesitas.enums.TipoEjercicio;
import com.gonzalo.levanta_pesitas.model.Ejercicio;
import com.gonzalo.levanta_pesitas.service.EjercicioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/ejercicio")
public class EjercicioController {

    private final EjercicioService ejercicioService;


    public EjercicioController(EjercicioService ejercicioService) {
        this.ejercicioService = ejercicioService;

    }

    @GetMapping
    public String mostrarEjercicios(Model model){
        List<Ejercicio> ejercicios = ejercicioService.listar();
        model.addAttribute("ejercicios", ejercicios);
        return "ejercicio";
    }

    @GetMapping("/nuevo")
    public String mostrarFormulario() {
        return "nuevoEjercicio";
    }

    @PostMapping
    public String guardar(@RequestParam String nombre, @RequestParam TipoEjercicio tipo, @RequestParam String grupoMuscular) {
        ejercicioService.guardar(nombre, tipo, grupoMuscular);
        return "redirect:/ejercicio";
    }


}


