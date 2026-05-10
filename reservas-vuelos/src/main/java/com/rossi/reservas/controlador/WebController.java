package com.rossi.reservas.controlador;

import com.rossi.reservas.modelo.*;
import com.rossi.reservas.servicio.ReservaService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
public class WebController {

    @Autowired
    private ReservaService service;

    @GetMapping("/")
    public String inicio() {
        return "inicio";
    }

    @GetMapping("/registro")
    public String mostrarRegistro() {
        return "registro";
    }

    @PostMapping("/registro")
    public String registrarUsuario(
            @RequestParam String nombre,
            @RequestParam String apellido,
            @RequestParam String dni,
            @RequestParam String mail,
            @RequestParam String contrasenia,
            RedirectAttributes flash) {

        if (nombre.isBlank() || apellido.isBlank() || dni.isBlank() || mail.isBlank() || contrasenia.isBlank()) {
            flash.addFlashAttribute("error", "Completá todos los campos.");
            return "redirect:/registro";
        }

        // Verificar que el mail no esté registrado
        if (service.buscarUsuarioPorMail(mail).isPresent()) {
            flash.addFlashAttribute("error", "El mail ya está registrado.");
            return "redirect:/registro";
        }

        Usuario u = new Usuario();
        u.setNombrePersona(nombre);
        u.setApellidoPersona(apellido);
        u.setDniPersona(Integer.parseInt(dni));
        u.setCorreoElectronicoUsuario(mail);
        u.setContraseniaUsuario(contrasenia);
        service.guardarUsuario(u);

        flash.addFlashAttribute("exito", "Usuario registrado correctamente. Podés iniciar sesión.");
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String mostrarLogin() {
        return "login";
    }

    @PostMapping("/login")
    public String loginUsuario(
            @RequestParam String mail,
            @RequestParam String contrasenia,
            HttpSession session,
            RedirectAttributes flash) {

        Optional<Usuario> usuario = service.loginUsuario(mail, contrasenia);

        if (usuario.isPresent()) {
            session.setAttribute("usuarioId", usuario.get().getUsuarioId());
            session.setAttribute("usuarioNombre", usuario.get().getNombrePersona());
            return "redirect:/principal";
        } else {
            flash.addFlashAttribute("error", "Usuario o contraseña incorrectos.");
            return "redirect:/login";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }

    @GetMapping("/principal")
    public String principal(HttpSession session, Model model) {
        if (session.getAttribute("usuarioId") == null) return "redirect:/login";
        model.addAttribute("nombre", session.getAttribute("usuarioNombre"));
        return "principal";
    }

    @GetMapping("/reservar")
    public String mostrarReserva(
            @RequestParam(required = false) Long ciudadId,
            HttpSession session,
            Model model) {

        if (session.getAttribute("usuarioId") == null) return "redirect:/login";

        List<Ciudad> ciudades = service.obtenerCiudades();
        model.addAttribute("ciudades", ciudades);

        // Si se seleccionó una ciudad, cargar sus vuelos
        if (ciudadId != null) {
            Optional<Ciudad> ciudad = service.buscarCiudadPorId(ciudadId);
            ciudad.ifPresent(c -> {
                List<Vuelo> vuelos = service.obtenerVuelosPorCiudad(c);
                model.addAttribute("vuelos", vuelos);
                model.addAttribute("ciudadSeleccionada", ciudadId);
            });
        }

        return "reservar";
    }

    @PostMapping("/reservar")
    public String realizarReserva(
            @RequestParam Long vueloId,
            @RequestParam String asiento,
            @RequestParam String clase,
            HttpSession session,
            RedirectAttributes flash) {

        if (session.getAttribute("usuarioId") == null) return "redirect:/login";

        Long usuarioId = (Long) session.getAttribute("usuarioId");
        Optional<Usuario> usuarioOpt = service.buscarUsuarioPorId(usuarioId);
        Optional<Vuelo> vueloOpt = service.buscarVuelo(vueloId);

        if (usuarioOpt.isEmpty() || vueloOpt.isEmpty()) {
            flash.addFlashAttribute("error", "Datos inválidos. Intentá de nuevo.");
            return "redirect:/reservar";
        }

        Clase claseEnum;
        try {
            claseEnum = Clase.valueOf(clase.toUpperCase());
        } catch (IllegalArgumentException e) {
            flash.addFlashAttribute("error", "Clase no válida.");
            return "redirect:/reservar";
        }

        char asientoChar = asiento.toUpperCase().charAt(0);
        Vuelo vuelo = vueloOpt.get();
        Usuario usuario = usuarioOpt.get();

        // Obtener o crear tarifa
        Tarifa tarifa = service.obtenerOCrearTarifa(claseEnum, vuelo);

        try {
            Reserva reserva = service.crearReserva(usuario, vuelo, asientoChar, claseEnum, tarifa.getPrecioTarifa());
            session.setAttribute("reservaId", reserva.getId());
            flash.addFlashAttribute("exito", "¡Reserva realizada correctamente!");
            return "redirect:/ver-reserva";
        } catch (IllegalStateException e) {
            flash.addFlashAttribute("error", e.getMessage());
            return "redirect:/reservar";
        }
    }

    @GetMapping("/ver-reserva")
    public String verReserva(HttpSession session, Model model) {
        if (session.getAttribute("usuarioId") == null) return "redirect:/login";

        Long usuarioId = (Long) session.getAttribute("usuarioId");
        Optional<Usuario> usuarioOpt = service.buscarUsuarioPorId(usuarioId);

        if (usuarioOpt.isEmpty()) return "redirect:/login";

        // Buscar la reserva del usuario actual
        service.buscarReservaPorUsuario(usuarioOpt.get())
               .ifPresent(r -> model.addAttribute("reserva", r));

        model.addAttribute("usuario", usuarioOpt.get());
        return "ver-reserva";
    }
}
