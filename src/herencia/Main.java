package herencia;

public class Main {

    public static void main(String[] args) {

        // === Ejercicio 1: Persona, Docente, Estudiante ===
        System.out.println("=== Ejercicio 1: Persona, Docente, Estudiante ===");
        Persona persona = new Persona("Carlos", 40);
        persona.mostrar();

        Docente docente = new Docente("Walter Corado", 38, "Programacion");
        docente.mostrar();

        Estudiante estudiante = new Estudiante("Deiby", 18, "0905-25-14041");
        estudiante.mostrar();
        System.out.println();

        // === Ejercicio 2: Cuenta y CuentaCorriente ===
        System.out.println("=== Ejercicio 2: Cuenta y CuentaCorriente ===");
        CuentaCorriente cc = new CuentaCorriente(200.0, 100.0);
        cc.mostrarSaldo();
        cc.retirar(250.0); // Usa el sobregiro, valido
        cc.retirar(100.0); // Supera el limite, denegado
        System.out.println();

        // === Ejercicio 3: Producto y ProductoPerecedero ===
        System.out.println("=== Ejercicio 3: Producto y ProductoPerecedero ===");
        ProductoPerecedero pp = new ProductoPerecedero("Leche", 12.50, "2025-04-20");
        pp.mostrarInfo();
        System.out.println("Vencido al 2025-04-17: " + pp.estaVencido("2025-04-17")); // false
        System.out.println("Vencido al 2025-04-25: " + pp.estaVencido("2025-04-25")); // true
        System.out.println();

        // === Ejercicio 4: Transporte y Bus ===
        System.out.println("=== Ejercicio 4: Transporte y Bus ===");
        Bus bus = new Bus(50, "Jutiapa - Guatemala");
        bus.descripcion();
        System.out.println();

        // === Ejercicio 5: Empleado y Gerente ===
        System.out.println("=== Ejercicio 5: Empleado y Gerente ===");
        Empleado empleado = new Empleado("Luis", 3500.0);
        empleado.mostrarInfo();

        Gerente gerente = new Gerente("Ana", 5000.0, 1500.0);
        gerente.mostrarInfo();
        System.out.println();

        // === Ejercicio 6: Animal y Perro ===
        System.out.println("=== Ejercicio 6: Animal y Perro ===");
        Animal animal = new Animal("Animal");
        animal.hacerSonido();

        Perro perro = new Perro("Firulais");
        perro.hacerSonido();
        System.out.println();

        // === Ejercicio 7: Vehiculo y Moto ===
        System.out.println("=== Ejercicio 7: Vehiculo y Moto ===");
        Moto moto = new Moto("Yamaha", 180, 600);
        moto.mostrarInfo();
        System.out.println();

        // === Ejercicio 8: Figura, Rectangulo y Circulo ===
        System.out.println("=== Ejercicio 8: Figura, Rectangulo y Circulo ===");
        Rectangulo rect = new Rectangulo(5, 3);
        rect.mostrarArea();

        Circulo circ = new Circulo(4);
        circ.mostrarArea();
        System.out.println();

        // === Ejercicio 9: Libro y LibroDigital ===
        System.out.println("=== Ejercicio 9: Libro y LibroDigital ===");
        Libro libro = new Libro("Clean Code", "Robert C. Martin");
        libro.mostrarInfo();

        LibroDigital ld = new LibroDigital("Effective Java", "Joshua Bloch", 15.4);
        ld.mostrarInfo();
        System.out.println();

        // === Ejercicio 10: Sistema de Facturacion ===
        System.out.println("=== Ejercicio 10: Sistema de Facturacion ===");
        Cliente cliente1 = new Cliente("Deiby Valdez", "1234567-8");
        FacturaContado fc = new FacturaContado(1, cliente1, 500.0, 50.0);
        fc.mostrarFactura();

        Cliente cliente2 = new Cliente("Maria Lopez", "9876543-2");
        FacturaCredito fCred = new FacturaCredito(2, cliente2, 1200.0, 150.0, 6);
        fCred.mostrarFactura();

        // Prueba de total negativo
        Factura fInvalida = new Factura(3, cliente1, -100.0);
        fInvalida.mostrarFactura();
    }
}
