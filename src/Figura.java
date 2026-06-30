// Se declara la clase como abstracta porque una figura genérica no tiene
// forma definida y no debe instanciarse por sí sola
public abstract class Figura {
    // Atributos
    protected String tipoDeFigura;

    // Constructor
    public Figura(String tipoDeFigura) {
        this.tipoDeFigura = tipoDeFigura;
    }

    // Getter
    public String getTipoDeFigura() {
        return tipoDeFigura;
    }

    // Setter
    public void setTipoDeFigura(String tipoDeFigura) {
        this.tipoDeFigura = tipoDeFigura;
    }

    // Métodos
    // Se declara abstracto porque el área depende de la forma concreta de cada figura
    public abstract double calcularArea();

    // Se declara abstracto porque el perímetro depende de la forma concreta de cada figura
    public abstract double calcularPerimetro();

    // Se ofrece una representación legible de la figura para el usuario final
    @Override
    public String toString() {
        return "Tipo de figura: " + tipoDeFigura
                + " — Área: " + calcularArea()
                + ", Perímetro: " + calcularPerimetro();
    }
}