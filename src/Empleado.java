public class Empleado {

    // Constantes
    public static final int HORAS_TRABAJADAS_DIA = 8;
    public static final int PAGO_HORA = 12500;
    public static final int DIAS_TRABAJADOS_SEMANA = 5;
    public static final int SEMANAS_MES = 4;

    // Atributos
    private String nombre;
    private String apellidos;
    private String puesto;

    // Constructor
    public Empleado(String nombre, String apellidos, String puesto) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.puesto = puesto;
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public String getPuesto() {
        return puesto;
    }

    // Setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    // Métodos
    public void trabajar() {
        System.out.println("El empleado " + nombre + " " + apellidos
                + " trabaja como " + puesto + ".");
    }

    public int calcularSalario() {
        return HORAS_TRABAJADAS_DIA * PAGO_HORA * DIAS_TRABAJADOS_SEMANA * SEMANAS_MES;
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre + " " + apellidos
                + "\nPuesto: " + puesto
                + "\nSalario mensual: ₡" + calcularSalario();
    }


}