package herencia;

// Clase base figura con metodo de area generico
public class Figura {

    protected String nombre;

    public Figura(String nombre) {
        super();
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double calcularArea() {
        return 0;
    }

    public void mostrarArea() {
        System.out.printf("Area de %s: %.2f%n", nombre, calcularArea());
    }
}
