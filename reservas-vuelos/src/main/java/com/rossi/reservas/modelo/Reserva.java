package com.rossi.reservas.modelo;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;

@Entity
public class Reserva implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int numeroReserva;
    private char asiento;

    @Enumerated(EnumType.STRING)
    private Clase clase;

    private int precioFinal;
    private LocalDate fechaReserva;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "pago_id")
    private Pago pago;

    @OneToOne
    @JoinColumn(name = "usuario_id", unique = true)
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "vuelo_id")
    private Vuelo vuelo;

    public Reserva() {}

    public Long getId() { return id; }
    public int getNumeroReserva() { return numeroReserva; }
    public void setNumeroReserva(int numeroReserva) { this.numeroReserva = numeroReserva; }
    public char getAsiento() { return asiento; }
    public void setAsiento(char asiento) { this.asiento = asiento; }
    public Clase getClase() { return clase; }
    public void setClase(Clase clase) { this.clase = clase; }
    public int getPrecioFinal() { return precioFinal; }
    public void setPrecioFinal(int precioFinal) { this.precioFinal = precioFinal; }
    public LocalDate getFechaReserva() { return fechaReserva; }
    public void setFechaReserva(LocalDate fechaReserva) { this.fechaReserva = fechaReserva; }
    public Pago getPago() { return pago; }
    public void setPago(Pago pago) { this.pago = pago; }
    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }
    public Vuelo getVuelo() { return vuelo; }
    public void setVuelo(Vuelo vuelo) { this.vuelo = vuelo; }
}
