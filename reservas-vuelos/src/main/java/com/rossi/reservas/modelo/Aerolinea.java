package com.rossi.reservas.modelo;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
public class Aerolinea implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long aerolineaId;

    private String nombreAerolinea;

    public Aerolinea() {}
    public Aerolinea(String nombreAerolinea) { this.nombreAerolinea = nombreAerolinea; }

    public Long getAerolineaId() { return aerolineaId; }
    public String getNombreAerolinea() { return nombreAerolinea; }
    public void setNombreAerolinea(String nombreAerolinea) { this.nombreAerolinea = nombreAerolinea; }
}
