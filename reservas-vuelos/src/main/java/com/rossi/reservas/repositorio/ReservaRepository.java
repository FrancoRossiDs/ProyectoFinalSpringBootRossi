package com.rossi.reservas.repositorio;
import com.rossi.reservas.modelo.Reserva;
import com.rossi.reservas.modelo.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface ReservaRepository extends JpaRepository<Reserva, Long> {
    Optional<Reserva> findByUsuario(Usuario usuario);
}
