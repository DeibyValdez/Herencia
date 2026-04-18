package herencia;

// FacturaCredito hereda de Factura, agrega un recargo y divide en cuotas
public class FacturaCredito extends Factura {

    private double recargo;
    private int cuotas;

    public FacturaCredito(int numero, Cliente cliente, double total, double recargo, int cuotas) {
        super(numero, cliente, total);
        this.recargo = recargo;
        this.cuotas = cuotas;
    }

    public double getRecargo() {
        return recargo;
    }

    public void setRecargo(double recargo) {
        this.recargo = recargo;
    }

    public int getCuotas() {
        return cuotas;
    }

    public void setCuotas(int cuotas) {
        this.cuotas = cuotas;
    }

    // El total a credito es el total base mas el recargo
    @Override
    public double calcularTotal() {
        return super.calcularTotal() + recargo;
    }

    public double calcularCuota() {
        if (cuotas <= 0) return 0;
        return calcularTotal() / cuotas;
    }

    @Override
    public void mostrarFactura() {
        System.out.println("=== FACTURA CREDITO #" + numero + " ===");
        cliente.mostrarCliente();
        System.out.printf("Subtotal: Q%.2f%n", total);
        System.out.printf("Recargo:  Q%.2f%n", recargo);
        System.out.printf("Total:    Q%.2f%n", calcularTotal());
        System.out.printf("Cuotas:   %d x Q%.2f%n", cuotas, calcularCuota());
        System.out.println("==============================");
    }
}
