import java.util.Scanner;

public class clasificar_calificacion {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa tu calificacion (0-100): ");
        int calificacion = scanner.nextInt();
        String resultado;

        if (calificacion >= 90 && calificacion <= 100) {
            resultado = "Excelente";
        } else if (calificacion >= 80 && calificacion <= 89) {
            resultado = "Muy bien";
        } else if (calificacion >= 70 && calificacion <= 79) {
            resultado = "Bien";
        } else if (calificacion >= 60 && calificacion <= 69) {
            resultado = "Suficiente";
        } else if (calificacion >= 0 && calificacion <= 59) {
            resultado = "Reprobado";
        } else {
            resultado = "Calificacion no valida";
        }

        System.out.println("Tu resultado es: " + resultado);
    }
}