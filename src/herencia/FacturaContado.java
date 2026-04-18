package herencia;

// FacturaContado hereda de Factura y aplica un descuento al total
public class FacturaContado extends Factura {

    private double descuento;

    public FacturaContado(int numero, Cliente cliente, double total, double descuento) {
        super(numero, cliente, total);
        this.descuento = descuento;
    }

    public double getDescuento() {
        return descuento;
    }

    public void setDescuento(double descuento) {
        this.descuento = descuento;
    }

    // El total de contado es el total base menos el descuento
    @Override
    public double calcularTotal() {
        double totalConDescuento = super.calcularTotal() - descuento;
        // Validamos que el total no quede negativo
        if (totalConDescuento < 0) {
            System.out.println("Aviso: el descuento supera el total. Se retorna 0.");
            return 0;
        }
        return totalConDescuento;
    }

    @Override
    public void mostrarFactura() {
        System.out.println("=== FACTURA CONTADO #" + numero + " ===");
        cliente.mostrarCliente();
        System.out.printf("Subtotal:  Q%.2f%n", total);
        System.out.printf("Descuento: Q%.2f%n", descuento);
        System.out.printf("Total:     Q%.2f%n", calcularTotal());
        System.out.println("==============================");
    }
}
