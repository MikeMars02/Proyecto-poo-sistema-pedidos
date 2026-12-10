package edu.ucab.app.exception;
//
//Excepción base para todas las situaciones excepcionales del sistema.

public class ProyectoException extends Exception {
    public ProyectoException(String mensaje) {
        super(mensaje);
    }
}