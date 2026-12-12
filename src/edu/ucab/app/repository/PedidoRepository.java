package edu.ucab.app.repository;

import edu.ucab.app.model.EstadoPedido;
import edu.ucab.app.model.Pedido;

import java.util.*;

public class PedidoRepository implements Repository<Pedido, String> {
    private final Map<String, Pedido> mapaPedidos = new HashMap<>();

    @Override
    public void guardar(Pedido pedido) {

        mapaPedidos.put(pedido.getId(), pedido);
    }

    @Override
    public Optional<Pedido> buscarPorId(String id) {

        return Optional.ofNullable(mapaPedidos.get(id));
    }

    @Override
    public List<Pedido> listarTodos() {

        return new ArrayList<>(mapaPedidos.values());
    }

    @Override
    public boolean existe(String id) {

        return mapaPedidos.containsKey(id);
    }

    @Override
    public void eliminar(String id) {

        mapaPedidos.remove(id);
    }

    public List<Pedido> buscarPorCliente(String idCliente) {
        List<Pedido> resultado = new ArrayList<>();
        for (Pedido p : mapaPedidos.values()) {
            if (p.getCliente().getId().equalsIgnoreCase(idCliente)) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    public List<Pedido> buscarPorEstado(EstadoPedido estado) {
        List<Pedido> resultado = new ArrayList<>();
        for (Pedido p : mapaPedidos.values()) {
            if (p.getEstado() == estado) {
                resultado.add(p);
            }
        }
        return resultado;
    }
}
