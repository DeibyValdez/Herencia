package herencia;

// Clase base de factura, de aqui heredan FacturaContado y FacturaCredito
public class Factura {

    protected int numero;
    protected Cliente cliente;
    protected double total;

    public Factura(int numero, Cliente cliente, double total) {
        super();
        this.numero = numero;
        this.cliente = cliente;
        // El total no puede ser negativo
        if (total < 0) {
            System.out.println("Error: el total no puede ser negativo. Se asignara 0.");
            this.total = 0;
        } else {
            this.total = total;
        }
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        if (total < 0) {
            System.out.println("Error: el total no puede ser negativo.");
        } else {
            this.total = total;
        }
    }

    public double calcularTotal() {
        return total;
    }

    public void mostrarFactura() {
        System.out.println("=== FACTURA #" + numero + " ===");
        cliente.mostrarCliente();
        System.out.printf("Total: Q%.2f%n", calcularTotal());
        System.out.println("=================");
    }
}
