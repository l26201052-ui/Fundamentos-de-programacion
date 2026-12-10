package Tema5;
import java.util.Scanner;
//DO - WHILE
public class MetodosRetornos {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int op;
        do {
            System.out.println("\n Selecciona una opcion \n 1) Cuadrado \n 2) Triangulo" + "\n 3) Circulo \n 4) Rectangulo \n 5) Salir");
            op = scanner.nextInt();
            switch (op) {
                case 1:
                    System.out.println("Area = " + cuadrado());
                    break;
                case 2:
                    System.out.println("Area = " + triangulo());
                    break;
                case 3:
                    System.out.println("Area = " + circulo());
                    break;
                case 4:
                    System.out.println("Area = " + rectangulo());
                    break;
                case 5:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opcion no valida");
                    break;
            }
        } while (op != 5);
    }

    public static double cuadrado() { // metodo que retorna valor
        double l = 0;
        System.out.println("Ingresa el valor de un lado: ");
        l = scanner.nextDouble();
        return (l * l);
    }

    public static double triangulo() {
        double b = 0;
        System.out.println("Ingresa el valor de la base: ");
        b = scanner.nextDouble();
        double h = 0;
        System.out.println("Ingresa el valor de la altura: ");
        h = scanner.nextDouble();
        return (b * h) / 2;
    }

    public static double circulo() {
        double r = 0;
        System.out.println("Ingresa el valor del radio: ");
        r = scanner.nextDouble();
        return Math.PI * r * r;
    }

    public static double rectangulo() {
        double b = 0;
        System.out.println("Ingresa el valor de la base: ");
        b = scanner.nextDouble();
        double h = 0;
        System.out.println("Ingresa el valor de la altura: ");
        h = scanner.nextDouble();
        return b * h;
    }
}

