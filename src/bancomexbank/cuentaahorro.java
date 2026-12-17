package bancomexbank;

/**
 * Clase CuentaAhorro.
 * HEREDA de Cuenta (extends).
 */
public class cuentaahorro extends Cuenta {

    public cuentaahorro(double apertura) {
        super(apertura);
    }

    /**
     * invertir(double cantidad)
     * - Deposita la cantidad a invertir.
     * - Aumenta un 10% de rendimiento sobre el monto actual.
     * @param cantidad monto a invertir (debe ser positivo)
     */
    public void invertir(double cantidad) {
        // Validar que la cantidad sea positiva
        if (cantidad <= 0) {
            System.out.println("Error: La cantidad a invertir debe ser positiva.");
            return;
        }
        
        // Guardar el saldo antes de la inversión para calcular rendimiento
        double saldoanterior = getMontoActual();
        
        // Depositar la cantidad (método heredado de Cuenta)
        depositar(cantidad);
        
        // Calcular 10% de rendimiento sobre el nuevo saldo total
        double rendimiento = getMontoActual() * 0.10;
        
        // Aplicar el rendimiento
        setMontoActual(getMontoActual() + rendimiento);
        
        // Mostrar información de la operación
        System.out.println("Inversión realizada: $" + cantidad);
        System.out.println("Rendimiento aplicado (10%): $" + rendimiento);
        System.out.println("Saldo total después de inversión: $" + getMontoActual());
    }
}