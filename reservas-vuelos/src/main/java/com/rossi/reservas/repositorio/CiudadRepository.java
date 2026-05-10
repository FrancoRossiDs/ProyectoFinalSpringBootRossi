package com.rossi.reservas.repositorio;
import com.rossi.reservas.modelo.Ciudad;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CiudadRepository extends JpaRepository<Ciudad, Long> {}
