public class PokemonFuego extends Pokemon{
  //Atributos

  /** absorveFuego*/
  protected boolean absorbeFuego;

  /** inifugo */
  protected boolean inifugo;
//Constructor
  
  public PokemonFuego(String nombre, int intensidad, Entrenador entrenador, boolean absorbeFuego, boolean inifugo){
    super (nombre, intensidad, entrenador);
    this.absorbeFuego = absorbeFuego;
    this.inifugo = inifugo;
  }

  
  @Override
  public boolean ataca(Pokemon atacado){ //Pelea entre dos pokemones, se puede atacar y bajar ps o defenderse.
    if(atacado.ps>0){
      if(atacado.defiende()){
         System.out.println(atacado.nombre+" se defendio");
        return false;
      }else{
        int ayuda=entrenador.ayudaPokemon();
        atacado.ps=atacado.ps-ayuda*intensidadAtaque;
        System.out.println(nombre +"ataca lanzallamas. "+atacado.nombre+" tiene un ps de: " + atacado.ps);
        return true;
      }
    }else{
      System.out.println("No se puede atacar");
      return false;
    }
  }

  @Override
  public boolean defiende(){ //Si el pokemon se defiende lo hace mediante ola de fuego
    if(generaAleatorio()){
      System.out.println(nombre + " se defiende con ola de fuego.");
      return true;
    }else{
      return false;
    }
  }

  @Override
  public boolean descansa(){ //Aumenta 10 puntos de ps
    if(ps>100){
      System.out.println("No puede descansar");
      return false;
    }else{
      ps+=10;
      System.out.println("Ya descanso");
      return true;
    }
  }

  @Override
  public void evoluciona(){//Aumenta la intensidad del ataque 15%
    intensidadAtaque=intensidadAtaque*15/100+intensidadAtaque;
    System.out.println(nombre+ " evoluciono. La intensidad del ataque es: "+intensidadAtaque);
  }

  @Override
  public String toString(){ //Muestra la informacion de un pokemon psiquico
      return "Pokemon \nNombre:"+nombre+"\nPs: "+ps+"\nIntensidad de ataque: "+intensidadAtaque+"\nEntrenador: "+entrenador.nombre+"\n¿Tiene absorbe fuego?: "+absorbeFuego+"\n¿Tiene inifugo?: "+inifugo;
  }

}