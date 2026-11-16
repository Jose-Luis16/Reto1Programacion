import java.util.*;
import static java.lang.System.*;


public class ChiclesDeRegalo {
  public static void main( String[] args){

    Scanner sc = new Scanner (System.in);

    
    int inEnvoltoriosMinimos;
    int inChiclesOferta;
    int inChiclesComprados;

    
    int inChcilesComidos ;
    int inEnvoltoriosSobran;

    
    int inEnvoltoriosComidos;
    int regalos;

    do {
      out.printf("Introduce 3 valores separados por espacios,%n" +
          "el primero el numero de envoltorios para recibir la oferta,%n" +
          "el segundo cuantos chicles da la oferta y el tercero el numero de chicles que compramos inicalmente: ");

      inEnvoltoriosMinimos = sc.nextInt();
      inChiclesOferta = sc.nextInt();
      inChiclesComprados = sc.nextInt();

      if (inEnvoltoriosMinimos != 0 || inChiclesOferta != 0 || inChiclesComprados != 0) {

        if (inChiclesOferta >= inEnvoltoriosMinimos){
          out.println("RUINA");
        }else
        {
          inChcilesComidos = inChiclesComprados;
          inEnvoltoriosComidos = inChiclesComprados;

          while (inEnvoltoriosComidos >= inEnvoltoriosMinimos){
            regalos = inEnvoltoriosComidos/ inEnvoltoriosMinimos;

            inChcilesComidos += regalos * inChiclesOferta;

            inEnvoltoriosComidos = (inEnvoltoriosComidos % inEnvoltoriosMinimos) + (regalos * inChiclesOferta);
        }
          
          inEnvoltoriosSobran = inEnvoltoriosComidos;

          out.println(inChcilesComidos + " " + inEnvoltoriosSobran);
          
        }
      }
    } while (inEnvoltoriosMinimos != 0 || inChiclesOferta != 0 || inChiclesComprados != 0);
  }
}
