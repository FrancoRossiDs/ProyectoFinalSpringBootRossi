package com.rossi.reservas.repositorio;
import com.rossi.reservas.modelo.Avion;
import org.springframework.data.jpa.repository.JpaRepository;
public interface AvionRepository extends JpaRepository<Avion, Long> {}
