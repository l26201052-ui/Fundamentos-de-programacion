import java.util.Scanner;

public class CobroEstacionamiento {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        int Tarifa_Automovil = 20;
        int Tarifa_Camioneta = 30;
        int Tarifa_Motocicleta = 10;
        int contadorAutomovil = 0;
        int contadorCamioneta = 0;
        int contadorMotocicleta = 0;
        int totalRecaudado = 0;
        int opcion;

        do{

            System.out.println("1- Registrar vehiculo");
            System.out.println("2- Resumen del dia");
            System.out.println("3- Salir");
            opcion = scanner.nextInt();

            switch(opcion){
                case 1:
                    System.out.println("1) moto, 2) auto, 3) camioneta");
                    int tipo = scanner.nextInt();
                    System.out.println("Horas:");
                    int horas = scanner.nextInt();
                    int cobro = 0;
                    switch(tipo){
                        case 1:
                            cobro = horas * Tarifa_Motocicleta;
                            contadorMotocicleta++;
                            break;
                        case 2:
                            cobro = horas * Tarifa_Automovil;
                            contadorAutomovil++;
                            break;
                        case 3:
                            cobro = horas * Tarifa_Camioneta;
                            contadorCamioneta++;
                            break;
                    }

                    System.out.println("Total: $" + cobro);
                    totalRecaudado = totalRecaudado + cobro;
                    break;

                case 2:
                    System.out.println("RESUMEN DEL DIA");
                    System.out.println("Autos: " + contadorAutomovil);
                    System.out.println("Camionetas: " + contadorCamioneta);
                    System.out.println("Motos: " + contadorMotocicleta);
                    System.out.println("Total: $" + totalRecaudado);
                    break;
            }

        } while(opcion != 3);
    }
}
