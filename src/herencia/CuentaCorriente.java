package herencia;

// CuentaCorriente hereda de Cuenta y permite sobregiro hasta un limite
public class CuentaCorriente extends Cuenta {

    private double limiteSobregiro;

    public CuentaCorriente(double saldo, double limiteSobregiro) {
        super(saldo);
        this.limiteSobregiro = limiteSobregiro;
    }

    public double getLimiteSobregiro() {
        return limiteSobregiro;
    }

    public void setLimiteSobregiro(double limiteSobregiro) {
        this.limiteSobregiro = limiteSobregiro;
    }

    // Se sobrescribe retirar() para permitir sobregiro dentro del limite
    @Override
    public void retirar(double monto) {
        if (saldo - monto >= -limiteSobregiro) {
            super.retirar(monto);
        } else {
            System.out.println("Retiro denegado. Supera el limite de sobregiro permitido (Q" + limiteSobregiro + ").");
        }
    }
}
