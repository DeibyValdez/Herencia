package herencia;

// Bus hereda de Transporte y agrega la ruta
public class Bus extends Transporte {

    private String ruta;

    public Bus(int capacidad, String ruta) {
        super(capacidad);
        this.ruta = ruta;
    }

    public String getRuta() {
        return ruta;
    }

    public void setRuta(String ruta) {
        this.ruta = ruta;
    }

    // Se sobrescribe descripcion() para incluir la ruta del bus
    @Override
    public void descripcion() {
        super.descripcion();
        System.out.println("Ruta: " + ruta);
    }
}
