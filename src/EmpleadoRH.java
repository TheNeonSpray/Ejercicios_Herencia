public class EmpleadoRH extends Empleado {

    // Constructor
    public EmpleadoRH(String nombre, String apellidos, String puesto) {
        super(nombre, apellidos, puesto);
    }

    // Métodos
    @Override
    public void trabajar() {
        System.out.println("El empleado de Recursos Humanos " + getNombre() + " " + getApellidos()
                + " trabaja gestionando procesos de personal.");
    }

    public void contratarEmpleado(Empleado empleado) {
        System.out.println(getNombre() + " " + getApellidos()
                + " contrató a " + empleado.getNombre() + " " + empleado.getApellidos()
                + " para el puesto de " + empleado.getPuesto() + ".");
        System.out.println("__________________________________________________________________________________");
    }
}