package com.gonzalo.levanta_pesitas.service;

import com.gonzalo.levanta_pesitas.model.Ejercicio;
import com.gonzalo.levanta_pesitas.repository.EjercicioRepository;
import org.springframework.stereotype.Service;

@Service
public class EjercicioService {

    private final EjercicioRepository ejercicioRepository;


    public EjercicioService(EjercicioRepository ejercicioRepository){
        this.ejercicioRepository = ejercicioRepository;
    }


    public void guardar(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        Ejercicio ejercicio = new Ejercicio();
        ejercicio.setNombre(nombre);
        ejercicioRepository.save(ejercicio);
    }
}
