public class PokemonElectrico extends Pokemon{
  //Atributos

  /** Introduce Campo Electrico */
  protected boolean campoElectrico;

  /** Pararayos */
  protected boolean pararayos;

  // Constructor 
  public PokemonElectrico(String nombre, int intensidad, Entrenador entrenador, boolean campoElectrico, boolean pararayos){
    super (nombre, intensidad, entrenador);
    this.campoElectrico = campoElectrico;
    this.pararayos = pararayos;
  }

  @Override
  public boolean ataca(Pokemon atacado){//Pelea entre dos pokemones, se puede atacar y bajar ps o defenderse.
    if(atacado.ps>0){
      if(atacado.defiende()){
         System.out.println(atacado.nombre+" se defendio");
        return false;
      }else{
      int ayuda=entrenador.ayudaPokemon();
      atacado.ps=atacado.ps-ayuda*intensidadAtaque;
      System.out.println(nombre +" ataca fulgor."+atacado.nombre+" tiene un ps de: " + atacado.ps);
      return true;
      }
    }else{
      System.out.println("No se puede atacar");
      return false;
    }
  }

  @Override
  public boolean defiende(){ //Si el pokemon se defiende lo hace mediante descarga electrica
    if(generaAleatorio()){
      System.out.println(nombre + " se defiende con descarga eléctrica.");
      return true;
    }else{
      return false;
    }
  }

  @Override
  public boolean descansa(){ //Aumenta 12 puntos de ps
    if(ps>=100){
      System.out.println("No puede descansar");
      return false;
    }else{
      ps+=12;
      System.out.println("Ya descanso");
      return true;
    }
  }

  @Override
  public void evoluciona(){ //Aumenta la intensidad del ataque 20%
    intensidadAtaque=intensidadAtaque*20/100+intensidadAtaque;
    System.out.println(nombre+ " evoluciona. La intensidad del ataque es: "+intensidadAtaque);
  }

  @Override
  public String toString(){ //Muestra la informacion de un pokemon electrico
      return "Pokemon \nNombre:"+nombre+"\nPs: "+ps+"\nIntensidad de ataque: "+intensidadAtaque+"\nEntrenador: "+entrenador.nombre+"\n¿Tiene campo eléctrico: "+campoElectrico+"\n¿Tiene pararayos: "+pararayos ;
}
  
  

}