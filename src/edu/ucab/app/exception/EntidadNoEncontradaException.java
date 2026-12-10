package edu.ucab.app.exception;

//Lanzada cuando no se encuentra un Cliente, Producto o Pedido por su ID.

public class EntidadNoEncontradaException extends ProyectoException {
    public EntidadNoEncontradaException(String mensaje) {
        super(mensaje);
    }
}