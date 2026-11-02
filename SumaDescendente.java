import java.util.*;

import static java.lang.System.out;

public class SumaDescendente {
  public static void main (String[]args){
    Scanner sc = new Scanner(System.in);
    int numero_suma;
    int suma_total = 0;
    int divisor = 10;
    int numero_descendente = 0;

    do{
      out.println ("Dime el numero con el que quieras hacer la suma descendente:");
      numero_suma = sc.nextInt();
    } while (numero_suma < 1 || numero_suma > 1000000000);


    int numero = numero_suma % 10;

    suma_total += numero;

    
    out.println("La suma descendente de " + numero + " es: " + suma_total);




  }
}
