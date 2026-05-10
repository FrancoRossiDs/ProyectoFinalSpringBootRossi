package com.rossi.reservas.modelo;

import jakarta.persistence.*;

@Entity
public class Tarjeta extends Pago {

    private int numeroTarjeta;

    @Enumerated(EnumType.STRING)
    private TipoTarjeta tipoTarjeta;

    public Tarjeta() { super(); }

    public int getNumeroTarjeta() { return numeroTarjeta; }
    public void setNumeroTarjeta(int numeroTarjeta) { this.numeroTarjeta = numeroTarjeta; }
    public TipoTarjeta getTipoTarjeta() { return tipoTarjeta; }
    public void setTipoTarjeta(TipoTarjeta tipoTarjeta) { this.tipoTarjeta = tipoTarjeta; }
}
