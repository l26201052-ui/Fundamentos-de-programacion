package Tema5;

public class Metodos {

    static int CONSTANTE = 10;
    static int acomulador = 0;

    public static void main(String[] args) {

        System.out.println("Hola Mundo");
        float a = 5.0f;
        float b = 10.5f;
        suma();
        resta();
        float c = a + b + CONSTANTE;
        acomulador += c;
        System.out.println("c = " + c);
        resta();
        resta();
        resta();
        System.out.println(acomulador);
    }

    public static void suma() {
        float a = 6.0f;
        float b = 15.0f;
        System.out.println("Resultado = " + (a + b + CONSTANTE));
        acomulador += (a + b + CONSTANTE);
    }

    public static void resta() {
        float a = 6.0f;
        float b = 15.0f;
        System.out.println("Resultado = " + (a + b + CONSTANTE));
        acomulador += (a - b + CONSTANTE);
    }
}
