package edu.ucab.app.exception;

//Lanzada al intentar realizar una acción inválida según el estado actual del Pedido.

public class OperacionNoPermitidaException extends ProyectoException {
    public OperacionNoPermitidaException(String mensaje) {
        super(mensaje);
    }
}
