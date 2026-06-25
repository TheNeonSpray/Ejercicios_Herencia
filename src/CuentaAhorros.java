public class CuentaAhorros extends Cuenta {

    // Attributes
    public static final double SALDO_MINIMO = 100;

    // Constructor
    public CuentaAhorros() {
        super(SALDO_MINIMO);
    }

    public CuentaAhorros(double saldoInicial) {
        super(saldoInicial >= SALDO_MINIMO ? saldoInicial : SALDO_MINIMO);
    }

    // Getters

    // Setters

    // Methods
    @Override
    public boolean retirar(double monto) {
        if (monto <= 0) {
            System.out.println("El monto a retirar debe ser mayor a 0.");
            return false;
        }

        if (getSaldo() - monto < SALDO_MINIMO) {
            System.out.println("No se puede retirar. La cuenta de ahorros debe conservar un saldo mínimo de $100.");
            return false;
        }

        return super.retirar(monto);
    }

    @Override
    public String toString() {
        return "Cuenta de ahorros - Saldo actual: $" + getSaldo();
    }
}