package edu.ucab.app.service;

import edu.ucab.app.exception.EntidadDuplicadaException;
import edu.ucab.app.exception.EntidadNoEncontradaException;
import edu.ucab.app.model.Cliente;
import edu.ucab.app.repository.ClienteRepository;

import java.util.List;

public class ClienteService {
    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {

        this.clienteRepository = clienteRepository;
    }

    public void registrarCliente(String id, String nombre, String email) throws EntidadDuplicadaException {
        if (clienteRepository.existe(id)) {
            throw new EntidadDuplicadaException("Ya existe un cliente registrado con el ID: " + id);
        }
        Cliente cliente = new Cliente(id, nombre, email);
        clienteRepository.guardar(cliente);
    }

    public Cliente obtenerClientePorId(String id) throws EntidadNoEncontradaException {
        return clienteRepository.buscarPorId(id)
                .orElseThrow(() -> new EntidadNoEncontradaException("Cliente no encontrado con ID: " + id));
    }

    public List<Cliente> listarClientes() {

        return clienteRepository.listarTodos();
    }
}
