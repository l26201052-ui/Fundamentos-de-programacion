import java.util.Scanner;
public class Cafeteria {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            int cantidadClientes = 0;
            int suma = 0;
            int satisfechos = 0;
            int insatisfechos = 0;
            int maxCalificacion = 0;

            while (cantidadClientes <= 0) {
                System.out.print("Cantidad de clientes: ");
                cantidadClientes = scanner.nextInt();
                if (cantidadClientes <= 0) {
                    System.out.println("Debe ser mayor que cero.");
                }
            }

            for (int i = 1; i <= cantidadClientes; i++) {
                int calif = 0;
                System.out.print("Cliente " + i + " - Calificacion (1-10): ");
                calif = scanner.nextInt();

                while (calif < 1 || calif > 10) {
                    System.out.print("Fuera de rango. Ingresa de nuevo (1-10): ");
                    calif = scanner.nextInt();
                }

                suma += calif;

                if (calif >= 7) {
                    satisfechos++;
                } else {
                    insatisfechos++;
                }

                if (calif > maxCalificacion) {
                    maxCalificacion = calif;
                }
            }

            double promedio = (double) suma / cantidadClientes;

            String evaluacion;
            if (promedio >= 8) {
                evaluacion = "Excelente servicio";
            } else if (promedio >= 6) {
                evaluacion = "Servicio aceptable";
            } else {
                evaluacion = "Se requiere mejorar el servicio";
            }

            System.out.println("\n REPORTE ");
            System.out.println("Clientes encuestados: " + cantidadClientes);
            System.out.println("Suma de calificaciones: " + suma);
            System.out.println("Promedio general: " + promedio);
            System.out.println("Satisfechos: " + satisfechos);
            System.out.println("Insatisfechos: " + insatisfechos);
            System.out.println("Calificacion mas alta: " + maxCalificacion);
            System.out.println("Evaluacion: " + evaluacion);

            scanner.close();
        }
    }