package Strategy;

public class Caja {
    private EstrategyPago metodo;

    public void setMetodo(EstrategyPago metodo) {
        this.metodo = metodo;
    }

    public void cobrar(double monto) {
        metodo.pagar(monto);
    }
}
