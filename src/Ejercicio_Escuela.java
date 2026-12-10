import java.util.Scanner;

public class Ejercicio_Escuela {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Edad: ");
        String edad = sc.nextLine();

        System.out.print("Carrera: ");
        String carrera = sc.nextLine();

        System.out.print("Semestre: ");
        String semestre = sc.nextLine();

        System.out.print("Promedio: ");
        String promedio = sc.nextLine();

        System.out.println("\n--- Datos del alumno ---");
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Carrera: " + carrera);
        System.out.println("Semestre: " + semestre);
        System.out.println("Promedio: " + promedio);
    }
}