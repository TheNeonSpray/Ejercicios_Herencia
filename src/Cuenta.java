public class Cuenta {

    // Attributes
    private double saldo;

    // Constructor
    public Cuenta() {
        this.saldo = 0;
    }

    public Cuenta(double saldoInicial) {
        if (saldoInicial >= 0) {
            this.saldo = saldoInicial;
        } else {
            this.saldo = 0;
        }
    }

    // Getters
    public double getSaldo() {
        return saldo;
    }

    // Methods
    public boolean depositar(double monto) {
        if (monto <= 0) {
            System.out.println("El monto a depositar debe ser mayor a 0.");
            return false;
        }

        saldo += monto;
        System.out.println("Depósito realizado exitosamente.");
        return true;
    }

    public boolean retirar(double monto) {
        if (monto <= 0) {
            System.out.println("El monto a retirar debe ser mayor a 0.");
            return false;
        }

        if (monto > saldo) {
            System.out.println("Saldo insuficiente para realizar el retiro.");
            return false;
        }

        saldo -= monto;
        System.out.println("Retiro realizado exitosamente.");
        return true;
    }

    @Override
    public String toString() {
        return "Saldo actual: $" + saldo;
    }
}