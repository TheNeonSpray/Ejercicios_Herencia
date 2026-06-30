// Se hereda de Figura para representar una figura concreta con sus propias fórmulas
public class Rectangulo extends Figura {
    private double largo;
    private double ancho;

    public Rectangulo(String tipoDeFigura, double largo, double ancho) {
        super(tipoDeFigura);
        this.largo = largo;
        this.ancho = ancho;
    }

    public double getLargo() {
        return largo;
    }

    public double getAncho() {
        return ancho;
    }

    public void setLargo(double largo) {
        this.largo = largo;
    }

    public void setAncho(double ancho) {
        this.ancho = ancho;
    }

    // Se implementa el cálculo del área propio del rectángulo
    @Override
    public double calcularArea() {
        return largo * ancho;
    }

    // Se implementa el cálculo del perímetro propio del rectángulo
    @Override
    public double calcularPerimetro() {
        return 2 * (largo + ancho);
    }

    // Se ofrece una representación legible del rectángulo para el usuario final
    @Override
    public String toString() {
        return super.toString();
    }
}