package Strategy;

public class MainStrategy {
    public static void main(String[] args) {

        Caja caja = new Caja();

        caja.setMetodo(new PagoTarjeta());
        caja.cobrar(100);

        caja.setMetodo(new PagoNequi());
        caja.cobrar(50);

        caja.setMetodo(new PagoEfectivo());
        caja.cobrar(20);
    }
}
