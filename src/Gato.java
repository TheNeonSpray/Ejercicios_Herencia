// Se hereda de Animal para representar un animal concreto que define su propio sonido
public class Gato extends Animal {
    /* Atributos */
    private String duenio;
    private String color;
    private String edad;
    private String nombre;

    /* Constructor */
    public Gato(String especie, String nombreCientifico, String nombreComun, String tipoDeAnimal,
                String duenio, String color, String edad, String nombre) {
        super(especie, nombreCientifico, nombreComun, tipoDeAnimal);
        this.duenio = duenio;
        this.color = color;
        this.edad = edad;
        this.nombre = nombre;
    }

    /* Getters */
    public String getDuenio() {
        return duenio;
    }

    public String getColor() {
        return color;
    }

    public String getEdad() {
        return edad;
    }

    public String getNombre() {
        return nombre;
    }

    /* Setters */
    public void setDuenio(String duenio) {
        this.duenio = duenio;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setEdad(String edad) {
        this.edad = edad;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /* Métodos */
    // Se implementa el método abstracto heredado para definir el sonido propio del gato
    @Override
    public void hacerSonido() {
        // Se describe primero al gato y luego se emite su maullido característico
        System.out.println(nombre + ", que es de color " + color +
                " y tiene " + edad + " de edad, vive con su dueña " + duenio + ".");
        System.out.println("Está maullando: ¡Miau!");
        System.out.println("__________________________________________________________________________________");
    }

    // Se ofrece una representación legible del gato para el usuario final
    @Override
    public String toString() {
        return nombre + " — " + super.toString() + ", Color: " + color
                + ", Edad: " + edad + ", Dueña: " + duenio;
    }
}