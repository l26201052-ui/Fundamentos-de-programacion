package Tema4;
import java.util.Scanner;
public class SistemaCalificaciones {
    public static void main(String[] args){
      Scanner scanner = new Scanner(System.in);
        System.out.print("Cuantos estudiantes hay en el grupo? ");
        int n = scanner.nextInt();
        double[] calificaciones = new double[n];
        double suma = 0;
        double mayor = 0;
        double menor = 100;
        int aprobados = 0;
        int reprobados = 0;

        for (int i = 0; i < n; i++) {
            double calif;
            do {
                System.out.print("Ingresa la calificacion del estudiante " + (i + 1) + " (0-100): ");
                calif = scanner.nextInt();
                if (calif < 0 || calif > 100) {
                    System.out.println("ERROR. Debe estar entre 0 y 100.");
                }
            } while (calif < 0 || calif > 100);
            calificaciones[i] = calif;
            suma = suma + calif;
            if (calif > mayor) {
                mayor = calif;
            }
            if (calif < menor) {
                menor = calif;
            }
            if (calif >= 70) {
                aprobados++;
            } else {
                reprobados++;
            }
        }
        double promedio = suma / n;
        double porcentajeAprobacion = (aprobados * 100.0) / n;
        // Resultados
        System.out.println("\n Calificaciones ingresadas  ");
        for (int i = 0; i < n; i++) {
            System.out.println("Estudiante " + (i + 1) + ": " + calificaciones[i]);
        }
        System.out.println("\n Resultados ");
        System.out.println("Promedio general: " + promedio);
        System.out.println("Calificacion mas alta: " + mayor);
        System.out.println("Calificacion mas baja: " + menor);
        System.out.println("Aprobados: " + aprobados);
        System.out.println("Reprobados: " + reprobados);
        System.out.println("Porcentaje de aprobacion: " + porcentajeAprobacion + "%");

    }
}
