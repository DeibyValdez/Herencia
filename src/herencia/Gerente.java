package herencia;

// Gerente hereda de Empleado y agrega un bono adicional
public class Gerente extends Empleado {

    private double bono;

    public Gerente(String nombre, double salario, double bono) {
        super(nombre, salario);
        this.bono = bono;
    }

    public double getBono() {
        return bono;
    }

    public void setBono(double bono) {
        this.bono = bono;
    }

    // El salario del gerente incluye el bono
    @Override
    public double calcularSalario() {
        return super.calcularSalario() + bono;
    }
}
