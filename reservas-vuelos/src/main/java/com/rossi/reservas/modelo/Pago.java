package com.rossi.reservas.modelo;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public class Pago implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long pagoId;

    protected int numeroPago;
    protected int cantidadPago;

    @Enumerated(EnumType.STRING)
    private Clase clase;

    private int total;

    @OneToOne(mappedBy = "pago")
    private Reserva reserva;

    public Pago() {}

    public Long getPagoId() { return pagoId; }
    public int getNumeroPago() { return numeroPago; }
    public void setNumeroPago(int numeroPago) { this.numeroPago = numeroPago; }
    public int getCantidadPago() { return cantidadPago; }
    public void setCantidadPago(int cantidadPago) { this.cantidadPago = cantidadPago; }
    public Clase getClase() { return clase; }
    public void setClase(Clase clase) { this.clase = clase; }
    public int getTotal() { return total; }
    public void setTotal(int total) { this.total = total; }
}
