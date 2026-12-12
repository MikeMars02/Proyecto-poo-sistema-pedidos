package edu.ucab.app.service;

import edu.ucab.app.exception.EntidadDuplicadaException;
import edu.ucab.app.exception.EntidadNoEncontradaException;
import edu.ucab.app.model.Producto;
import edu.ucab.app.repository.ProductoRepository;

import java.util.List;

public class ProductoService {
    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {

        this.productoRepository = productoRepository;
    }

    public void registrarProducto(String id, String descripcion, double precio) throws EntidadDuplicadaException {
        if (productoRepository.existe(id)) {
            throw new EntidadDuplicadaException("Ya existe un producto registrado con el ID: " + id);
        }
        Producto producto = new Producto(id, descripcion, precio);
        productoRepository.guardar(producto);
    }

    public Producto obtenerProductoPorId(String id) throws EntidadNoEncontradaException {
        return productoRepository.buscarPorId(id)
                .orElseThrow(() -> new EntidadNoEncontradaException("Producto no encontrado con ID: " + id));
    }

    public List<Producto> listarProductos() {

        return productoRepository.listarTodos();
    }
}