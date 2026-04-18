package herencia;

// LibroDigital hereda de Libro y agrega el tamaño en MB
public class LibroDigital extends Libro {

    private double tamanoMB;

    public LibroDigital(String titulo, String autor, double tamanoMB) {
        super(titulo, autor);
        this.tamanoMB = tamanoMB;
    }

    public double getTamanoMB() {
        return tamanoMB;
    }

    public void setTamanoMB(double tamanoMB) {
        this.tamanoMB = tamanoMB;
    }

    // Se sobrescribe mostrarInfo() para incluir el tamaño en MB
    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Tamaño: " + tamanoMB + " MB");
    }
}
