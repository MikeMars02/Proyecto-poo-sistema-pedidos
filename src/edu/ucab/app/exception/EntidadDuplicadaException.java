package edu.ucab.app.exception;

//Lanzada al intentar registrar un ID duplicado de Cliente, Producto o Pedido.

public class EntidadDuplicadaException extends ProyectoException {
    public EntidadDuplicadaException(String mensaje) {
        super(mensaje);
    }
}
