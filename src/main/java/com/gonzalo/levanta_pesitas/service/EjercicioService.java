package com.gonzalo.levanta_pesitas.service;

import com.gonzalo.levanta_pesitas.enums.TipoEjercicio;
import com.gonzalo.levanta_pesitas.model.Ejercicio;
import com.gonzalo.levanta_pesitas.repository.EjercicioRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EjercicioService {

    private final EjercicioRepository ejercicioRepository;


    public EjercicioService(EjercicioRepository ejercicioRepository){
        this.ejercicioRepository = ejercicioRepository;
    }


    public void guardar(String nombre, TipoEjercicio tipo, String grupoMuscular) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        if (tipo == null){
            throw new IllegalArgumentException("El tipo de ejercicio no puede estar vacio");
        }
        if (grupoMuscular == null || grupoMuscular.isBlank()){
            throw new IllegalArgumentException("El grupo muscular no puede estar vacio");
        }
        Ejercicio ejercicio = new Ejercicio();
        ejercicio.setNombre(nombre);
        ejercicio.setTipo(tipo);
        ejercicio.setGrupoMuscular(grupoMuscular);
        ejercicioRepository.save(ejercicio);
    }

    public List<Ejercicio> listar(){
        return ejercicioRepository.findAll();
    }
}
