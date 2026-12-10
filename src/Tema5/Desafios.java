package Tema5;
import java.util.Scanner;

public class Desafios {
    public static void presentarDesafio(int n) {
        switch (n) {
            case 1:
                System.out.println("DESAFÍO 1. Secuencia numérica");
                System.out.println("Encuentra el siguiente número: 2, 6, 12, 20, 30, 42, _");
                break;
            case 2:
                System.out.println("DESAFÍO 2. El número oculto");
                System.out.println("Encuentra un entero que:");
                System.out.println(" - Sea mayor que 20 y menor que 100");
                System.out.println(" - Sea divisible entre 2");
                System.out.println(" - Al dividirlo entre 5 deje residuo 2");
                System.out.println(" - La suma de sus dígitos sea " + Validador.SUMA_DIGITOS);
                break;
            case 3:
                System.out.println("DESAFÍO 3. Problema de edades");
                System.out.println("El padre tiene el triple de la edad de su hijo.");
                System.out.println("Dentro de 12 años tendrá el doble. ¿Qué edades tienen hoy?");
                break;
            case 4:
                System.out.println("DESAFÍO 4. El tablero lógico");
                System.out.println("Número de tres cifras donde:");
                System.out.println(" - Centenas = el doble de las unidades");
                System.out.println(" - Decenas = unidades + 3");
                System.out.println(" - La suma de las tres cifras es 15");
                break;
            case 5:
                System.out.println("DESAFÍO 5. El problema de las monedas");
                System.out.println("20 monedas de $5 y de $10 suman $140.");
                System.out.println("¿Cuántas hay de cada denominación?");
                break;
        }
    }
    public static int[] pedirRespuesta(int n, Scanner sc) {
        int[] r = new int[2];
        if (n == 3) {
            r[0] = leerEntero(sc, "Edad del hijo: ");
            r[1] = leerEntero(sc, "Edad del padre: ");
        } else if (n == 5) {
            r[0] = leerEntero(sc, "Monedas de $5: ");
            r[1] = leerEntero(sc, "Monedas de $10: ");
        } else {
            r[0] = leerEntero(sc, "Tu respuesta: ");
        }
        return r;
    }
    public static int leerEntero(Scanner scanner, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            int numero = scanner.nextInt();
            scanner.nextLine();
            return numero;
        }
    }
}