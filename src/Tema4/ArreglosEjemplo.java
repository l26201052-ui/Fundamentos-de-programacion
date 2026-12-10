package Tema4;

/*

un arreglo es una estructura
 */

public class ArreglosEjemplo {
    public static void main(String[] args) {
        int[] calificaciones = new int[5];// arreglo de variables
        int[] numeros = {10,20,30,40,50};// arreglo de constantes

        System.out.println(numeros[0]);
        System.out.println(numeros[2]);

        numeros[1] = 100;
        System.out.println(numeros[1]);
        System.out.println(numeros[4]);

        System.out.println("Recorrido de arreglo con for");
        for (int i = 0; i < numeros.length; i++){
            System.out.println(numeros[i]);
        }
        System.out.println("Recorrido de arreglo con foreach");
        for (int numero: numeros){ //variable del mismo tipo de nuestro arreglo : nuestro arreglo
            System.out.println(numero);
        }
        System.out.println("Suma en un arreglo");
        int suma = 0;
        for(int i = 0; 1 < numeros.length; i++){
            suma += numeros[i]; //suma = suma + numeros[i];
        }
        System.out.println(suma);
    }
}
