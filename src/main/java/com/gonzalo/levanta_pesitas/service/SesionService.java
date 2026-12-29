package com.gonzalo.levanta_pesitas.service;

import com.gonzalo.levanta_pesitas.model.Sesion;
import com.gonzalo.levanta_pesitas.repository.SesionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class SesionService {

    private final SesionRepository sesionRepository;

    public SesionService (SesionRepository sesionRepository){
        this.sesionRepository = sesionRepository;
    }

    public void guardar(int duracion){
        if (duracion <= 0){
            throw new IllegalArgumentException("Duracion no puede ser negativa");
        }
        Sesion sesion = new Sesion();
        sesion.setDuracionMinutos(duracion);
        sesion.setFecha(LocalDate.now());
        sesionRepository.save(sesion);
    }

    public List<Sesion> listar(){return sesionRepository.findAll();}
}
