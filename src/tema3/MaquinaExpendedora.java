package tema3;
import java.util.Scanner;

public class MaquinaExpendedora {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int Precio_Agua = 15;
        int Precio_Jugo = 22;
        int Precio_Galletas = 22;
        int Precio_Sandwich = 45;
        int contadorAgua = 0;
        int contadorJugo = 0;
        int contadorGalletas = 0;
        int contadorSandwich = 0;
        int TotalRecaudado = 0;
        int Opcion;

        do {
            System.out.println("\n  MAQUINA EXPENDEDORA ");
            System.out.println("1- Comprar un producto");
            System.out.println("2- Consultar el total de la compra");
            System.out.println("3- Salir");
            System.out.print("Elige una opcion: ");
            Opcion = scanner.nextInt();

            switch (Opcion) {
                case 1:
                    System.out.println("1) Agua, 2) Jugo, 3) Galletas, 4) Sandwich");
                    System.out.print("Que producto quieres? ");
                    int tipo = scanner.nextInt();
                    System.out.print("Cantidad a comprar: ");
                    int Cantidad = scanner.nextInt();
                    int cobro = 0;

                    switch (tipo) {
                        case 1:
                            cobro = Cantidad * Precio_Agua;
                            contadorAgua = contadorAgua + Cantidad;
                            break;
                        case 2:
                            cobro = Cantidad * Precio_Jugo;
                            contadorJugo = contadorJugo + Cantidad;
                            break;
                        case 3:
                            cobro = Cantidad * Precio_Galletas;
                            contadorGalletas = contadorGalletas + Cantidad;
                            break;
                        case 4:
                            cobro = Cantidad * Precio_Sandwich;
                            contadorSandwich = contadorSandwich + Cantidad;
                            break;
                        default:
                            System.out.println("ERROR Producto no valido");
                            cobro = 0;
                            break;
                    }

                    if (cobro > 0) {
                        System.out.println("Total a pagar: $ " + cobro);
                        TotalRecaudado = TotalRecaudado + cobro;
                    }
                    break;

                case 2:
                    System.out.println("\nTotal de dinero recaudado");
                    System.out.println("Agua: " + contadorAgua);
                    System.out.println("Jugo: " + contadorJugo);
                    System.out.println("Galletas: " + contadorGalletas);
                    System.out.println("Sandwich: " + contadorSandwich);
                    System.out.println("Total: $ " + TotalRecaudado);
                    break;

                case 3:
                    System.out.println("Gracias por tu compra. Saliendo...");
                    break;

                default:
                    System.out.println("ERROR Elige una opcion valida");
                    break;
            }
        } while (Opcion != 3);
    }
}

