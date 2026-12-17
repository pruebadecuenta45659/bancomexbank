package bancomexbank;

/**
 * Clase base Cuenta.
 * Maneja el saldo de cualquier tipo de cuenta.
 */
public class Cuenta {
    private double montoActual;

    public Cuenta(double montoActual) {
        this.montoActual = montoActual;
    }

    public double getMontoActual() {
        return montoActual;
    }

    public void setMontoActual(double montoActual) {
        this.montoActual = montoActual;
    }

    /**
     * Deposita una cantidad en la cuenta.
     * @param cantidad monto a depositar
     */
    public void depositar(double cantidad) {
        if (cantidad <= 0) {
            System.out.println("Error: La cantidad a depositar debe ser positiva.");
            return;
        }
        montoActual += cantidad;
        System.out.println("Depósito de $" + cantidad + " realizado.");
    }

    /**
     * Muestra el estado actual de la cuenta.
     * @return String con el saldo formateado
     */
    public String mostrarEstado() {
        return "Saldo: $" + String.format("%.2f", montoActual);
    }
}