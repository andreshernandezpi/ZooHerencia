package org.example;

public class Caja {
    private double total;

    public void registrarPago(double monto) {
        if (monto > 0) {
            total += monto;
            System.out.println("Pago registrado: $" + monto);
        } else {
            System.out.println("Monto inválido.");
        }
    }

    public double getTotal() {
        return total;
    }
}