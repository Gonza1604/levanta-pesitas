package com.gonzalo.levanta_pesitas.controller;

import com.gonzalo.levanta_pesitas.model.Serie;
import com.gonzalo.levanta_pesitas.service.SerieService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/serie")
public class SerieController {

    private final SerieService serieService;

    public SerieController(SerieService serieService){
        this.serieService = serieService;
    }

    @GetMapping
    public String mostrarSerie(){
        return "serie";
    }

    @GetMapping("/registrar")
    public String registrarSerie(){
        return "registrarSerie";
    }
}
