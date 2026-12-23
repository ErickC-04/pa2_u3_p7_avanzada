package ec.edu.uce.avanzada.application;

import ec.edu.uce.avanzada.domain.model.Estudiante;
import ec.edu.uce.avanzada.domain.repository.EstudianteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class EstudianteService {

    @Inject
    private EstudianteRepository estudianteRepository;

    public Estudiante buscarPorId(Integer id) {
        return this.estudianteRepository.buscarPorId(id);
    }

    public void eliminar(Integer id) {
        this.estudianteRepository.eliminar(id);
    }

    public void actualizar(Estudiante estudiante) {
        this.estudianteRepository.actualizar(estudiante);
    }

    public void insertar(Estudiante estudiante) {
        this.estudianteRepository.insertar(estudiante);
    }
}