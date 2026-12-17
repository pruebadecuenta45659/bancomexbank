package bancomexbank;

/**
 * Clase principal: crea un objeto de cada tipo de cuenta y prueba
 * los métodos requeridos por el reto de MexBank.
 */
public class main {

    public static void main(String[] args) {

        System.out.println("===== BANCO MEXBANK =====\n");

        // ----- TARJETA DE CRÉDITO -----
        System.out.println("--- Tarjeta de Crédito ---");
        TarjetaCredito credito = new TarjetaCredito(1000);
        System.out.println("Al abrir (saldo negativo): " + credito.mostrarEstado());

        credito.sumarInteres(500);
        System.out.println("Después de un consumo de $500 + interés: " + credito.mostrarEstado());

        // ----- TARJETA DE DÉBITO -----
        System.out.println("\n--- Tarjeta de Débito ---");
        TarjetaDebito debito = new TarjetaDebito(2000);
        System.out.println("Al abrir: " + debito.mostrarEstado());

        debito.depositar(500);
        System.out.println("Después de depositar $500: " + debito.mostrarEstado());

        debito.retirar(300);
        System.out.println("Después de retirar $300: " + debito.mostrarEstado());

        // ----- CUENTA DE AHORRO -----
        System.out.println("\n--- Cuenta de Ahorro ---");
        cuentaahorro ahorro = new cuentaahorro(1500);
        System.out.println("Al abrir: " + ahorro.mostrarEstado());

        ahorro.invertir(1000);
        System.out.println("Después de invertir $1000 (+10%): " + ahorro.mostrarEstado());

        System.out.println("\n=========================");
    }
}
