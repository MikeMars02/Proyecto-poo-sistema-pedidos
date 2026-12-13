package edu.ucab.app.model;

public class EntregaEstandar implements ModalidadEntrega {
  private static final double COSTO_FIJO = 5.00;
  
  @Override
  public String getNombre() {
    return "Entrega Estándar";
  }

  @Override
  public double calcularCostoEntrega(double subtotalPedido) {
    return COSTO_FIJO;
  }

  @Override
  public String toString() {

    return String.format("%s ($%.2f)", getNombre(), COSTO_FIJO);
  }
}
