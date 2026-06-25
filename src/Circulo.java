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

    @Override
    public double calcularArea() {
        return Math.PI * radio * radio;
    }

    @Override
    public double calcularPerimetro() {
        return 2 * Math.PI * radio;
    }

    @Override
    public void imprimirFigura() {
        super.imprimirFigura();
        System.out.println("El area del circulo es: " + calcularArea());
        System.out.println("El perimetro del circulo es: " + calcularPerimetro());
        System.out.println("__________________________________________________________________________________");
    }
}