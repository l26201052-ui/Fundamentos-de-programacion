import java.util.Scanner;

public class Calculo_salario {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int HORA_MINIMA = 40;

        System.out.println("Escribe su nombre completo: ");
        String nombre = scanner.nextLine();

        System.out.println("Escriba horas trabajadas: ");
        int hora = scanner.nextInt();

        System.out.println("Escriba su pago por hora: $");
        double pago1 = scanner.nextDouble();

        double hora_extra = 0;
        double pago2 = 0;
        double pago_Doble = 0;

        if (hora <= HORA_MINIMA) {
            pago2 = hora * pago1;
            System.out.println("Su pago es de manera normal");
        } else {
            hora_extra = hora - HORA_MINIMA;
            pago2 = HORA_MINIMA * pago1;
            pago_Doble = hora_extra * (pago1 * 2);
        }

        double pagoTotal = pago2 + pago_Doble;

        if (hora > HORA_MINIMA) {
            System.out.println("Ha trabajado horas extras: " + hora_extra);
        }

        System.out.println(nombre + ", su pago es de: $" + pagoTotal);
    }
}