package com.rossi.reservas.repositorio;

import com.rossi.reservas.modelo.Ciudad;
import com.rossi.reservas.modelo.Vuelo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface VueloRepository extends JpaRepository<Vuelo, Long> {
    // Busca vuelos cuyo aeropuerto de origen pertenece a una ciudad
    List<Vuelo> findByAeropuertoCiudad(Ciudad ciudad);
}
