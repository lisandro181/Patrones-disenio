package Strategy;

public class PagoEfectivo implements EstrategyPago {
    public void pagar(double monto) {
        System.out.println("Pagando $" + monto + " en Efectivo.");
    }
}
