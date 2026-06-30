// Se hereda de Figura para representar una figura concreta con sus propias fórmulas
public class Circulo extends Figura {
    private double radio;

    public Circulo(String tipoDeFigura, double radio) {
        super(tipoDeFigura);
        this.radio = radio;
    }

    public double getRadio() {
        return radio;
    }

    public void setRadio(double radio) {
        this.radio = radio;
    }

    // Se implementa el cálculo del área propio del círculo
    @Override
    public double calcularArea() {
        return Math.PI * radio * radio;
    }

    // Se implementa el cálculo del perímetro propio del círculo
    @Override
    public double calcularPerimetro() {
        return 2 * Math.PI * radio;
    }

    // Se ofrece una representación legible del círculo para el usuario final
    @Override
    public String toString() {
        return super.toString();
    }
}