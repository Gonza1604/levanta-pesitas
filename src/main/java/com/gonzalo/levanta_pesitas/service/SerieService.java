package com.gonzalo.levanta_pesitas.service;

import com.gonzalo.levanta_pesitas.repository.SerieRepository;
import org.springframework.stereotype.Service;

@Service
public class SerieService {

    private final SerieRepository serieRepository;

    public SerieService(SerieRepository serieRepository){
        this.serieRepository = serieRepository;
    }

}
