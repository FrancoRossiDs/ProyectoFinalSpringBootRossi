package com.rossi.reservas.modelo;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
public class Tarifa implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long tarifaId;

    private int numeroTarifa;
    private int impuestoTarifa;
    private int precioTarifa;

    @Enumerated(EnumType.STRING)
    private Clase claseTarifa;

    @ManyToOne(optional = false)
    @JoinColumn(name = "vuelo_id")
    private Vuelo vuelo;

    public Tarifa() {}

    public Tarifa(int numeroTarifa, int impuestoTarifa, int precioTarifa, Clase claseTarifa, Vuelo vuelo) {
        this.numeroTarifa = numeroTarifa;
        this.impuestoTarifa = impuestoTarifa;
        this.precioTarifa = precioTarifa;
        this.claseTarifa = claseTarifa;
        this.vuelo = vuelo;
    }

    public Long getTarifaId() { return tarifaId; }
    public int getNumeroTarifa() { return numeroTarifa; }
    public void setNumeroTarifa(int numeroTarifa) { this.numeroTarifa = numeroTarifa; }
    public int getImpuestoTarifa() { return impuestoTarifa; }
    public void setImpuestoTarifa(int impuestoTarifa) { this.impuestoTarifa = impuestoTarifa; }
    public int getPrecioTarifa() { return precioTarifa; }
    public void setPrecioTarifa(int precioTarifa) { this.precioTarifa = precioTarifa; }
    public Clase getClaseTarifa() { return claseTarifa; }
    public void setClaseTarifa(Clase claseTarifa) { this.claseTarifa = claseTarifa; }
    public Vuelo getVuelo() { return vuelo; }
    public void setVuelo(Vuelo vuelo) { this.vuelo = vuelo; }
}
