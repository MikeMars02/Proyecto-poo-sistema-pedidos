package edu.ucab.app.model;

import edu.ucab.app.exception.DatoInvalidoException;
import edu.ucab.app.exception.OperacionNoPermitidaException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;


public class Pedido {
    private final String id;
    private final Cliente cliente;
    private final List<ItemPedido> items;
    private EstadoPedido estado;
    private ModalidadEntrega modalidadEntrega;

    public Pedido(String id, Cliente cliente) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("El ID del pedido no puede estar vacío.");
        }
        if (cliente == null) {
            throw new IllegalArgumentException("El cliente del pedido no puede ser nulo.");
        }
        this.id = id.trim();
        this.cliente = cliente;
        this.items = new ArrayList<>();
        this.estado = EstadoPedido.CREADO;
        this.modalidadEntrega = new RetiroEstablecimiento(); // Modalidad por defecto
    }

    public String getId() {
        return id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public EstadoPedido getEstado() {
        return estado;
    }

    public ModalidadEntrega getModalidadEntrega() {
        return modalidadEntrega;
    }

    public void setModalidadEntrega(ModalidadEntrega modalidadEntrega) throws OperacionNoPermitidaException {
        validarModificable("cambiar la modalidad de entrega");
        if (modalidadEntrega == null) {
            throw new IllegalArgumentException("La modalidad de entrega no puede ser nula.");
        }
        this.modalidadEntrega = modalidadEntrega;
    }

    public List<ItemPedido> getItems() {
        return Collections.unmodifiableList(items);
    }

    public void agregarProducto(Producto producto, int cantidad) throws OperacionNoPermitidaException, DatoInvalidoException {
        validarModificable("agregar productos");

        if (producto == null) {
            throw new DatoInvalidoException("El producto a agregar no puede ser nulo.");
        }
        if (cantidad <= 0) {
            throw new DatoInvalidoException("La cantidad solicitada debe ser mayor a cero.");
        }

        // Verificar si el producto ya está en el pedido (Evitar duplicados dentro del pedido)
        for (ItemPedido item : items) {
            if (item.getProducto().equals(producto)) {
                throw new DatoInvalidoException("El producto '" + producto.getDescripcion() + "' ya existe en el pedido.");
            }
        }

        items.add(new ItemPedido(producto, cantidad));
    }


    public void eliminarProducto(String idProducto) throws OperacionNoPermitidaException, DatoInvalidoException {
        validarModificable("eliminar productos");

        boolean removido = items.removeIf(item -> item.getProducto().getId().equals(idProducto));
        if (!removido) {
            throw new DatoInvalidoException("El producto con ID '" + idProducto + "' no se encuentra dentro del pedido.");
        }
    }

    public double calcularSubtotal() {
        double subtotal = 0.0;
        for (ItemPedido item : items) {
            subtotal += item.getSubtotalItem();
        }
        return subtotal;
    }


    public double calcularCostoEnvio() {
        return modalidadEntrega.calcularCostoEntrega(calcularSubtotal());
    }


    public double calcularTotal() {
        return calcularSubtotal() + calcularCostoEnvio();
    }


    public void confirmar() throws OperacionNoPermitidaException, DatoInvalidoException {
        validarEstadoTransicion(EstadoPedido.CREADO, "confirmar");
        if (items.isEmpty()) {
            throw new DatoInvalidoException("No se puede confirmar un pedido vacío.");
        }
        this.estado = EstadoPedido.CONFIRMADO;
    }

    public void procesar() throws OperacionNoPermitidaException {
        validarEstadoTransicion(EstadoPedido.CONFIRMADO, "procesar");
        this.estado = EstadoPedido.PROCESADO;
    }


    public void cancelar() throws OperacionNoPermitidaException {
        if (this.estado == EstadoPedido.PROCESADO) {
            throw new OperacionNoPermitidaException("No se puede cancelar un pedido que ya ha sido procesado.");
        }
        if (this.estado == EstadoPedido.CANCELADO) {
            throw new OperacionNoPermitidaException("El pedido ya se encuentra cancelado.");
        }
        this.estado = EstadoPedido.CANCELADO;
    }

    private void validarModificable(String accion) throws OperacionNoPermitidaException {
        if (this.estado != EstadoPedido.CREADO) {
            throw new OperacionNoPermitidaException("No se puede " + accion + " porque el pedido está en estado: " + estado);
        }
    }

    private void validarEstadoTransicion(EstadoPedido estadoEsperado, String accion) throws OperacionNoPermitidaException {
        if (this.estado != estadoEsperado) {
            throw new OperacionNoPermitidaException("No se puede " + accion + " un pedido que está en estado: " + estado + ". Debe estar en estado " + estadoEsperado + ".");
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Pedido pedido = (Pedido) o;
        return Objects.equals(id, pedido.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("========================================\n");
        sb.append(String.format("PEDIDO ID: %s | ESTADO: %s\n", id, estado));
        sb.append(String.format("CLIENTE: %s (%s)\n", cliente.getNombre(), cliente.getId()));
        sb.append(String.format("MODALIDAD DE ENTREGA: %s\n", modalidadEntrega.getNombre()));
        sb.append("----------------------------------------\n");
        sb.append("PRODUCTOS:\n");
        if (items.isEmpty()) {
            sb.append("  (Sin productos añadidos)\n");
        } else {
            for (ItemPedido item : items) {
                sb.append(String.format("  - %s\n", item));
            }
        }
        sb.append("----------------------------------------\n");
        sb.append(String.format("SUBTOTAL:     $%.2f\n", calcularSubtotal()));
        sb.append(String.format("COSTO ENVÍO:  $%.2f\n", calcularCostoEnvio()));
        sb.append(String.format("TOTAL PEDIDO: $%.2f\n", calcularTotal()));
        sb.append("========================================\n");
        return sb.toString();
    }
}