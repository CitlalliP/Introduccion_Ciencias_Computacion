public class PokemonPsiquico extends Pokemon{
  //Atributos
  protected boolean sanacion;

  protected boolean premonicion;

//Constructor
  public PokemonPsiquico(String nombre, int intensidad, Entrenador entrenador, boolean sanacion, boolean premonicion){
    super (nombre, intensidad, entrenador);
    this.sanacion=sanacion;
    this.premonicion=premonicion;
  }
  
  @Override
  public boolean ataca(Pokemon atacado){ //Pelea entre dos pokemones, se puede atacar y bajar ps o defenderse.
    if(atacado.ps>0){
      if(atacado.defiende()){
         System.out.println(atacado.nombre + " se defendio");
        return false;
      }else{
        int ayuda=entrenador.ayudaPokemon();
        atacado.ps=atacado.ps-ayuda*intensidadAtaque;
      System.out.println(nombre + " ataca con confusión"+atacado.nombre+" tiene un ps de: " + atacado.ps);
      return true;
      }
    }else{
      System.out.println("No se puede atacar");
      return false;
    }
  }

  @Override
  public boolean defiende(){ //Si el pokemon se defiende lo hace mediante jaquecas
    if(generaAleatorio()){
      System.out.println(nombre + " se defiende con jaquecas.");
      return true;
    }else{
      return false;
    }
  }

  @Override
  public boolean descansa(){ //Aumenta 15 puntos de ps
    if(ps>=00){
      System.out.println("No puede descansar");
      return false;
    }else{
      ps+=15;
      System.out.println("Ya descanso");
      return true;
    }
  }

  @Override
  public void evoluciona(){//Aumenta la intensidad del ataque 35%
    intensidadAtaque=intensidadAtaque*35/100+intensidadAtaque;
    System.out.println(nombre+ " evoluciona. La intensidad del ataque es: "+intensidadAtaque);
  }

  @Override
  public String toString(){//Muestra la informacion de un pokemon psiquico
      return "Pokemon \nNombre:"+nombre+"\nPs: "+ps+"\nIntensidad de ataque: "+intensidadAtaque+"\nEntrenador: " +entrenador.nombre +"\nTiene sanacion? "+ sanacion+ "\nTiene premonicion? "+ premonicion ;
  }
  
}