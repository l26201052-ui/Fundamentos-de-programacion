package Tema4;

public class ArreglosBiodimensionales {
    public static void main(String[] args) {
        int[] edades = new int [5];
        int[] edades2 = {1,2,3,4,5};
        String[] nombres = {"Valeria", "Ximena","Juan"};
        float[] decimalers = {1.1f,2.2f,4.5f};
        System.out.println(nombres[0]);

        int[][] numeros;
        int[][] numeros2 = new int[3][4];
        int[][] numeros3 = {
                {1,2,3}, //y=0
                {4,5,6}, //y=1
                {7,8,9}, //=2
        };
        System.out.println(numeros3[0][0]);
        System.out.println(numeros3[1][1]);

    }
}
