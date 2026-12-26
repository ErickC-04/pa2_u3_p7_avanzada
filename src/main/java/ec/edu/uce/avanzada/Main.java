package ec.edu.uce.avanzada;

import java.time.LocalDate;

import ec.edu.uce.avanzada.application.CarnetService;
import ec.edu.uce.avanzada.application.EstudianteService;
import ec.edu.uce.avanzada.domain.model.Carnet;
import ec.edu.uce.avanzada.domain.model.Estudiante;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    private EstudianteService estudianteService;

    @Inject
    private CarnetService carnetService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {

        System.out.println("Corriendo Quarkus");

        // Insertar estudiante sin carnet

        Estudiante e1 = new Estudiante();
        e1.setNombre("Erick");
        e1.setCarrera("Computacion");

        this.estudianteService.insertar(e1);

        // Insertar estudiante con su carnet

        Estudiante e2 = new Estudiante();
        e2.setNombre("Daniel");
        e2.setCarrera("Computacion");

        Carnet carn2 = new Carnet();
        carn2.setFechaEmision(LocalDate.now());
        carn2.setNumero("CARN-001");
        carn2.setEstudiante(e2);

        this.carnetService.insertar(carn2);

        // Buscar estudiante

        Estudiante estudiante = this.estudianteService.buscarPorId(e1.getId());

        System.out.println(estudiante);

        // Buscar carnet

        Carnet carnet = this.carnetService.buscarPorId(carn2.getId());

        System.out.println(carnet);
        System.out.println(carnet.getEstudiante());

        return 0;
    }
}