import java.util.Scanner;
public class ClasificacionEquipaje {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        final int PESO_MAXIMO = 30;
        final int CARGO_LIGERO = 150;
        final int CARGO_MEDIO = 300;
        final int CARGO_PESADO = 500;

        System.out.print("Nombre del pasajero: ");
        String nombre = scanner.nextLine();

        System.out.print("Peso de su equipaje: ");
        int peso = scanner.nextInt();

        if (peso <= 15) {
            System.out.println(nombre + " - Sin cargo adicional");
        } else if (peso <= 20) {
            System.out.println(nombre + " - Cargo de $" + CARGO_LIGERO);
        } else if (peso <= 30) {
            System.out.println(nombre + " - Cargo de $" + CARGO_MEDIO);
        } else {
            System.out.println(nombre + " - El equipaje ha excedido el peso permitido. Cargo de $" + CARGO_PESADO);
        }
    }
}