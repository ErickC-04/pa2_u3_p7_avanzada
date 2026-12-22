package ec.edu.uce.avanzada.infraestructure.persistence.repository;

import ec.edu.uce.avanzada.domain.model.Persona;
import ec.edu.uce.avanzada.domain.repository.PersonaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

@ApplicationScoped
public class PersonaRepositoryImpl implements PersonaRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public Persona buscarPorId(Integer id) {
        return this.entityManager.find(Persona.class, id);
    }

    @Override
    public void eliminar(Integer id) {
        Persona persona = this.buscarPorId(id);
        this.entityManager.remove(persona);
    }

    @Override
    public void actualizar(Persona persona) {
        this.entityManager.merge(persona);
    }

    @Override
    public void insertar(Persona persona) {
        this.entityManager.persist(persona);
    }
}