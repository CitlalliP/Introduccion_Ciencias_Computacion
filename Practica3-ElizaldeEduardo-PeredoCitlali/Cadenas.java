/******
*Programa: Cadenas.java
*@author: Elizalde Maza Jesús Eduardo & Peredo López Citlalli Abigail
*Fecha:    07/10/2023
*Descripción: En esta programa se pone en práctica el *uso de controladores de flujo así como algunos métodos
*de la clase String
*
*******/
public class Cadenas implements Metodos{

  /**
     * Dada una cadena, nos regresa el numero de vocales que contiene
     * Sin importar si son mayusculas o minusculas
     * @param cadena la cadena a analizar
     * @return el numero de vocales que contiene la cadena
     */
  public int vocales (String cadena){
    int contadorVocales=0;
    for(int rango=0; rango<cadena.length(); rango++){
      if(cadena.charAt(rango)=='a'||cadena.charAt(rango)=='e'||cadena.charAt(rango)=='i'||cadena.charAt(rango)=='o'||cadena.charAt(rango)=='u'||cadena.charAt(rango)=='A'||cadena.charAt(rango)=='E'||cadena.charAt(rango)=='I'||cadena.charAt(rango)=='O'||cadena.charAt(rango)=='U'){
        contadorVocales++;
      }
    }
    return contadorVocales;
  }
 /**
     * Regresa la cadena en reversa
     * @param cadena la cadena a revertir
     * @return la cadena revertida
     */
  public String reversa(String cadena){
    String resultado = "";
    	for(int i= cadena.length()-1; i>=0; i--){
	     resultado += ""+cadena.charAt(i); 
	}
     return resultado; 
  }
  
   /**
     * Nos regresa la posición de la primera ocurrencia 
     * del caracter en la cadena
     * Hace distinción entre mayusculas y minusculas
     * @param cadena la cadena a analizar
     * @param caracter el caracter a buscar
     * @return la posición del caracter en la cadena
     *        -1 si no se encuentra
     */
   public int posicion(String cadena, char caracter){
     int i;
     for(i=0; i<cadena.length(); i++){
       if (cadena.charAt(i) == caracter){
         return i;
       }
     }
     if (i==cadena.length()){
       return i=-1;
     }
     return i;
   }
  
   /**
     * Determina si la cadena es un numero natural
     * @param cadena la cadena a analizar
     * @return true si es un numero natural, false en otro caso
     */
  public boolean esNatural(String cadena){
    boolean bandera=false;
    for(int rango=0; rango<cadena.length(); rango++){
      char verificar=cadena.charAt(rango);
      switch(verificar){
        case '0':
          bandera=true;
          break;
        case '1':
          bandera=true;
          break;
        case '2':
          bandera=true;
          break;
        case '3':
          bandera=true;
          break;
        case '4':
          bandera=true;
          break;
        case '5':
          bandera=true;
          break;
        case '6':
          bandera=true;
          break;
        case '7':
          bandera=true;
          break;  
        case '8':
          bandera=true;
          break;          
        case '9':
          bandera=true;
          break; 
        default:
          bandera=false;
          return bandera;
          
      }
    }
    return bandera;
  }

