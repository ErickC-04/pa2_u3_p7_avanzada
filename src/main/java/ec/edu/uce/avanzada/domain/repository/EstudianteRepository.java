package ec.edu.uce.avanzada.domain.repository;

import ec.edu.uce.avanzada.domain.model.Estudiante;

public interface EstudianteRepository {

    public Estudiante buscarPorId(Integer id);

    public void eliminar(Integer id);

    public void actualizar(Estudiante estudiante);

    public void insertar(Estudiante estudiante);
}