package Tema5;
import java.util.Scanner;
public class CajeroAutomatico {
    static Scanner scanner = new Scanner(System.in);
        public static void main(String[] args) {
            String nombre = pedirNombre();
            double saldo = pedirSaldo();
            double retiro = pedirRetiro();

            retirar(nombre, saldo, retiro);
        }

        public static String pedirNombre() {
            String n = "";
            System.out.println("Ingresa tu nombre: ");
            n = scanner.nextLine();
            return n;
        }
        public static double pedirSaldo() {
            double s = 0;
            System.out.println("Ingresa tu saldo disponible: ");
            s = scanner.nextDouble();
            return s;
        }
        public static double pedirRetiro() {
            double r = 0;
            System.out.println("Ingresa la cantidad que deseas retirar: ");
            r = scanner.nextDouble();
            return r;
        }
        public static void retirar(String nombre, double saldo, double retiro) {
            if (retiro > 0) {
                if (retiro <= saldo) {
                    if (retiro % 50 == 0) {
                        saldo = actualizarSaldo(saldo, retiro);
                        comprobante(nombre, retiro, saldo);
                    } else {
                        rechazo();
                    }
                } else {
                    rechazo();
                }
            } else {
                rechazo();
            }
        }
        public static double actualizarSaldo(double saldo, double retiro) {
            return saldo - retiro;
        }
        public static void comprobante(String nombre, double retiro, double saldo) {
            System.out.println("\nComprobante");
            System.out.println("Nombre: " + nombre);
            System.out.println("Cantidad retirada: " + retiro);
            System.out.println("Saldo restante: " + saldo);
        }
        public static void rechazo() {
            System.out.println("Retiro rechazado: la cantidad debe ser mayor que cero, " + "no superar el saldo y ser multiplo de 50");
        }
    }