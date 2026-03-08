import java.util.Scanner;
class Main {
  
  
  public static void main(String[] args) {

    // se definen los colores 
    String red = "\033[31m";
    String green = "\033[32m";
    String yellow = "\033[33m";
    String blue = "\033[34m";
    String purple = "\033[35m";
    String white = "\u001B[37m";

    //el escaner y lo que sera el que de la opción
    Scanner sc = new Scanner(System.in);
    int opcion = 0;
    Analizador intento = new Analizador ();

    do{
    System.out.println("\n"+red+"[!] Solo elije números\n" +blue+ "[1] Encuentra la primera vocal\n" + 
      "[2] Haz un cuadrado\n"+ "[3] Rombos Numéricos\n" +"[4] Nombre abreviado\n"+"[5] Encuentra la primer vocal con wrappers\n"+ "[6] Haz un cuadrado con wrappers\n"+"[7] Salida del menú\n"+purple+"[-] Elige una opcion\n" +white);

    opcion = sc.nextInt();//numeros
      sc.nextLine();//cadenas
      switch(opcion){
        case 1: System.out.println("Ingresa una cadena");
                String cadena = sc.nextLine();
                System.out.println(intento.encuentraVocal(cadena));
                break;
        case 2: System.out.println("Ingresa un número");
                int nivel = sc.nextInt();
                intento.cuadrado(nivel);
                break;
        case 3: System.out.println("Ingresa un número");
                int n = sc.nextInt();
                intento.rombosNumericos(n);
                break;
        case 4: System.out.println("Ingresa un nombre");
              String nombre = sc.nextLine();
          System.out.println(intento.nombreAbreviado(nombre));  
          
              break;
        case 5: System.out.println("Ingresa una cadena");
              String palabra = sc.nextLine();
          System.out.println(intento.encuentraVocalWrapper(palabra));  

              break;
          case 6: System.out.println("Ingresa un número");
              int nivelC = sc.nextInt();
          intento.cuadradoWrapper(nivelC);  

              break;
          
        case 7: System.out.println(yellow + "Hasta luego, vuelva pronto");
             break;
        default: System.out.println(red + "Lo siento , no tengo esa opción :( )");

      }

    }while( opcion!=7);

  }
}