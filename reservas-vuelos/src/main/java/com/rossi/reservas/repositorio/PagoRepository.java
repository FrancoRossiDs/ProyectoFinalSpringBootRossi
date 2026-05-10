package com.rossi.reservas.repositorio;
import com.rossi.reservas.modelo.Pago;
import org.springframework.data.jpa.repository.JpaRepository;
public interface PagoRepository extends JpaRepository<Pago, Long> {}
