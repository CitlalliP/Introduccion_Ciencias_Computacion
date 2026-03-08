public class MaestroPokemon extends Entrenador {
      public MaestroPokemon(String nombre, int cantidad) {
          super(nombre, cantidad);
      }

      @Override
      public int ayudaPokemon() {
          return 3;
      }
  }