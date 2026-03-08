/******
*Programa: Analizador.java
*@author: Elizalde Maza Jesús Eduardo & Peredo López Citlalli Abigail
*Fecha:    18/10/2023
*Descripción: En esta programa se pone en práctica el *uso de controladores de flujo, se implementa la biblioteca scanner y el uso de wrappers.
*
*******/
public class Analizador implements AnalizadorCadenas{
  // se definen los colores 
  String red = "\033[31m";
  String green = "\033[32m";
  String yellow = "\033[33m";
  String blue = "\033[34m";
  String purple = "\033[35m";

  
  //Método que encuentra la primera vocal de una palabra y regresa dicha vocal.
public char encuentraVocal(String palabra){
    char primerVocal=' ';
    String cadena =palabra.toLowerCase();
    for(int rango=0; rango<cadena.length(); rango++){
      if(cadena.charAt(rango)=='a'||cadena.charAt(rango)=='e'||cadena.charAt(rango)=='i'||cadena.charAt(rango)=='o'||cadena.charAt(rango)=='u'){
        primerVocal=cadena.charAt(rango);
        break;
      }
    }
    return primerVocal;
  }
  
//Método que dado un número genera un cuadrado compuesto por dos triángulos y el lado del cuadro es igual al número.
 public void cuadrado (int nivel){
        for (int i = 0; i <= nivel-1; i++){
            String cruz= "";
            for(int j = i; j < nivel-1; j++){
                cruz += "+ ";
            }
            String asteriscos = "";
            for(int k = 0; k<= i; k++){
                asteriscos += "* ";
            }
            System.out.println(cruz + asteriscos);
        }
    }
  
  //Método que da un número genera un rombo con el valor del número dado.
  public void rombosNumericos (int n){
    for (int i = 1; i <= n; i++) {
                for (int j = 0; j < n - i; j++) {
                    System.out.print(" ");
                }
                for (int j = i - 1; j >= 1; j--) {
                    System.out.print(j+1);
                }
                for (int k = 1; k <= i; k++) {
                    System.out.print(k);
                }
                System.out.println();
            }
  
            for (int i = n - 1; i >= 1; i--) {
                for (int j = 0; j < n - i; j++) {
                    System.out.print(" ");
                }
                for (int j = i - 1; j >= 1; j--) {
                    System.out.print(j+1);
                }
                for (int k = 1; k <= i; k++) {
                    System.out.print(k);
                }
                System.out.println();
            }
      }

  //Metodo que cuando se ingresa un nombre completo este te regresa su nombre o sus nombres abreviados y los apellidos sin abreviar.    
  public String nombreAbreviado(String nombre) {
    //variables
      String nombreAbreviado = "";
      boolean esApellido = false;
      int contador = 0;
      int contador2 = 0;
    //contador 1
    for (int i = 0; i < nombre.length(); i++){
      if (nombre.charAt(i) == ' '){
        contador++;
    }
    }
    if(contador<=2){
    //metodo funcional
      for (int i = 0; i < nombre.length(); i++) {
          char c = nombre.charAt(i);
          if (c == ' ') {
              esApellido = true;
              nombreAbreviado += c;
          } else if (esApellido) {
              nombreAbreviado += Character.toUpperCase(c);
              while (i + 1 < nombre.length() && nombre.charAt(i + 1) != ' ') {
                  i++;
                  nombreAbreviado += Character.toUpperCase(nombre.charAt(i));
              }
          } else if (i == 0 || nombre.charAt(i - 1) == ' ') {
              nombreAbreviado += Character.toUpperCase(c) + ".";
          }
      }
    //termina metodo funcional
  }
    //intento de palabras de 4
    if(contador>=3){
      //metodo funcional
        for (int i = 0; i < nombre.length(); i++) {
          if(nombre.charAt(i) == ' '){
            contador2++;
          }
            char c = nombre.charAt(i);
            if (c == ' '&&contador2==2) {
                esApellido = true;
                nombreAbreviado += c;
            } else if (esApellido) {
                nombreAbreviado += Character.toUpperCase(c);
                while (i + 1 < nombre.length() && nombre.charAt(i + 1) != ' ') {
                    i++;
                    nombreAbreviado += Character.toUpperCase(nombre.charAt(i));
                }
            } else if (i == 0 || nombre.charAt(i - 1) == ' ') {
                nombreAbreviado += Character.toUpperCase(c) + ".";
            }
        }
      //termina metodo funcional
    }
      return nombreAbreviado;
  }
  
   //Este método hace lo mismo que el primero en esta clase pero esta hecho con el uso de wrappers
      public char encuentraVocalWrapper(String palabra){
        char primerVocal=' ';
        String cadena =palabra.toLowerCase();
        for(int rango=0; rango<cadena.length(); rango++){
        Character letra = cadena.charAt(rango);
        if(letra=='a'||letra=='e'||letra=='i'||letra=='o'||letra=='u'){
            primerVocal=cadena.charAt(rango);
            break;
          }
        }
        return primerVocal;
      }
 
    //Este método hace lo mismo que el segundo en esta clase pero esta hecho con el uso de wrappers
    public void cuadradoWrapper (int nivelC){
      Integer n= Integer.valueOf(nivelC);
        for (int i = 0; i <= n-1; i++){
            String cruz= "";
            for(int j = i; j < n-1; j++){
                cruz += "+ ";
            }
            String asteriscos = "";
            for(int k = 0; k<= i; k++){
                asteriscos += "* ";
            }
            System.out.println(cruz + asteriscos);
        }
    }
  
    
  
}
