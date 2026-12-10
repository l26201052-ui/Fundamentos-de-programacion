package Tema5.Areas;
import java.util.Scanner;

public class areas {
    static Scanner scanner = new Scanner(System.in);

    public static void menu(int op) {
        switch (op) {
            case 1:
                System.out.println("El area del cuadrado es: " + Cuadrado());
                break;
            case 2:
                System.out.println("El area del triangulo es: " + Triangulo());
                break;
            default:
                System.out.println("Opcion no valida");
                break;
        }
    }

    public static int Cuadrado() {
        int l;
        System.out.println("Ingrese el valor de un lado: ");
        l = scanner.nextInt();
        return l * l;
    }

    public static double Triangulo() {
        double b, h;
        System.out.println("Ingresa el valor de la base: ");
        b = scanner.nextDouble();
        System.out.println("Ingresa el valor de la altura: ");
        h = scanner.nextDouble();
        return (b * h) / 2;
    }
}