class Main {
  public static void main(String[] args) {
    Arreglos prueba = new Arreglos();
    int[] numeros = {1, 2, 2, 3, 3, 3};
    int [] numeros2 = {1, 4, 3, 5, 2};
    int[][] matriz = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
    char[][] frase ={{'S','i'},{'s','e'},{'p','u','d','o'}};

    
    System.out.print("En el arreglo ");
    prueba.muestra(numeros);
    System.out.println(" el número que más se repite es: " + prueba.masRepetido(numeros));
    System.out.println();
    System.out.println("Dada la matriz:");
    prueba.muestra(matriz);
    System.out.println("Su matriz espejo es:");
    prueba.muestra(prueba.matrizEspejo(matriz));
    System.out.println("Dada la matriz:");
    prueba.muestra(frase);
    System.out.println("La frase que se construye es: " + prueba.construyeFrase(frase));
    System.out.println();
    System.out.print("¿El arreglo ");
    prueba.muestra(numeros);
    System.out.print(" esta contenido en el arreglo ");
    prueba.muestra(numeros2);
    System.out.print("?"+ " " + prueba.contenido(numeros, numeros2));
    System.out.println();
    System.out.println();
    System.out.print("En el arreglo ");
    prueba.muestra(numeros);
    System.out.print(" el arreglo sin número repetidos es: ");
    prueba.muestra(prueba.quitaRepetidos(numeros));
    System.out.println();
    System.out.println();
    System.out.println("El triángulo de pascal para el nivel 5 es: ");
    prueba.muestra(prueba.pascal(5));
     System.out.println();
    System.out.println("Los ceros se toman como lugares vacios");
    

  }
}