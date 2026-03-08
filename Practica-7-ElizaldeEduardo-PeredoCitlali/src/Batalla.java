/******
*Programa: Batalla.java
*@author: Elizalde Maza Jesús Eduardo & Peredo López Citlalli Abigail
*Fecha:    28/11/2023
*Descripción: En esta práctica se crean pokemones, entrenadores y  
* algunos metodos como atacar, evolucionar, pelear, apartir de 
* herencia.
*
*******/
import java.util.Scanner;

public class Batalla{
  public static Entrenador entrenador1;
  public static Entrenador entrenador2;

  public Batalla(Entrenador entrenador1, Entrenador entrenador2){
    this.entrenador1 = entrenador1;
    this.entrenador2 = entrenador2;
  }

  public void pelea(){
    if(entrenador1.pokemon.length==entrenador2.pokemon.length){
    System.out.println("Comienza la pelea entre " + entrenador1.nombre + " y " + entrenador2.nombre);
    System.out.println("El combate comienza!");
        for(int i = 0; i < entrenador1.pokemon.length; i++){
          if(entrenador1.pokemon[i] == null || entrenador2.pokemon[i] == null){
            break;
          }else{
          while(entrenador1.pokemon[i].ps>0 && entrenador2.pokemon[i].ps>0){
          entrenador1.pokemon[i].ataca(entrenador2.pokemon[i]);
          entrenador2.pokemon[i].ataca(entrenador1.pokemon[i]);
          } 
          if(entrenador1.pokemon[i].ps<=0){
            System.out.println("El pokemon de " + entrenador1.nombre + " ha sido derrotado. \n Gano el pokemon de " + entrenador2.nombre);
          }else{
            System.out.println("El pokemon de " + entrenador2.nombre + " ha sido derrotado. \n Gano el pokemon de " + entrenador1.nombre);
          }
          } 
    }
    
  }else{
      System.out.println("Los entrenadores no tienen el mismo numero de pokemones");
  }
  
  }
  
    public static void main(String[] args) {

        //Declaracion de colores
      String red = "\033[31m";
      String green = "\033[32m";
      String yellow = "\033[33m";
      String blue = "\033[34m";
      String purple = "\033[35m";
      String white = "\u001B[37m";
      String cyan = "\033[36m";

      Scanner sc = new Scanner(System.in);
      String opcion = "";

      Entrenador Ash=new Intermedio("Ash", 5);
      Entrenador Misty=new Principiante("Misty", 5);
      Pokemon pikachu=new PokemonElectrico("Pikachu", 15, Ash, true, true);
      Pokemon electrode=new PokemonElectrico("Electrode", 5, Misty, true, true);

      Ash.capturaPokemon(pikachu);
      Misty.capturaPokemon(electrode);
      //Menu
      do{
        System.out.println("\n"+red+"[!] Solo elije números\n" +blue + "[1] Captura un pokemon\n"+"[2] Ataca a un pokemon\n"+"[3] Descanso del pokemon\n"+"[4] Evolución del pokemon\n"+"[5] Pokemones de un entrenador\n"+"[6] Ver batalla \n"+"[7] Salida del menú\n"+purple+"[-] Elige una opcion\n" +white);
        sc.nextLine();
        System.out.println("Confirma tu selección");
      opcion = sc.nextLine();
        switch(opcion){
          case "1":  System.out.println("Ingresa el nombre del pokemon a capturar: ");
            String nombre = sc.nextLine();
            System.out.println("Ingresa la intensidad del nuevo pokemon: ");
            int intensidad = sc.nextInt();
            sc.nextLine();
            System.out.println("Ingresa el nombre del entrenador que va a capturar: ");
            String nombreEntrenador = sc.nextLine();
            Entrenador entrenador=new Principiante ( nombreEntrenador, 3);
            System.out.println("Ingresa el tipo de pokemon:  ");
            String tipo = sc.nextLine();
            if(tipo.equals("Electrico")){
            Pokemon pokemon=new PokemonElectrico(nombre, intensidad, entrenador, true, true);
              entrenador.capturaPokemon(pokemon);
            }else if(tipo.equals("Agua")){
              Pokemon pokemon=new PokemonAgua(nombre, intensidad, entrenador, true, true);
              entrenador.capturaPokemon(pokemon);
            }else if(tipo.equals("Fuego")){
              Pokemon pokemon=new PokemonFuego(nombre, intensidad,entrenador, true, true);
              entrenador.capturaPokemon(pokemon);
            }else if(tipo.equals("Psiquico")){
              Pokemon pokemon=new PokemonPsiquico(nombre, intensidad, entrenador, true, true);
              entrenador.capturaPokemon(pokemon);
            }else{
              System.out.println("No se encontro el tipo de pokemon");
            }
            entrenador.muestraPokemon();
            break;

          case "2": 
          System.out.println("\nElije a que pokemon quieres atacar");
          String nombre1 = sc.nextLine();
          System.out.println("Con que pokemon atacaras");
          String nombre2 = sc.nextLine();
          Pokemon atacar=new PokemonFuego(nombre2, 5, Misty, true, true);
          Pokemon atacado=new PokemonElectrico(nombre1, 5, Ash, true, true);
          atacar.ataca(atacado);

          break;

          case "3":  System.out.println("\nElije que pokemon quieres que descanse");
            String nombrePokemon = sc.nextLine();
            Pokemon pokemon=new PokemonFuego(nombrePokemon, 5, Misty, true, true);
            pokemon.descansa();
            break;

          case "4": System.out.println("\nElije que pokemon quieres evolucionar");
            String nombreEvoluciona = sc.nextLine();
            Pokemon pokemonin=new PokemonFuego(nombreEvoluciona, 5, Misty, true, true);
            pokemonin.evoluciona();
            break;

            case "5":  System.out.println("\nElije de que entrenador quieres ver sus pokemones");
            String entrena= sc.nextLine();
            Entrenador ent=new Principiante(entrena, 3);
            ent.capturaPokemon(pikachu);
            ent.capturaPokemon(electrode);
            ent.muestraPokemon();
            break;
            
            case "6": System.out.println("\nBienvenido a la batalla");
            Batalla prueba=new Batalla(Ash, Misty);
            prueba.pelea();

            System.out.println(pikachu.toString());
            System.out.println(electrode.toString());
            break;
            
          case "7": System.out.println(yellow + "Hasta luego, vuelva pronto");
                sc.close();
                return;

          default: System.out.println(red + "Lo siento , no tengo esa opción :( )");

        }
      }while(true);

    }
  
  
  
}