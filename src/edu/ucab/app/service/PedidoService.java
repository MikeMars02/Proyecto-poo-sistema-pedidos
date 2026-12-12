package edu.ucab.app.service;

import edu.ucab.app.exception.*;
import edu.ucab.app.model.*;
import edu.ucab.app.repository.PedidoRepository;

import java.util.List;

public class PedidoService {
    private final PedidoRepository pedidoRepository;
    private final ClienteService clienteService;
    private final ProductoService productoService;

    public PedidoService(PedidoRepository pedidoRepository, ClienteService clienteService, ProductoService productoService) {
        this.pedidoRepository = pedidoRepository;
        this.clienteService = clienteService;
        this.productoService = productoService;
    }

    public Pedido crearPedido(String idPedido, String idCliente) throws EntidadDuplicadaException, EntidadNoEncontradaException {
        if (pedidoRepository.existe(idPedido)) {
            throw new EntidadDuplicadaException("Ya existe un pedido registrado con el ID: " + idPedido);
        }
        Cliente cliente = clienteService.obtenerClientePorId(idCliente);
        Pedido pedido = new Pedido(idPedido, cliente);
        pedidoRepository.guardar(pedido);
        return pedido;
    }

    public void agregarProductoAPedido(String idPedido, String idProducto, int cantidad) throws EntidadNoEncontradaException, OperacionNoPermitidaException, DatoInvalidoException {
            Pedido pedido = obtenerPedidoPorId(idPedido);
            Producto producto = productoService.obtenerProductoPorId(idProducto);
            pedido.agregarProducto(producto, cantidad);
    }

    public void eliminarProductoDePedido(String idPedido, String idProducto)
            throws EntidadNoEncontradaException, OperacionNoPermitidaException, DatoInvalidoException {
        Pedido pedido = obtenerPedidoPorId(idPedido);
        pedido.eliminarProducto(idProducto);
    }

    public void cambiarModalidadEntrega(String idPedido, ModalidadEntrega modalidad) throws EntidadNoEncontradaException, OperacionNoPermitidaException {
        Pedido pedido = obtenerPedidoPorId(idPedido);
        pedido.setModalidadEntrega(modalidad);
    }

    public void confirmarPedido(String idPedido) throws EntidadNoEncontradaException, OperacionNoPermitidaException, DatoInvalidoException {
        Pedido pedido = obtenerPedidoPorId(idPedido);
        pedido.confirmar();
    }

    public void procesarPedido(String idPedido) throws EntidadNoEncontradaException, OperacionNoPermitidaException {
        Pedido pedido = obtenerPedidoPorId(idPedido);
        pedido.procesar();
    }

    public void cancelarPedido(String idPedido) throws EntidadNoEncontradaException, OperacionNoPermitidaException {
        Pedido pedido = obtenerPedidoPorId(idPedido);
        pedido.cancelar();
    }

    public Pedido obtenerPedidoPorId(String idPedido) throws EntidadNoEncontradaException {
        return pedidoRepository.buscarPorId(idPedido)
                .orElseThrow(() -> new EntidadNoEncontradaException("Pedido no encontrado con ID: " + idPedido));
    }

    public List<Pedido> listarTodosLosPedidos() {

        return pedidoRepository.listarTodos();
    }

    public List<Pedido> listarPedidosPorCliente(String idCliente) throws EntidadNoEncontradaException {
        clienteService.obtenerClientePorId(idCliente); // Valida que el cliente exista
        return pedidoRepository.buscarPorCliente(idCliente);
    }

    public List<Pedido> listarPedidosPorEstado(EstadoPedido estado) {

        return pedidoRepository.buscarPorEstado(estado);
    }
}
