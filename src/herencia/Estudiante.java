package herencia;

// Estudiante hereda de Persona y agrega su carnet
public class Estudiante extends Persona {

    private String carnet;

    public Estudiante(String nombre, int edad, String carnet) {
        super(nombre, edad);
        this.carnet = carnet;
    }

    public String getCarnet() {
        return carnet;
    }

    public void setCarnet(String carnet) {
        this.carnet = carnet;
    }

    // Se sobrescribe mostrar() para incluir el carnet
    @Override
    public void mostrar() {
        super.mostrar();
        System.out.println("Carnet: " + carnet);
    }
}
