package Tema5;

public class Validador {
    public static final int SUMA_DIGITOS = 7;
    public static int validarRespuesta(int desafio, int r1, int r2) {
        int correcto = 0;
        if (desafio == 1) {
            correcto = validarSecuencia(r1);
        } else if (desafio == 2) {
            correcto = validarNumeroOculto(r1);
        } else if (desafio == 3) {
            correcto = validarEdades(r1, r2);
        } else if (desafio == 4) {
            correcto = validarTablero(r1);
        } else if (desafio == 5) {
            correcto = validarMonedas(r1, r2);
        }
        return correcto;
    }
    public static int sumaDigitos(int n) {
        int suma = 0;
        while (n > 0) {
            suma = suma + n % 10;
            n = n / 10;
        }
        return suma;
    }
    public static int validarSecuencia(int n) {
        if (n == 56) {
            return 1;
        }
        return 0;
    }
    public static int validarNumeroOculto(int n) {
        if (n > 20 && n < 100 && n % 4 == 0 && n % 5 == 2 && sumaDigitos(n) == SUMA_DIGITOS) {
            return 1;
        }
        return 0;
    }
    public static int validarEdades(int hijo, int padre) {
        if (hijo > 0 && padre == 3 * hijo && padre + 12 == 2 * (hijo + 12)) {
            return 1;
        }
        return 0;
    }
    public static int validarTablero(int n) {
        if (n < 100 || n > 999) {
            return 0;
        }
        int centenas = n / 100;
        int decenas = (n / 10) % 10;
        int unidades = n % 10;
        if (centenas == 2 * unidades && decenas == unidades + 3 && centenas + decenas + unidades == 15) {
            return 1;
        }
        return 0;
    }

    public static int validarMonedas(int de5, int de10) {
        if (de5 >= 0 && de10 >= 0 && de5 + de10 == 20 && 5 * de5 + 10 * de10 == 140) {
            return 1;
        }
        return 0;
    }
}