  /**
     * Determina si la cadena es un numero real
     * @param cadena la cadena a analizar
     * @return true si es un numero entero, false en otro caso
     */
  public boolean esReal(String cadena){
    boolean bandera=false;
    for(int rango=0; rango<cadena.length(); rango++){
      char verificar=cadena.charAt(rango);
      switch(verificar){
        case'.':
          bandera=true;
        case'-':
          bandera=true;
          break;
        case '0':
          bandera=true;
          break;
        case '1':
          bandera=true;
          break;
        case '2':
          bandera=true;
          break;
        case '3':
          bandera=true;
          break;
        case '4':
          bandera=true;
          break;
        case '5':
          bandera=true;
          break;
        case '6':
          bandera=true;
          break;
        case '7':
          bandera=true;
          break;  
        case '8':
          bandera=true;
          break;          
        case '9':
          bandera=true;
          break; 
        default:
          bandera=false;
          return bandera;
          
      }
    }
    return bandera;
  }
  
/**
     * Reeplaza todas las ocurrencias de un caracter por otro
     * Hace distinción entre mayusculas y minusculas
     * @param cadena la cadena a analizar
     * @param cambiar el caracter viejo que va a ser cambiado
     * @param nuevo el caracter nuevo que va a reemplazar al viejo
     * @return la cadena con los cambios realizados
     */
  public String cambiar(String cadena, char cambiar, char nuevo){
    String resultado = "";
    for(int i=0; i<cadena.length(); i++){
      if (cadena.charAt(i)==cambiar){
        resultado+=nuevo;
      }else{
        resultado+=cadena.charAt(i);
      }
    }
    return resultado;
  }

/**
     * Reeplaza todas las ocurrencias de un caracter por una cadena
     * Hace distinción entre mayusculas y minusculas
     * @param cadena la cadena a analizar
     * @param cambiar el caracter viejo que va a ser cambiado
     * @param nuevo la cadena por la que se cambiara el caracter viejo
     * @return la cadena con los cambios realizados
     */
  public String cambiaCadena(String cadena, char cambiar, String nuevo){
    String resultado = "";
    for(int i=0; i<cadena.length(); i++){
      if (cadena.charAt(i)==cambiar){
        resultado+=nuevo;
      }else{
        resultado+=cadena.charAt(i);
      }
    }
    return resultado;
  }
  /**
     * Determina si la cadena es un palindromo
     * No toma en cuenta lo espacios en blanco
     * No hace distinción entre mayusculas y minusculas
     * @param cadena la cadena a analizar
     * @return true si es un palindromo, false en otro caso
     */
  public boolean palindromo(String cadena){
    cadena=cadena.toLowerCase();
    Cadenas intento= new Cadenas();
    cadena = intento.cambiaCadena(cadena, ' ', "");
    int recorreDer=0;
    int recorreIzq=cadena.length()-1;
    int rango;
    for (rango=0; rango<cadena.length(); rango++){
      if (cadena.charAt(recorreDer)==cadena.charAt(recorreIzq)){
        recorreDer++;
        recorreIzq--;
     }
      else {
        return false;
      }
    }
    return true;
  }
  
  /**
     * Cuanta el numero de ocurrencias de un caracter en la cadena
     * Hace distinción entre mayusculas y minusculas
     * @param cadena la cadena a analizar
     * @param caracter el caracter a buscar
     * @return el numero de ocurrencias del caracter en la cadena
     */
  public int cuentaCaracter(String cadena, char caracter){
    int contador=0;
    for(int i=0; i<cadena.length(); i++){
      if(cadena.charAt(i) == caracter){
         contador++;
      }
    }
    return contador;
  }
  
  /**
     * Dada una cadena nos regresa una subcadena 
     * @param cadena la cadena a analizar
     * @param inicio el índice donde inicia la subcadena. Este es inclusivo
     * @param fin el índice donde termina la subcadena. Este es exclusivo
     * @return
     */
   public String subCadena(String cadena, int inicio, int fin){
     String resultado="";
     for(int i=inicio; i<=fin; i++){
       resultado +=""+cadena.charAt(i);
     }
     return resultado;
   }


   /**
     * Determina si un numero es primo
     * @param numero el numero a analizar
     * @return true si es primo, false en otro caso
     */
  public boolean esPrimo(int numero){
    if(numero<=1){
      return false;
    }
    else {
      if(numero==2) {
        return true;
      }
      else{
        for (int revision=2;revision<numero;revision++){
          if (numero%revision==0)
            return false;
        }
        return true;
      }
    }
  } 

  /**
     * Hace la suma de los digitos de un numero
     * @param numero el numero a analizar
     * @return la suma de los digitos del numero
     */
  public int sumaDigitos(int numero){
    String cantidad = String.valueOf(numero);
    int suma = 0;
    for (int i=0; i<cantidad.length(); i++){
    String digitoEnCadena = ""+cantidad.charAt(i);
    int digito =Integer.parseInt(digitoEnCadena);
    suma+=digito;
    }
    return suma; 
    }

  /**
     * Cuenta la cantidad de palabras que hay en una cadena
     * Para ello no usaremos el metodo split, ni arreglos
     * @param cadena la cadena a analizar
     * @return el numero de palabras que hay en la cadena
     */
  public int cuentaPalabras(String cadena){
    int palabras=0;
    for (int i=0; i<cadena.length(); i++){
      if(cadena.charAt(i)==' '){
        palabras++;
      }
  }
    if(palabras>0){
      palabras+=1;
    }
    return palabras;
  }
  }