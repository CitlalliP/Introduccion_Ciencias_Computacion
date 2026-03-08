public class Intermedio extends Entrenador {
    public Intermedio(String nombre, int cantidad) {
        super(nombre, cantidad);
    }

    @Override
    public int ayudaPokemon() {
        return 2;
    }
}