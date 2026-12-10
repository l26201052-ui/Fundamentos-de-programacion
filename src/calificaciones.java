import java.util.Scanner;

public class calificaciones {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int CALIFICACIONES = 70;

        System.out.println("Escribe tu nombre: ");
        String nombre = scanner.nextLine();

        System.out.println("Escribe tu calificacion: ");
        int calificacion = scanner.nextInt();

        if (calificacion >= CALIFICACIONES) {
            // Si calificacion <= 70 entonces....
            System.out.println(nombre + " Tiene " + calificacion + " Usted esta aprobado");
        } else {
            System.out.println(nombre + " Tiene " + calificacion + " Usted esta reprobado");
        }
        //fin algoritmo
    }
}
