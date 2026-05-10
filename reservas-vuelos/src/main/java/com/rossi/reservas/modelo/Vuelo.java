package com.rossi.reservas.modelo;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Vuelo implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long vueloId;

    @Column(nullable = false)
    private int numeroVuelo;

    @ManyToOne(optional = false)
    private Avion avion;

    @ManyToOne(optional = false)
    private Aeropuerto aeropuerto; // aeropuerto de origen

    @ManyToOne(optional = false)
    private Aerolinea aerolinea;

    @ManyToOne(optional = false)
    private Piloto piloto;

    private LocalDate fecha;

    @ManyToOne(optional = false)
    private Ciudad destino;

    @OneToMany(mappedBy = "vuelo", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Tarifa> tarifas = new ArrayList<>();

    public Vuelo() {}

    public Vuelo(int numeroVuelo, Avion avion, Aeropuerto aeropuerto,
                 Aerolinea aerolinea, Piloto piloto, LocalDate fecha, Ciudad destino) {
        this.numeroVuelo = numeroVuelo;
        this.avion = avion;
        this.aeropuerto = aeropuerto;
        this.aerolinea = aerolinea;
        this.piloto = piloto;
        this.fecha = fecha;
        this.destino = destino;
    }

    public Long getVueloId() { return vueloId; }
    public int getNumeroVuelo() { return numeroVuelo; }
    public void setNumeroVuelo(int numeroVuelo) { this.numeroVuelo = numeroVuelo; }
    public Avion getAvion() { return avion; }
    public void setAvion(Avion avion) { this.avion = avion; }
    public Aeropuerto getAeropuerto() { return aeropuerto; }
    public void setAeropuerto(Aeropuerto aeropuerto) { this.aeropuerto = aeropuerto; }
    public Aerolinea getAerolinea() { return aerolinea; }
    public void setAerolinea(Aerolinea aerolinea) { this.aerolinea = aerolinea; }
    public Piloto getPiloto() { return piloto; }
    public void setPiloto(Piloto piloto) { this.piloto = piloto; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public Ciudad getDestino() { return destino; }
    public void setDestino(Ciudad destino) { this.destino = destino; }
    public List<Tarifa> getTarifas() { return tarifas; }

    public void addTarifa(Tarifa t) {
        if (!tarifas.contains(t)) tarifas.add(t);
    }

    public List<Asiento> getAsientos() {
        return avion != null ? avion.getAsientos() : new ArrayList<>();
    }
}
