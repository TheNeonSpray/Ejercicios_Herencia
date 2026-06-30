// Se declara la clase como abstracta dado que representa un concepto general
// que no debe instanciarse directamente, sino servir de base a animales concretos
public abstract class Animal {
    /* Atributos */
    protected String especie;
    protected String nombreCientifico;
    protected String nombreComun;
    protected String tipoDeAnimal;

    /* Constructor */
    public Animal(String especie, String nombreCientifico, String nombreComun, String tipoDeAnimal) {
        this.especie = especie;
        this.nombreCientifico = nombreCientifico;
        this.nombreComun = nombreComun;
        this.tipoDeAnimal = tipoDeAnimal;
    }

    /* Getters */
    public String getEspecie() {
        return especie;
    }

    public String getNombreCientifico() {
        return nombreCientifico;
    }

    public String getNombreComun() {
        return nombreComun;
    }

    public String getTipoDeAnimal() {
        return tipoDeAnimal;
    }

    /* Setters */
    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public void setNombreCientifico(String nombreCientifico) {
        this.nombreCientifico = nombreCientifico;
    }

    public void setNombreComun(String nombreComun) {
        this.nombreComun = nombreComun;
    }

    public void setTipoDeAnimal(String tipoDeAnimal) {
        this.tipoDeAnimal = tipoDeAnimal;
    }

    /* Métodos */
    // Se declara el método como abstracto para obligar a cada animal concreto
    // a definir su propia forma de emitir un sonido
    public abstract void hacerSonido();

    // Se ofrece una representación legible del animal para el usuario final
    @Override
    public String toString() {
        return nombreComun + " (" + nombreCientifico + ") — Especie: " + especie
                + ", Tipo: " + tipoDeAnimal;
    }
}