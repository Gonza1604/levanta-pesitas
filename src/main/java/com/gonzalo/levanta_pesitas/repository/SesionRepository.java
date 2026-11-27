package com.gonzalo.levanta_pesitas.repository;

import com.gonzalo.levanta_pesitas.model.Sesion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SesionRepository extends JpaRepository<Sesion, Integer> {
}
