public class PokemonAgua extends Pokemon{
  //Atributos

  /** Introduce la lluvia. */
  protected boolean lluvia;

  /** Piel seca */
  protected boolean pielSeca;

  //Constructor
  public PokemonAgua(String nombre, int intensidad, Entrenador entrenador, boolean lluvia, boolean pielSeca){
    super (nombre, intensidad, entrenador);
    this.lluvia = lluvia;
    this.pielSeca = pielSeca;
  }

  @Override
  public boolean ataca(Pokemon atacado){ //Pelea entre dos pokemones, se puede atacar y bajar ps o defenderse.
    if(ps<0){
      if(lluvia){
        if(generaAleatorio()){
          System.out.println(nombre + "ha utilizado pistola de agua.");
          intensidadAtaque = 12;
          return true;
        }
        else{
          System.out.println("El pokemon fallo.");
          intensidadAtaque = 0;
          return false;
        }
      }
      else {
        if(generaAleatorio()){
          System.out.println(nombre + "ha utilizado pistola de agua");
          intensidadAtaque = 10;
          return true;
        }
        else{
          System.out.println(nombre + " fallo.");
          intensidadAtaque = 0;
          return false;
        }
      }
    }
    else if(atacado.defiende()){ ////Si el pokemon se defiende lo hace mediante chorro de agua
      System.out.println("El pokemon se defendio");
      intensidadAtaque = 0;
      return false;
    }
    else{
      System.out.println(nombre + " fallo.");
      intensidadAtaque = 0;
      return false;
    } 
  }

  public boolean defiende(){
    if(generaAleatorio()){
      System.out.println(nombre + "ha utilizado chorro de agua para defenderse.");
      return true;
    }
    else{
      System.out.println("El pokemon NO se defendio.");
      return false;
    }
  }

  public boolean descansa(){ //Aumenta 10 o 8 puntos de ps
    if (ps>=100){
      System.out.println(nombre + "NO ha descansado.");
      return false;
    }
    else{
      if(lluvia){
        ps += 10;
        System.out.println(nombre + "se ha descansado.");
        return true;
      }
      else{
        ps += 8;
        System.out.println(nombre + "se ha descansado.");
        return true;
      }
    }
  }

  @Override
  public void evoluciona(){ //Aumenta la intensidad del ataque 17%
    intensidadAtaque=intensidadAtaque*17/100+intensidadAtaque;
    System.out.println("El pokemon evoluciona. La intensidad del ataque es: "+intensidadAtaque);
  }

  @Override
  public String toString(){ //Muestra la informacion de un pokemon agua
        return "Pokemon \nNombre:"+nombre+"\nPs: "+ps+"\nIntensidad de ataque: "+intensidadAtaque+"\nEntrenador: "+entrenador.nombre+"\n¿Tiene campo eléctrico: "+lluvia+"\n¿Tiene pararayos: "+pielSeca ;
  }
}