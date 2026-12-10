package Tema4;
import java.util.Scanner;

public class CapturaMatriz {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int[][] numeros = new int[2][3];

        for (int i = 0; i < numeros.length ; i++){
            for (int j = 0; j <numeros[i].length ; j++){
                System.out.println(" Ingresa el valor de la fila " + i + " y columna " + j);
                numeros[i][j] = entrada.nextInt();
            }
        }
        System.out.println(" Mostrar contenido de la matriz ");
        for (int i = 0; i < numeros.length; i++){
            for (int j = 0; j <numeros[i].length; j++){
                System.out.println(numeros[i][j] + "\t");
            }
            System.out.println();
        }

    }
}
