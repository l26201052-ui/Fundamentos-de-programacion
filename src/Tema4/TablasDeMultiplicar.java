package Tema4;
import java.util.Scanner;

public class TablasDeMultiplicar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        for (int i = 1; i <= 10; i++) {
            System.out.println("--- Tabla del " + i + " ---");
            for (int j = 1; j <= 10; j++) {
                System.out.println(i + " * " + j + " = " + (i * j));
            } // fin for j
            System.out.println(); // salto de linea entre tablas
        } // fin for i
    }
}
