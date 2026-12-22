package ec.edu.uce.avanzada.infraestructure.persistence.repository;

import ec.edu.uce.avanzada.domain.model.Pasaporte;
import ec.edu.uce.avanzada.domain.repository.PasaporteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

@ApplicationScoped
public class PasaporteRepositoryImpl implements PasaporteRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public Pasaporte buscarPorId(Integer id) {
        return this.entityManager.find(Pasaporte.class, id);
    }

    @Override
    public void eliminar(Integer id) {
        Pasaporte pasaporte = this.buscarPorId(id);
        this.entityManager.remove(pasaporte);
    }

    @Override
    public void actualizar(Pasaporte pasaporte) {
        this.entityManager.merge(pasaporte);
    }

    @Override
    public void insertar(Pasaporte pasaporte) {
        this.entityManager.persist(pasaporte);
    }
}