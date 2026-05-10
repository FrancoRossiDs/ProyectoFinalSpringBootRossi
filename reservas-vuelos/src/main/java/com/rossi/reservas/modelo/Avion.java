package com.rossi.reservas.modelo;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Avion implements Especificacion, Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long avionId;

    @Column(nullable = false)
    private int numeroAvion;

    @OneToMany(mappedBy = "avion", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Asiento> asientos = new ArrayList<>();

    public Avion() {}
    public Avion(int numeroAvion) { this.numeroAvion = numeroAvion; }

    public Long getAvionId() { return avionId; }
    public int getNumeroAvion() { return numeroAvion; }
    public void setNumeroAvion(int numeroAvion) { this.numeroAvion = numeroAvion; }
    public List<Asiento> getAsientos() { return asientos; }

    public void addAsiento(Asiento a) {
        a.setAvion(this);
        asientos.add(a);
    }

    @Override
    public void tipoTurbina() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void tipoAvion() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}
