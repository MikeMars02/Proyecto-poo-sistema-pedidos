package edu.ucab.app.model;

public class RetiroEstablecimiento implements ModalidadEntrega {
    @Override
    public String getNombre() {
        return "Retiro en Establecimiento";
    }

    @Override
    public double calcularCostoEntrega(double subtotalPedido) {
        return 0.0;
    }

    @Override
    public String toString() {
        return getNombre() + " ($0.00)";
    }
}