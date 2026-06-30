// Se declara la clase como abstracta porque una cuenta genérica define el contrato
// común, pero el comportamiento de retiro depende del tipo concreto de cuenta
public abstract class Cuenta {

    // Atributos
    private double saldo;

    // Constructor
    public Cuenta() {
        this.saldo = 0;
    }

    public Cuenta(double saldoInicial) {
        // Se valida que el saldo inicial no sea negativo antes de asignarlo
        if (saldoInicial >= 0) {
            this.saldo = saldoInicial;
        } else {
            this.saldo = 0;
        }
    }

    // Getter
    public double getSaldo() {
        return saldo;
    }

    // Se ofrece un acceso protegido para que las subclases ajusten el saldo
    protected void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    // Métodos
    // Se implementa el depósito de forma concreta, ya que es común a toda cuenta
    public boolean depositar(double monto) {
        // Se valida primero que el monto sea positivo
        if (monto <= 0) {
            System.out.println("El monto a depositar debe ser mayor a 0.");
            return false;
        }

        saldo += monto;
        System.out.println("Depósito realizado exitosamente.");
        return true;
    }

    // Se declara abstracto porque la regla de retiro varía según el tipo de cuenta
    public abstract boolean retirar(double monto);

    // Se ofrece una representación legible de la cuenta para el usuario final
    @Override
    public String toString() {
        return "Saldo actual: $" + saldo;
    }
}