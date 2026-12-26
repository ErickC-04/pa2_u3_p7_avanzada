package ec.edu.uce.avanzada.infraestructure.persistence.repository;

import ec.edu.uce.avanzada.domain.model.Carnet;
import ec.edu.uce.avanzada.domain.repository.CarnetRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

@ApplicationScoped
public class CarnetRepositoryImpl implements CarnetRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public Carnet buscarPorId(Integer id) {
        return this.entityManager.find(Carnet.class, id);
    }

    @Override
    public void eliminar(Integer id) {
        Carnet carnet = this.buscarPorId(id);
        this.entityManager.remove(carnet);
    }

    @Override
    public void actualizar(Carnet carnet) {
        this.entityManager.merge(carnet);
    }

    @Override
    public void insertar(Carnet carnet) {
        this.entityManager.persist(carnet);
    }
}