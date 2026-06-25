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

    @Override
    public double calcularArea() {
        return largo * ancho;
    }

    @Override
    public double calcularPerimetro() {
        return 2 * (largo + ancho);
    }

    @Override
    public void imprimirFigura() {
        super.imprimirFigura();
        System.out.println("El area del rectangulo es: " + calcularArea());
        System.out.println("El perimetro del rectangulo es: " + calcularPerimetro());
    }
}