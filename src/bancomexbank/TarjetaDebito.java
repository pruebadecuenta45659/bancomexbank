package bancomexbank;

/**
 * Clase TarjetaDebito.
 * HEREDA de Cuenta (extends).
 */
public class TarjetaDebito extends Cuenta {

    public TarjetaDebito(double apertura) {
        super(apertura);
    }

    /**
     * retirar(double cantidad)
     * Resta la cantidad indicada al monto actual.
     * Si el saldo es insuficiente, no permite el retiro.
     * @param cantidad monto a retirar de la cuenta
     * @return true si el retiro fue exitoso, false en caso contrario
     */
    public boolean retirar(double cantidad) {
        if (cantidad <= 0) {
            System.out.println("Error: La cantidad a retirar debe ser positiva.");
            return false;
        }
        
        if (getMontoActual() < cantidad) {
            System.out.println("Error: Saldo insuficiente. Saldo actual: " + getMontoActual());
            return false;
        }
        
        setMontoActual(getMontoActual() - cantidad);
        return true;
    }
}