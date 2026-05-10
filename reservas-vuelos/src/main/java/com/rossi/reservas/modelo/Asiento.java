package com.rossi.reservas.modelo;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
public class Asiento implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long asientoId;

    private int filaAsiento;

    @ManyToOne(optional = false)
    private Avion avion;

    private char letraAsiento;

    @Enumerated(EnumType.STRING)
    private Clase claseAsiento;

    private boolean reservado = false;

    public Asiento() {}
    public Asiento(int fila, char letra, Clase clase) {
        this.filaAsiento = fila;
        this.letraAsiento = letra;
        this.claseAsiento = clase;
    }

    public Long getAsientoId() { return asientoId; }
    public int getFilaAsiento() { return filaAsiento; }
    public void setFilaAsiento(int filaAsiento) { this.filaAsiento = filaAsiento; }
    public Avion getAvion() { return avion; }
    public void setAvion(Avion avion) { this.avion = avion; }
    public char getLetraAsiento() { return letraAsiento; }
    public void setLetraAsiento(char letraAsiento) { this.letraAsiento = letraAsiento; }
    public Clase getClaseAsiento() { return claseAsiento; }
    public void setClaseAsiento(Clase claseAsiento) { this.claseAsiento = claseAsiento; }
    public boolean isReservado() { return reservado; }
    public void setReservado(boolean reservado) { this.reservado = reservado; }
}
