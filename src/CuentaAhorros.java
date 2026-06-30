// Se hereda de Cuenta para definir una cuenta con saldo mínimo obligatorio
public class CuentaAhorros extends Cuenta {

    // Atributos
    public static final double SALDO_MINIMO = 100;

    // Constructor
    public CuentaAhorros() {
        super(SALDO_MINIMO);
    }

    public CuentaAhorros(double saldoInicial) {
        // Se garantiza que la cuenta nunca inicie por debajo del saldo mínimo
        super(saldoInicial >= SALDO_MINIMO ? saldoInicial : SALDO_MINIMO);
    }

    // Métodos
    // Se implementa el retiro impidiendo que el saldo quede bajo el mínimo permitido
    @Override
    public boolean retirar(double monto) {
        // Se valida primero que el monto sea positivo
        if (monto <= 0) {
            System.out.println("El monto a retirar debe ser mayor a 0.");
            return false;
        }

        // Se verifica que el saldo restante no baje del mínimo de la cuenta de ahorros
        if (getSaldo() - monto < SALDO_MINIMO) {
            System.out.println("No se puede retirar. La cuenta de ahorros debe conservar un saldo mínimo de $100.");
            return false;
        }

        // Se ejecuta el retiro directamente sobre el saldo, validado el mínimo
        setSaldo(getSaldo() - monto);
        System.out.println("Retiro realizado exitosamente.");
        return true;
    }

    // Se ofrece una representación legible de la cuenta de ahorros para el usuario final
    @Override
    public String toString() {
        return "Cuenta de ahorros - Saldo actual: $" + getSaldo();
    }
}