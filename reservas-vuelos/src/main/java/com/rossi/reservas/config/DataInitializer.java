package com.rossi.reservas.config;

import com.rossi.reservas.modelo.*;
import com.rossi.reservas.repositorio.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired private CiudadRepository ciudadRepo;
    @Autowired private AerolineaRepository aerolineaRepo;
    @Autowired private AeropuertoRepository aeropuertoRepo;
    @Autowired private PilotoRepository pilotoRepo;
    @Autowired private AvionRepository avionRepo;
    @Autowired private AsientoRepository asientoRepo;
    @Autowired private VueloRepository vueloRepo;
    @Autowired private UsuarioRepository usuarioRepo;

    @Override
    public void run(String... args) throws Exception {
        if (ciudadRepo.count() > 0) {
            System.out.println(">>> DB ya tiene datos. Seed omitido.");
            return;
        }

        System.out.println(">>> Iniciando seed de la base de datos...");

        // --- Ciudades ---
        Ciudad bsas     = ciudadRepo.save(new Ciudad("Buenos Aires"));
        Ciudad madrid   = ciudadRepo.save(new Ciudad("Madrid"));
        Ciudad cordoba  = ciudadRepo.save(new Ciudad("Córdoba"));
        Ciudad santiago = ciudadRepo.save(new Ciudad("Santiago"));
        Ciudad lima     = ciudadRepo.save(new Ciudad("Lima"));

        // --- Aerolíneas ---
        Aerolinea airGlobal = aerolineaRepo.save(new Aerolinea("Air Global"));
        Aerolinea sky       = aerolineaRepo.save(new Aerolinea("Sky Airlines"));
        Aerolinea fly       = aerolineaRepo.save(new Aerolinea("FlyExpress"));

        // --- Aeropuertos ---
        Aeropuerto apBsAs    = aeropuertoRepo.save(new Aeropuerto("Aeropuerto de Buenos Aires", bsas));
        Aeropuerto apMadrid  = aeropuertoRepo.save(new Aeropuerto("Aeropuerto de Madrid", madrid));
        Aeropuerto apCordoba = aeropuertoRepo.save(new Aeropuerto("Aeropuerto de Córdoba", cordoba));
        Aeropuerto apSantiago= aeropuertoRepo.save(new Aeropuerto("Aeropuerto de Santiago", santiago));
        Aeropuerto apLima    = aeropuertoRepo.save(new Aeropuerto("Aeropuerto de Lima", lima));

        // --- Pilotos ---
        Piloto p1 = pilotoRepo.save(new Piloto(101, 30123456, "Juan",   "Perez"));
        Piloto p2 = pilotoRepo.save(new Piloto(102, 30234567, "Ana",    "Gomez"));
        Piloto p3 = pilotoRepo.save(new Piloto(103, 30345678, "Luis",   "Rodriguez"));
        Piloto p4 = pilotoRepo.save(new Piloto(104, 30456789, "Marta",  "Diaz"));
        Piloto p5 = pilotoRepo.save(new Piloto(105, 30567890, "Carlos", "Lopez"));

        // --- Aviones con asientos A-E ---
        Avion a1 = new Avion(201);
        Avion a2 = new Avion(202);
        Avion a3 = new Avion(203);
        avionRepo.save(a1);
        avionRepo.save(a2);
        avionRepo.save(a3);

        for (char letra : new char[]{'A', 'B', 'C', 'D', 'E'}) {
            Asiento s1 = new Asiento(1, letra, Clase.ECONOMY); s1.setAvion(a1); asientoRepo.save(s1);
            Asiento s2 = new Asiento(1, letra, Clase.ECONOMY); s2.setAvion(a2); asientoRepo.save(s2);
            Asiento s3 = new Asiento(1, letra, Clase.ECONOMY); s3.setAvion(a3); asientoRepo.save(s3);
        }

        // --- Vuelos ---
        vueloRepo.save(new Vuelo(10001, a1, apBsAs,    airGlobal, p1, LocalDate.of(2025,12,1), bsas));
        vueloRepo.save(new Vuelo(10002, a2, apBsAs,    sky,       p2, LocalDate.of(2025,12,2), bsas));
        vueloRepo.save(new Vuelo(10003, a3, apBsAs,    fly,       p3, LocalDate.of(2025,12,3), bsas));
        vueloRepo.save(new Vuelo(20001, a1, apMadrid,  airGlobal, p4, LocalDate.of(2025,12,1), madrid));
        vueloRepo.save(new Vuelo(20002, a2, apMadrid,  sky,       p5, LocalDate.of(2025,12,2), madrid));
        vueloRepo.save(new Vuelo(30001, a3, apCordoba, fly,       p1, LocalDate.of(2025,12,1), cordoba));
        vueloRepo.save(new Vuelo(40001, a1, apLima,    airGlobal, p2, LocalDate.of(2025,12,1), lima));
        vueloRepo.save(new Vuelo(40002, a2, apLima,    sky,       p3, LocalDate.of(2025,12,2), lima));
        vueloRepo.save(new Vuelo(50001, a1, apSantiago,fly,       p4, LocalDate.of(2025,12,1), santiago));
        vueloRepo.save(new Vuelo(50002, a3, apSantiago,airGlobal, p5, LocalDate.of(2025,12,2), santiago));

        // --- Usuario de prueba
        if (usuarioRepo.findByCorreoElectronicoUsuario("franco@mail.com").isEmpty()) {
            Usuario u = new Usuario();
            u.setNombrePersona("Franco");
            u.setApellidoPersona("Rossi");
            u.setDniPersona(2657561);
            u.setCorreoElectronicoUsuario("franco@mail.com");
            u.setContraseniaUsuario("1234");
            usuarioRepo.save(u);
            System.out.println(">>> Usuario de prueba creado: franco@mail.com / 1234");
        }

        System.out.println(">>> Seed completado correctamente.");
    }
}
