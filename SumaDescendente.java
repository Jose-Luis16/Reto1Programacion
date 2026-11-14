import java.util.*;

import static java.lang.System.out;

public class SumaDescendente {
  public static void main (String[]args){
    Scanner sc = new Scanner(System.in);
    int numero_suma;
    int suma_total = 0;

    do{
      out.println ("Dime el numero con el que quieras hacer la suma descendente:");
      numero_suma = sc.nextInt();
    } while (numero_suma < 1 || numero_suma > 1000000000);

    suma_total = sumaDescendente(numero_suma);
    
    out.println("La suma descendente de:"+ suma_total);

  }

  public static int sumaDescendente(int numero_suma){
    int divisor = 10;
    int suma_total = 0;
    int numero_descendente = 0;

    while (numero_descendente != numero_suma){
      numero_descendente = numero_suma % divisor;

      suma_total += numero_descendente;
      out.println();
      divisor *=10;
    }

    return suma_total;
  }
  
}
