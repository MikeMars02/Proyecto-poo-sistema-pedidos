package edu.ucab.app.repository;

import edu.ucab.app.model.Cliente;

import java.util.*;

public class ClienteRepository implements Repository<Cliente, String> {

    private final Map<String, Cliente> mapaClientes = new HashMap<>();

    @Override
    public void guardar(Cliente cliente) {

        mapaClientes.put(cliente.getId(), cliente);
    }

    @Override
    public Optional<Cliente> buscarPorId(String id) {

        return Optional.ofNullable(mapaClientes.get(id));
    }

    @Override
    public List<Cliente> listarTodos() {

        return new ArrayList<>(mapaClientes.values());
    }

    @Override
    public boolean existe(String id) {

        return mapaClientes.containsKey(id);
    }

    @Override
    public void eliminar(String id) {

        mapaClientes.remove(id);
    }
}
