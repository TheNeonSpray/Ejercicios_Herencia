public class Animal {
    /* Attributes */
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

    /* Methods */
    public void hacerSonido() {
        System.out.println("El animal cuyo nombre científico es " + nombreCientifico +
                ", mejor conocido como " + nombreComun + ".");
        System.out.println("Es de la especie " + especie +
                " y normalmente es un animal de tipo " + tipoDeAnimal + ".");
        System.out.println("Está emitiendo un sonido.");
    }
}