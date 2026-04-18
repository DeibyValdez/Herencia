package herencia;

// Clase base para cuentas bancarias
public class Cuenta {

    protected double saldo;

    public Cuenta(double saldo) {
        super();
        this.saldo = saldo;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void depositar(double monto) {
        saldo += monto;
        System.out.println("Deposito exitoso. Saldo actual: Q" + saldo);
    }

    public void retirar(double monto) {
        saldo -= monto;
        System.out.println("Retiro exitoso. Saldo actual: Q" + saldo);
    }

    public void mostrarSaldo() {
        System.out.println("Saldo: Q" + saldo);
    }
}
