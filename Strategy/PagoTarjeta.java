package Strategy;

public class PagoTarjeta implements EstrategyPago {
    public void pagar(double monto) {
        System.out.println("Pagando $" + monto + " con Tarjeta Crédito.");
    }
}
