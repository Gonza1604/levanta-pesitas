package com.gonzalo.levanta_pesitas.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table ( name = "sesion")
public class Sesion {

    @Id
    @GeneratedValue ( strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column( name = "fecha", nullable = false)
    private LocalDate fecha;

    @Column ( name = "duracion_minutos", nullable = false)
    private Integer duracionMinutos;

    public Sesion() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public Integer getDuracionMinutos() {
        return duracionMinutos;
    }

    public void setDuracionMinutos(Integer duracionMinutos) {
        this.duracionMinutos = duracionMinutos;
    }
}
