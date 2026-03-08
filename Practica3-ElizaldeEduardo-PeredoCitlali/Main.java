class Main {
  public static void main(String[] args) {
    Cadenas prueba = new Cadenas();

    System.out.println("¿Cuantas vocales tiene la palabra murcielago?");
    System.out.println(prueba.vocales("murcielago"));
    System.out.println("¿Cuantal es la reversa de la palabra pelota?");
    System.out.println(prueba.reversa("pelota"));
    System.out.println("¿Cual es la posicion de g en la palabra Pejelagarto?");
    System.out.println(prueba.posicion("Pejelagarto",'g'));
    System.out.println("Cambiar las i por x en la palabra imprimir");
    System.out.println(prueba.cambiar("Imprimir", 'i', 'x'));
    System.out.println("La cadena 12 es un número natural");
    System.out.println(prueba.esNatural("12"));
    System.out.println("La cadena -15.3 es un numero real");
    System.out.println(prueba.esReal("-15.3"));
    System.out.println("¿La cadena Radar oso radar es palindroma?");
    System.out.println (prueba.palindromo("Radar oso radar"));
    System.out.println("¿La cadena Anita lava la tina es palindroma?");
    System.out.println (prueba.palindromo("Anita lava la tina"));
    System.out.println("¿Cuántas m hay en la cadena Mi mama me mima?");
    System.out.println(prueba.cuentaCaracter("Mi mama me mima", 'm'));
    System.out.println("La subcadena de computadora desde la posición 0 a la 4 es:");
    System.out.println(prueba.subCadena("Computadora",0,4));
    System.out.println("¿Es 97 un número primo?");
    System.out.println (prueba.esPrimo(97));
    System.out.println("La suma de los dígitos 15246 es:");
    System.out.println(prueba.sumaDigitos(15246));
    System.out.println("La cadena: Mañana es sábado tiene  " + prueba.cuentaPalabras("Mañana es sábado") + " palabras");
    
    
  }
}