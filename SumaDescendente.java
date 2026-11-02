import java.util.*;

import static java.lang.System.out;

public class SumaDescendente {
  public static void main (String[]args){
    Scanner sc = new Scanner(System.in);
    int numero_suma;
    int suma_total = 0;
    //int divisor = 10;

    out.println ("Dime el numero con el que quieras hacer la suma descendente:");
    numero_suma = sc.nextInt();


    int numero = numero_suma % 10;

    suma_total += numero;
    out.println(numero);




  }
}