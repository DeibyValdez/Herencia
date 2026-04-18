package herencia;

// Perro hereda de Animal y redefine su sonido especifico
public class Perro extends Animal {

    public Perro(String nombre) {
        super(nombre);
    }

    // Se sobrescribe hacerSonido() para que el perro ladre
    @Override
    public void hacerSonido() {
        System.out.println(nombre + " dice: Guau guau!");
    }
}
