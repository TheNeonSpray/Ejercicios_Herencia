import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //Ejercicio 1
        Gato gato = new Gato(
                "felina",
                "Felis catus",
                "gato",
                "doméstico",
                "Alex",
                "blanco con negro",
                "4 meses",
                "Alambre"
        );

        System.out.println(gato);
        gato.hacerSonido();

        //Ejercicio 2
        Rectangulo rectangulo = new Rectangulo("Rectangulo", 25, 35);
        System.out.println(rectangulo);

        Circulo circulo = new Circulo("Circulo", 15);
        System.out.println(circulo);
        System.out.println("__________________________________________________________________________________");

        //Ejercicio 3
        Empleado empleado = new Empleado("Sonic", "the Hedgehog", "Desarrollador Java");
        System.out.println(empleado + "\n");
        EmpleadoRH empleadoRH = new EmpleadoRH("Miles \"Tails\"", "Prower", "Coordinadora de RH");

        empleado.trabajar();
        System.out.println("Salario mensual: ₡" + empleado.calcularSalario());

        System.out.println();

        empleadoRH.trabajar();
        System.out.println("Salario mensual: ₡" + empleadoRH.calcularSalario());

        System.out.println();

        empleadoRH.contratarEmpleado(empleado);

        //Ejercicio 4
        Scanner scanner = new Scanner(System.in);

        CuentaAhorros cuentaAhorros = new CuentaAhorros();

        System.out.println(cuentaAhorros);

        System.out.print("Introduce el monto a depositar: ");
        double montoDeposito = scanner.nextDouble();

        cuentaAhorros.depositar(montoDeposito);
        System.out.println(cuentaAhorros);

        System.out.print("Introduce el monto a retirar: ");
        double montoRetiro = scanner.nextDouble();

        cuentaAhorros.retirar(montoRetiro);
        System.out.println(cuentaAhorros);

        scanner.close();
    }
}