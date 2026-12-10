package Tema5.operaciones;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a, b;
        System.out.println("Ingrese el valor para a");
        a = scanner.nextInt();
        System.out.println("Ingrese el valor para b");
        b = scanner.nextInt();
        System.out.println("Suma -> " + operaciones.suma(a,b));
        System.out.println("Resta -> " + operaciones.resta(a,b));
        System.out.println("Multiplicar -> " + operaciones.multipicacion(a,b));
        System.out.println("Dividir -> " + operaciones.division(a,b));
    }
}
