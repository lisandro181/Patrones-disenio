package Strategy;

public class PagoNequi implements EstrategyPago {
    public void pagar(double monto) {
        System.out.println("Pagando $" + monto + " con Nequi.");
    }
}
