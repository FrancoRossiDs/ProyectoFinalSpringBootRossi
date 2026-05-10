package com.rossi.reservas.modelo;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
public class Ciudad implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ciudadId;

    @Column(nullable = false)
    private String nombreCiudad;

    public Ciudad() {}
    public Ciudad(String nombreCiudad) { this.nombreCiudad = nombreCiudad; }

    public Long getCiudadId() { return ciudadId; }
    public String getNombreCiudad() { return nombreCiudad; }
    public void setNombreCiudad(String nombreCiudad) { this.nombreCiudad = nombreCiudad; }
}
