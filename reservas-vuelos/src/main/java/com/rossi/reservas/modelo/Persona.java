package com.rossi.reservas.modelo;

import jakarta.persistence.*;

@MappedSuperclass
public class Persona {

    @Column(nullable = false)
    protected int dniPersona;

    @Column(nullable = false)
    protected String nombrePersona;

    @Column(nullable = false)
    protected String apellidoPersona;

    public Persona() {}
    public Persona(int dniPersona, String nombrePersona, String apellidoPersona) {
        this.dniPersona = dniPersona;
        this.nombrePersona = nombrePersona;
        this.apellidoPersona = apellidoPersona;
    }

    public int getDniPersona() { return dniPersona; }
    public void setDniPersona(int dniPersona) { this.dniPersona = dniPersona; }
    public String getNombrePersona() { return nombrePersona; }
    public void setNombrePersona(String nombrePersona) { this.nombrePersona = nombrePersona; }
    public String getApellidoPersona() { return apellidoPersona; }
    public void setApellidoPersona(String apellidoPersona) { this.apellidoPersona = apellidoPersona; }
}
