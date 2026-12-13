package edu.ucab.app.model;

public class EntregaExpress implements ModalidadEntrega {
  private static final double COSTO_FIJO = 10.00;
  private static final double PORCENTAJE_RECARGO = 0.05;

  @Override
  public String getNombre() {
    return "Entrega Express";
  }

  @Override
  public double calcularCostoEntrega(double subtotalPedido) {
    return COSTO_FIJO + (subtotalPedido * PORCENTAJE_RECARGO);
  }

  @Override
  public String toString() {
    return getNombre() + " ($10.00 + 5% subtotal)";
  }
}
