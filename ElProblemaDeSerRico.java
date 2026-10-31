import java.util.*;

    public class ElProblemaDeSerRico {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int inNumeroPruebas;
            int inLitrosTotales = 0;

            do {
                System.out.print("Indica el numero de casos de prueba que vienen a continuacion: ");
                inNumeroPruebas = sc.nextInt();
            } while (inNumeroPruebas < 0);



                for (int inI = 0; inI < inNumeroPruebas; inI++) {


                    int inMayorCapacidad;
                    int inNumeroCompartimentos;
                    int inDiferenciaCapacidad;

                do {
                    System.out.println("Introduce el numero de compartimentos," +
                            " la capacidad del mayor y la diferencia de litros entre los adyacentes");

                    inNumeroCompartimentos = sc.nextInt();

                    System.out.print("");

                    inMayorCapacidad = sc.nextInt();

                    System.out.print("");

                    inDiferenciaCapacidad = sc.nextInt();

                }while (inNumeroCompartimentos <= 0 ||
                inMayorCapacidad <= 0 ||
                inDiferenciaCapacidad <= 0);      //comprueba si son 0 o negativo y || significa 'o'
                    for (int inJ = 0; inJ < inNumeroCompartimentos; inJ++) {
                        inLitrosTotales += inMayorCapacidad;
                        inMayorCapacidad -= inDiferenciaCapacidad;

                    }
                    System.out.println(inLitrosTotales);
                    inLitrosTotales = 0;
                }


        }
    }
