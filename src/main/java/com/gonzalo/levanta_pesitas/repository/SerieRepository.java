package com.gonzalo.levanta_pesitas.repository;

import com.gonzalo.levanta_pesitas.model.Serie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SerieRepository extends JpaRepository<Serie, Integer> {
}
