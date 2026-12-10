package Tema5.areas;
import Tema5.Areas.areas;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int op;

        System.out.println("Selecciona una opcion \n 1) Cuadrado \n 2) Triangulo");
        op = scanner.nextInt();

        areas.menu(op);
    }
}
