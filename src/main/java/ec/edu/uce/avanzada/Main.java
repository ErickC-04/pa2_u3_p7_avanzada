package ec.edu.uce.avanzada;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.avanzada.application.EstudianteService;
import ec.edu.uce.avanzada.domain.model.Estudiante;
import ec.edu.uce.avanzada.domain.model.Matricula;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;



@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    private EstudianteService estudianteService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {

        Estudiante estudiante = new Estudiante();
        estudiante.setNombre("Erick Capa");
        estudiante.setCarrera("Computacion");

        Matricula matricula1 = new Matricula();
        matricula1.setNumero("MAT-001");
        matricula1.setFecha(LocalDate.of(2025, 4, 1));
        matricula1.setEstudiante(estudiante);

        Matricula matricula2 = new Matricula();
        matricula2.setNumero("MAT-002");
        matricula2.setFecha(LocalDate.of(2025, 10, 1));
        matricula2.setEstudiante(estudiante);

        Matricula matricula3 = new Matricula();
        matricula3.setNumero("MAT-003");
        matricula3.setFecha(LocalDate.of(2026, 4, 1));
        matricula3.setEstudiante(estudiante);

        List<Matricula> matriculas = new ArrayList<>();

        matriculas.add(matricula1);
        matriculas.add(matricula2);
        matriculas.add(matricula3);

        estudiante.setMatriculas(matriculas);

        this.estudianteService.insertar(estudiante);

        return 0;
    }
}