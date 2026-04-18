package herencia;

// Circulo hereda de Figura y calcula su area con el radio
public class Circulo extends Figura {

    private double radio;

    public Circulo(double radio) {
        super("Circulo");
        this.radio = radio;
    }

    public double getRadio() {
        return radio;
    }

    public void setRadio(double radio) {
        this.radio = radio;
    }

    // Area = PI * radio^2
    @Override
    public double calcularArea() {
        return Math.PI * radio * radio;
    }
}
