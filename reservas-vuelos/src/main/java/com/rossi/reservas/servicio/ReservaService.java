package com.rossi.reservas.servicio;

import com.rossi.reservas.modelo.*;
import com.rossi.reservas.repositorio.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ReservaService {

    @Autowired private CiudadRepository ciudadRepo;
    @Autowired private VueloRepository vueloRepo;
    @Autowired private UsuarioRepository usuarioRepo;
    @Autowired private TarifaRepository tarifaRepo;
    @Autowired private ReservaRepository reservaRepo;
    @Autowired private PagoRepository pagoRepo;
    @Autowired private AsientoRepository asientoRepo;

    public List<Ciudad> obtenerCiudades() {
        return ciudadRepo.findAll();
    }

    public Optional<Ciudad> buscarCiudadPorId(Long id) {
        return ciudadRepo.findById(id);
    }


    public List<Vuelo> obtenerVuelosPorCiudad(Ciudad ciudad) {
        return vueloRepo.findByAeropuertoCiudad(ciudad);
    }

    public Optional<Vuelo> buscarVuelo(Long id) {
        return vueloRepo.findById(id);
    }

    public Tarifa obtenerOCrearTarifa(Clase clase, Vuelo vuelo) {
        return tarifaRepo.findByClaseTarifaAndVuelo(clase, vuelo)
                .orElseGet(() -> {
                    Tarifa t = new Tarifa();
                    t.setClaseTarifa(clase);
                    t.setVuelo(vuelo);
                    t.setPrecioTarifa(1000); // precio base por defecto
                    return tarifaRepo.save(t);
                });
    }

    public void guardarUsuario(Usuario u) {
        usuarioRepo.save(u);
    }

    public Optional<Usuario> buscarUsuarioPorMail(String mail) {
        return usuarioRepo.findByCorreoElectronicoUsuario(mail);
    }

    public Optional<Usuario> buscarUsuarioPorId(Long id) {
        return usuarioRepo.findById(id);
    }

    public Optional<Usuario> loginUsuario(String mail, String contrasenia) {
        return usuarioRepo.findByCorreoElectronicoUsuario(mail)
                .filter(u -> u.getContraseniaUsuario().equals(contrasenia));
    }

    public Reserva crearReserva(Usuario usuario, Vuelo vuelo, char asiento, Clase clase, int precioBase) {

        // Verificar si el usuario ya tiene una reserva
        if (reservaRepo.findByUsuario(usuario).isPresent()) {
            throw new IllegalStateException("El usuario ya tiene una reserva activa.");
        }

        // Calcular recargo según clase
        double recargoFactor = switch (clase) {
            case BUSINESS -> 1.30;
            case ECONOMY  -> 1.15;
            case TURISTA  -> 1.05;
        };
        int precioFinal = (int) Math.round(precioBase * recargoFactor);

        // Crear el pago
        Pago pago = new Pago();
        pago.setClase(clase);
        pago.setTotal(precioFinal);
        pagoRepo.save(pago);

        // Crear la reserva
        Reserva reserva = new Reserva();
        reserva.setNumeroReserva((int)(System.currentTimeMillis() % 1_000_000));
        reserva.setUsuario(usuario);
        reserva.setVuelo(vuelo);
        reserva.setAsiento(asiento);
        reserva.setClase(clase);
        reserva.setPrecioFinal(precioFinal);
        reserva.setFechaReserva(LocalDate.now());
        reserva.setPago(pago);
        reservaRepo.save(reserva);

        // Marcar asiento como reservado si existe en el avión
        if (vuelo.getAsientos() != null) {
            for (Asiento a : vuelo.getAsientos()) {
                if (a.getLetraAsiento() == asiento && !a.isReservado()) {
                    a.setReservado(true);
                    asientoRepo.save(a);
                    break;
                }
            }
        }

        return reserva;
    }

    public Optional<Reserva> buscarReservaPorUsuario(Usuario usuario) {
        return reservaRepo.findByUsuario(usuario);
    }
}
