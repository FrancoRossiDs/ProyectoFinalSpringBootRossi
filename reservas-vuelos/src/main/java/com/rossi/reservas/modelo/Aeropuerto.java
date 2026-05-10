package com.rossi.reservas.modelo;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
public class Aeropuerto implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long aeropuertoId;

    @Column(nullable = false)
    private String nombreAeropuerto;

    @ManyToOne(optional = false)
    private Ciudad ciudad;

    public Aeropuerto() {}
    public Aeropuerto(String nombreAeropuerto, Ciudad ciudad) {
        this.nombreAeropuerto = nombreAeropuerto;
        this.ciudad = ciudad;
    }

    public Long getAeropuertoId() { return aeropuertoId; }
    public String getNombreAeropuerto() { return nombreAeropuerto; }
    public void setNombreAeropuerto(String nombreAeropuerto) { this.nombreAeropuerto = nombreAeropuerto; }
    public Ciudad getCiudad() { return ciudad; }
    public void setCiudad(Ciudad ciudad) { this.ciudad = ciudad; }
}
