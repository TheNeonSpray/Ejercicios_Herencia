public class Figura {
    //Atributos
    protected String tipoDeFigura;

    //Constructor
    public Figura(String tipoDeFigura) {
        this.tipoDeFigura = tipoDeFigura;
    }

    //Getter
    public String getTipoDeFigura() {
        return tipoDeFigura;
    }

    //Setter
    public void setTipoDeFigura(String tipoDeFigura) {
        this.tipoDeFigura = tipoDeFigura;
    }

    //Methods
    public double calcularArea() {
        return 0;
    }

    public double calcularPerimetro() {
        return 0;
    }

    public void imprimirFigura(){
        System.out.println("Tipo de figura: " + tipoDeFigura);
    }
}