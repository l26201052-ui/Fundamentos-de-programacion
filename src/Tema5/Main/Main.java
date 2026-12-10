package Tema5.Main;
import java.util.Scanner;
public class Main {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Nombre del producto: ");
            String producto = scanner.nextLine();
            System.out.print("Precio unitario: ");
            double precio = scanner.nextDouble();
            System.out.print("Cantidad: ");
            int cantidad = scanner.nextInt();

            double subtotal = Operaciones.calcularSubtotal(precio, cantidad);
            double descuento = Operaciones.calcularDescuento(subtotal);
            double conDescuento = subtotal - descuento;
            double iva = Operaciones.calcularIVA(conDescuento);
            double total = Operaciones.calcularTotal(conDescuento, iva);

            System.out.println("\n TICKET DE LA COMPRA ");
            System.out.println("Subtotal: $" + subtotal);
            System.out.println("Descuento (15%): -$" + descuento);
            System.out.println("Subtotal con descuento: $" + conDescuento);
            System.out.println("IVA (16%): $" + iva);
            System.out.println("Total a pagar: $" + total);
        }
    }