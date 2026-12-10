package tema3;
/*
*INSTITUTO TECNOLOGICO DE PACHUCA
* Valeria Cruz Martinez 26201052
* 2026-10-14
* programa que evalua en una serie de numeros si es par o impar
 */

import java.util.Scanner;
public class ParImparWhile {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int res = 0;
        do {
            int n, contador = 1;
            System.out.println("Ingrese un número: ");
            n = scanner.nextInt();

            while (contador <= n) {
                if (contador % 2 == 0) {//¿residuo de cero al dividir entre 2?
                    System.out.println("El numero: " + contador + " es par ");
                } else {
                    System.out.println("El numero: " + contador + " es impar");
                }
                contador++; //contador = contador + 1}
            }
            System.out.println(" ¿Desea ingresar otro numero? 1) Si , 2) No");
            res = scanner.nextInt();
        } while (res == 1);
    }
}

