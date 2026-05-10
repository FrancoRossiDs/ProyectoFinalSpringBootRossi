package com.rossi.reservas.modelo;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
public class Consulta implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long consultaId;

    private int numeroConsulta;

    public Consulta() {}

    public Long getConsultaId() { return consultaId; }
    public void setConsultaId(Long consultaId) { this.consultaId = consultaId; }
    public int getNumeroConsulta() { return numeroConsulta; }
    public void setNumeroConsulta(int numeroConsulta) { this.numeroConsulta = numeroConsulta; }
}
