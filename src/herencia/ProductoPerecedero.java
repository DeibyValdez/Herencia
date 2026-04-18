package herencia;

// ProductoPerecedero hereda de Producto y agrega fecha de vencimiento
public class ProductoPerecedero extends Producto {

    private String fechaVencimiento;

    public ProductoPerecedero(String nombre, double precio, String fechaVencimiento) {
        super(nombre, precio);
        this.fechaVencimiento = fechaVencimiento;
    }

    public String getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(String fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    // Compara la fecha ingresada con la de vencimiento para saber si esta vencido
    public boolean estaVencido(String fechaActual) {
        return fechaActual.compareTo(fechaVencimiento) > 0;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Vence: " + fechaVencimiento);
    }
}
