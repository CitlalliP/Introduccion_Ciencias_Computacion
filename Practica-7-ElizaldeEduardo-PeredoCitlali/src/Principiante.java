public class Principiante extends Entrenador {
    public Principiante(String nombre, int cantidad) { //Contructor de la clase
        super(nombre, cantidad);
    }

    @Override
    public int ayudaPokemon() { //Implementación del metodo indicado en la clase padre
        return 1;
    }
}