package edu.ucab.app.model;

public interface ModalidadEntrega {
    String getNombre();

    double calcularCostoEntrega(double subtotalPedido);
}