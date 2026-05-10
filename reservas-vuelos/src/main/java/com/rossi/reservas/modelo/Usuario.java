package com.rossi.reservas.modelo;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
public class Usuario extends Persona implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long usuarioId;

    @Column(nullable = false)
    private String contraseniaUsuario;

    @Column(nullable = false, unique = true)
    private String correoElectronicoUsuario;

    @OneToOne(mappedBy = "usuario")
    private Reserva reserva;

    public Usuario() { super(); }

    public Long getUsuarioId() { return usuarioId; }
    public String getContraseniaUsuario() { return contraseniaUsuario; }
    public void setContraseniaUsuario(String contraseniaUsuario) { this.contraseniaUsuario = contraseniaUsuario; }
    public String getCorreoElectronicoUsuario() { return correoElectronicoUsuario; }
    public void setCorreoElectronicoUsuario(String correoElectronicoUsuario) { this.correoElectronicoUsuario = correoElectronicoUsuario; }
    public Reserva getReserva() { return reserva; }
    public void setReserva(Reserva reserva) { this.reserva = reserva; }
}
