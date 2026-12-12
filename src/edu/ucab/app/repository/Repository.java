package edu.ucab.app.repository;

import java.util.List;
import java.util.Optional;

public interface Repository<T, ID> {
    void guardar(T entidad);
    Optional<T> buscarPorId(ID id);
    List<T> listarTodos();
    boolean existe(ID id);
    void eliminar(ID id);
}
