package com.rossi.reservas.repositorio;

import com.rossi.reservas.modelo.Clase;
import com.rossi.reservas.modelo.Tarifa;
import com.rossi.reservas.modelo.Vuelo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface TarifaRepository extends JpaRepository<Tarifa, Long> {
    Optional<Tarifa> findByClaseTarifaAndVuelo(Clase clase, Vuelo vuelo);
}
