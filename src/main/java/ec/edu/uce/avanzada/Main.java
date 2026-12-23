package ec.edu.uce.avanzada;

import ec.edu.uce.avanzada.application.PasaporteService;
import ec.edu.uce.avanzada.application.PersonaService;
import ec.edu.uce.avanzada.domain.model.Pasaporte;
import ec.edu.uce.avanzada.domain.model.Persona;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    private PersonaService personaService;

    @Inject
    private PasaporteService pasaporteService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {

        System.out.println(" Corriendo Quarkus");

        // Insertar persona sin pasaporte
        /*
         * Persona p1 = new Persona();
         * p1.setCedula("1722457895");
         * p1.setNombre("Edison");
         * 
         * this.personaService.insertar(p1);
         */

        // Insertar persona con su pasaporte
        /*
         * Persona p2 = new Persona();
         * p2.setCedula("4546565");
         * p2.setNombre("Daniel");
         * // this.personaService.insertar(p2);
         * // comento pero tengo q generar un desencadenamiento en cascada
         * 
         * 
         * Pasaporte pas2 = new Pasaporte();
         * pas2.setFechaEmision(LocalDate.now());
         * pas2.setNumero("sasaasd435435435");
         * pas2.setPersona(p2);
         * 
         * this.pasaporteService.insertar(pas2);
         */
        /*
         * Persona persona = this.personaService.buscarPorId(1);
         * System.out.println(persona);
         */

        Pasaporte pass = this.pasaporteService.buscarPorId(1);
        System.out.println(pass.getNumero());
        System.out.println(pass.getFechaEmision());

       /*  System.out.println(pass);
        Persona per = pass.getPersona();
        System.out.println(per); */

        return 0;
    }
}