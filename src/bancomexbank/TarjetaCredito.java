package bancomexbank;

/**
 * Clase TarjetaCredito.
 * HEREDA de Cuenta (extends).
 * La tarjeta de crédito maneja saldo NEGATIVO (deuda con el banco).
 */
public class TarjetaCredito extends Cuenta {

    public TarjetaCredito(double apertura) {
        super(-Math.abs(apertura)); // se asegura que el monto sea negativo
    }

    /**
     * sumarInteres(double cantidad)
     * - Registra un cargo/compra (cantidad) que aumenta la deuda.
     * - Calcula el 15% de interés sobre el monto actual (la deuda) y lo suma también a la deuda.
     * @param cantidad monto del cargo que se suma a la deuda (debe ser positivo)
     */
    public void sumarInteres(double cantidad) {
        if (cantidad <= 0) {
            System.out.println("Error: La cantidad debe ser positiva.");
            return;
        }
        
        // Aumentar la deuda con el cargo
        setMontoActual(getMontoActual() - cantidad);
        
        // Calcular 15% de interés sobre la deuda total
        double interes = Math.abs(getMontoActual()) * 0.15;
        
        // Aumentar la deuda con el interés
        setMontoActual(getMontoActual() - interes);
        
        System.out.println("Cargo aplicado: $" + cantidad);
        System.out.println("Interés aplicado (15%): $" + interes);
    }
}