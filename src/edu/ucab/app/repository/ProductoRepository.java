package edu.ucab.app.repository;

import edu.ucab.app.model.Producto;

import java.util.*;

public class ProductoRepository implements Repository<Producto, String> {
    private final Map<String, Producto> mapaProductos = new HashMap<>();

    @Override
    public void guardar(Producto producto) {

        mapaProductos.put(producto.getId(), producto);
    }

    @Override
    public Optional<Producto> buscarPorId(String id) {

        return Optional.ofNullable(mapaProductos.get(id));
    }

    @Override
    public List<Producto> listarTodos() {

        return new ArrayList<>(mapaProductos.values());
    }

    @Override
    public boolean existe(String id) {

        return mapaProductos.containsKey(id);
    }

    @Override
    public void eliminar(String id) {

        mapaProductos.remove(id);
    }
}
