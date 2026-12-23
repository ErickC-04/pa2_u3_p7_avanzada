package ec.edu.uce.avanzada.application;

import ec.edu.uce.avanzada.domain.model.Carnet;
import ec.edu.uce.avanzada.domain.repository.CarnetRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class CarnetService {

    @Inject
    private CarnetRepository carnetRepository;

    public Carnet buscarPorId(Integer id) {
        return this.carnetRepository.buscarPorId(id);
    }

    public void eliminar(Integer id) {
        this.carnetRepository.eliminar(id);
    }

    public void actualizar(Carnet carnet) {
        this.carnetRepository.actualizar(carnet);
    }

    public void insertar(Carnet carnet) {
        this.carnetRepository.insertar(carnet);
    }
}