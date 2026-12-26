package ec.edu.uce.avanzada.domain.repository;

import ec.edu.uce.avanzada.domain.model.Carnet;

public interface CarnetRepository {

    public Carnet buscarPorId(Integer id);

    public void eliminar(Integer id);

    public void actualizar(Carnet carnet);

    public void insertar(Carnet carnet);
}