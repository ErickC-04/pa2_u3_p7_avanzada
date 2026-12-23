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
        e1.setNombre("Carlos");
        e1.setCarrera("Computacion");

        this.estudianteService.insertar(e1);

        // Insertar estudiante con su carnet
        Estudiante e2 = new Estudiante();
        e2.setNombre("Andres");
        e2.setCarrera("Administracion");

        Carnet c2 = new Carnet();
        c2.setNumero("UCE001");
        c2.setFechaEmision(LocalDate.now());
        c2.setEstudiante(e2);

        this.carnetService.insertar(c2);

        // Buscar estudiante
        Estudiante estudiante = this.estudianteService.buscarPorId(e1.getId());
        System.out.println(estudiante);

        // Buscar carnet
        Carnet carnet = this.carnetService.buscarPorId(c2.getId());
        System.out.println(carnet);

        return 0;
    }
}