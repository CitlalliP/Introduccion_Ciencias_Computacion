public class Main {
    public static void main(String[] args) {
    
    System.out.println("> Prueba del método pelea el cual involucra al método de ataca <");
      Entrenador Ash=new Intermedio("Ash", 5);
      Entrenador Misty=new Principiante("Misty", 5);
      Pokemon pikachu=new PokemonElectrico("Pikachu", 15, Ash, true, true);
      Pokemon electrode=new PokemonElectrico("Electrode", 5, Misty, true, true);

      Ash.capturaPokemon(pikachu);
      Misty.capturaPokemon(electrode);
      Batalla prueba=new Batalla(Ash, Misty);
      prueba.pelea();

      Pokemon charmander=new PokemonFuego("Charmander", 15, Ash, true, true);
      Pokemon squirtle=new PokemonAgua("Squirtle", 5, Misty, true, true);

      Pokemon alakasam=new PokemonPsiquico("Alakasam", 5, Misty, true, true);

      

      System.out.println("Electrode descansará : ");
      electrode.descansa();
      System.out.println("Charmander descansa : ");
      charmander.descansa();

      pikachu.evoluciona();
      
      System.out.println(pikachu.toString());
      System.out.println(electrode.toString());
      System.out.println(squirtle.toString());
      System.out.println(charmander.toString());
      System.out.println(alakasam.toString());
    
  }
}