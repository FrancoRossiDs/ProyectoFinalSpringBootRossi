package com.rossi.reservas.modelo;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
public class Piloto extends Persona implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long pilotoId;

    @Column(nullable = false)
    private int numeroPiloto;

    public Piloto() { super(); }
    public Piloto(int numeroPiloto, int dniPersona, String nombrePersona, String apellidoPersona) {
        super(dniPersona, nombrePersona, apellidoPersona);
        this.numeroPiloto = numeroPiloto;
    }

    public Long getPilotoId() { return pilotoId; }
    public int getNumeroPiloto() { return numeroPiloto; }
    public void setNumeroPiloto(int numeroPiloto) { this.numeroPiloto = numeroPiloto; }
}
