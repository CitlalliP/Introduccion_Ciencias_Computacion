/******
*Programa: Arreglos.java
*@author: Elizalde Maza Jesús Eduardo & Peredo López Citlalli Abigail
*Fecha:    13/11/2023
*Descripción: En este programa  se implementan métodos relacionados con arreglos.
*
*******/
public class Arreglos implements InterfazArreglos{
  
  public int masRepetido(int[] numeros){
    int repeticion = 0;
    int masRepetido = numeros[0];

    for (int i = 0; i < numeros.length; ++i) {
        int contador = 0;
        for (int j = 0; j < numeros.length; ++j) {
            if (numeros[j] == numeros[i]) ++contador;
        }
        if (contador > repeticion) {
            repeticion = contador;
            masRepetido = numeros[i];
        }
    }

    return masRepetido;
  }

  public int[][] matrizEspejo(int[][] arreglo) {
      int filas = arreglo.length;
      int columnas = arreglo[0].length;
      int[][] espejo = new int[filas][columnas];

      for (int i = 0; i < filas; i++) {
          for (int j = 0; j < columnas; j++) {
              espejo[i][j] = arreglo[i][columnas - j - 1];
          }
      }

      return espejo;
  }

  public String construyeFrase(char[][] frase) {
      String resultado = "";
      for (int i = 0; i < frase.length; i++) {
          for (int j = 0; j < frase[i].length; j++) {
              resultado += frase[i][j];
          }
          if (i < frase.length - 1) {
              resultado += ' ';
          }
      }
      return resultado;
  }
  
  public boolean contenido(int[] contenido, int[] contenedor){
    for (int i = 0; i < contenido.length; i++) {
      boolean contiene = false;
      for (int j = 0; j < contenedor.length; j++) {
          if (contenido[i] == contenedor[j]) {
                contiene = true;
              break;
          }
      }
      if (!contiene) {
          return false;
      }
    }
    return true;
  }
  
  public int[] quitaRepetidos(int[] arreglo){
    int[] sinRepetidos=new int[arreglo.length];
    boolean repetido;
    int contador=0;
    int j;
    for (int i = 0; i < arreglo.length; i++) {
      repetido=false;
      j=0;
      while(j<contador && !repetido){
        if(arreglo[i]==sinRepetidos[j]){
          repetido=true;
        }
        j++;
      }
      if(!repetido){
          sinRepetidos[contador]=arreglo[i];
        contador++;
      }
    }
    int[] resultado=new int[contador];
    for (int i = 0; i < contador; i++) {
        resultado[i] = sinRepetidos[i];
    }
    return resultado;
  }

  public int[][] pascal(int n) {
      int[][] pascal = new int[n][n];

      for (int i = 0; i < n; i++) {
          for (int j = 0; j <= i; j++) {
              if (j == 0 || j == i) {
                  pascal[i][j] = 1;
              } else {
                  pascal[i][j] = pascal[i - 1][j - 1] + pascal[i - 1][j];
              }
          }
      }

      return pascal;
  }
  /**
   * Permite imprimir un arreglo de enteros en la terminal.
   * @param arreglo el arreglo a mostrar.
   */
  public void muestra(int[] arreglo){
    System.out.print("{");
    for (int i = 0; i < arreglo.length; i++) {
      System.out.print(arreglo[i]);
      if (i < arreglo.length - 1) {
        System.out.print(", ");
      }
    }
    System.out.print("}");
  }
  /**
   * Permite imprimir una matriz de enteros en la terminal.
   * @param matriz la matriz a mostrar.
   */
  public void muestra(int[][] matriz){
      for(int[] renglon: matriz){
          System.out.print("[");
          for(int elemento : renglon){
              System.out.print( elemento + " ");
          }
          System.out.println("]\n");
      }
  }
  /**
   * Permite imprimir una matriz de caracteres en la terminal.
   * @param matriz la matriz a mostrar.
   */
  public void muestra(char[][] matriz){
      for(char[] renglon: matriz){
          System.out.print("[");
          for(char elemento : renglon){
              System.out.print( elemento + " ");
          }
          System.out.println("]\n");
      }
  }
}