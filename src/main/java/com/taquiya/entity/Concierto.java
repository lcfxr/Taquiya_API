package com.taquiya.entity;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

// Entidad de la tabla concierto. Es hija de Lugar y a la vez madre de TipoEntrada.
@Entity
@Table(name = "concierto")
public class Concierto {

    // Clave primaria, une idConcierto (Java) con id_concierto (MySQL). El id lo pongo yo (C1, C2...)
    @Id
    @Column(name = "id_concierto", length = 9)
    private String idConcierto;

    // LocalDate es el tipo de Java para fechas (date en MySQL) y LocalTime para horas (time)
    private LocalDate fecha;
    private LocalTime hora;

    // Muchos conciertos son de un lugar (N:1). Aquí está la FK id_lugar, por eso lleva @JoinColumn.
    // @JsonBackReference: lado hijo, en el JSON no enseña su lugar para cortar el bucle infinito.
    @ManyToOne
    @JoinColumn(name = "id_lugar")
    @JsonBackReference("lugar-concierto")
    private Lugar lugar;

    // Un concierto tiene muchos tipos de entrada (1:N), la FK está en TipoEntrada.
    // @JsonManagedReference: aquí es el padre, en el JSON sí enseña sus tipos de entrada.
    // Sin cascade, así al borrar un concierto no se borran sus tipos de entrada.
    @OneToMany(mappedBy = "concierto")
    @JsonManagedReference("concierto-tipo")
    private List<TipoEntrada> tiposEntrada;


    public Concierto() {
    }


    public String getIdConcierto() {
        return idConcierto;
    }

    public void setIdConcierto(String idConcierto) {
        this.idConcierto = idConcierto;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public LocalTime getHora() {
        return hora;
    }

    public void setHora(LocalTime hora) {
        this.hora = hora;
    }

    public Lugar getLugar() {
        return lugar;
    }

    public void setLugar(Lugar lugar) {
        this.lugar = lugar;
    }

    public List<TipoEntrada> getTiposEntrada() {
        return tiposEntrada;
    }

    public void setTiposEntrada(List<TipoEntrada> tiposEntrada) {
        this.tiposEntrada = tiposEntrada;
    }
}