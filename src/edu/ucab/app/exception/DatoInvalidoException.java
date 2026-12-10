package edu.ucab.app.exception;

//Lanzada cuando los precios, cantidades u otros datos no cumplen con las reglas de negocio.

public class DatoInvalidoException extends ProyectoException {
    public DatoInvalidoException(String mensaje) {
        super(mensaje);
    }
}