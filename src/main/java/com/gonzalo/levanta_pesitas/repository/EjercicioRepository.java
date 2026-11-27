package com.gonzalo.levanta_pesitas.repository;

import com.gonzalo.levanta_pesitas.model.Ejercicio;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EjercicioRepository extends JpaRepository<Ejercicio, Integer> {
}
