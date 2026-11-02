import java.util.*;
import static java.lang.System.*;


public class ChiclesDeRegalo {
  public static void main( String[] args){

    Scanner sc = new Scanner (System.in);

    //entrada
    int inEnvoltoriosMinimos;
    int inChiclesOferta;
    int inChiclesComprados;

    //salida
    int inChcilesComidos = 0;
    int inEnvoltoriosSobran;

    //calculos
    int inEnvoltoriosComidos = 0;
    int inEnvoltoriosOferta = 0;

    do {
      out.print("Introduce 3 valores separados por espacios," +
          "el primero el numero de envoltorios para recibir la oferta, " +
          "el segundo cuantos chicles da la oferta y el tercero el numero de chicles que compramos inicalmente: ");

      inEnvoltoriosMinimos = sc.nextInt();
      inChiclesOferta = sc.nextInt();
      inChiclesComprados = sc.nextInt();

      if (inChiclesOferta < inEnvoltoriosMinimos) {
        for (int inI = 1; inI <= inChiclesComprados; inI++) {
          inEnvoltoriosComidos++;
          inChcilesComidos++;
          if (inEnvoltoriosComidos == inEnvoltoriosMinimos) {
            inEnvoltoriosOferta++;
            inEnvoltoriosComidos = 0;
          }
          
        }
      }
      else{
        out.println("RUINA");
      }
    } while ( inEnvoltoriosMinimos ==0 && inChiclesOferta ==0 && inChiclesComprados ==0);
  }
}
