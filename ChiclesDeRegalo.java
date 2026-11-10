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
    int inChcilesComidos ;
    int inEnvoltoriosSobran;

    //calculos
    int inEnvoltoriosComidos;
    int inEnvoltoriosOferta ;
    int regalos;

    do {
      out.print("Introduce 3 valores separados por espacios," +
          "el primero el numero de envoltorios para recibir la oferta, " +
          "el segundo cuantos chicles da la oferta y el tercero el numero de chicles que compramos inicalmente: ");

      inEnvoltoriosMinimos = sc.nextInt();
      inChiclesOferta = sc.nextInt();
      inChiclesComprados = sc.nextInt();

      if (inEnvoltoriosMinimos != 0 || inChiclesOferta != 0 || inChiclesComprados != 0) {

        if (inChiclesOferta >= inEnvoltoriosMinimos){
          out.println("RUINA");
        }else
        {
          inChiclesComidos = inChiclesComprados;
          inEnvoltoriosComidos = inChiclesComprados;

          while (inEnvoltoriosComidos >= inEnvoltoriosMinimos){
            regalos = inEnvoltoriosComidos/ inEnvoltoriosMinimos;

            inChiclesComidos += regalos * inChiclesOferta;

            inEnvoltoriosComidos = inEnvoltoriosComidos % inEnvoltoriosMinimos + regalos * inChiclesOferta;
        }
          
          inEnvoltoriosSobran = inEnvoltoriosComidos;

          out.println(inChiclesComidos + " " + inEnvoltoriosSobran);
          
        }
      }
    } while (inEnvoltoriosMinimos != 0 && inChiclesOferta != 0 && inChiclesComprados != 0);
  }
}
