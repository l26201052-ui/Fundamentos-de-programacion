
package RutaTec;
import java.util.Scanner;
public class Entrada {
    static final Scanner sc = new Scanner(System.in);
    static int leerEntero(String msg, int min, int max) {
        while (true) {
            System.out.print(msg);
            try {
                int n = Integer.parseInt(sc.nextLine().trim());
                if (n >= min && n <= max) return n;
            } catch (NumberFormatException e) { }
            System.out.println("Valor invalido. Debe ser de " + min + " a " + max + ".");
        }
    }
    static double leerPositivo(String msg) {
        while (true) {
            System.out.print(msg);
            try {
                double d = Double.parseDouble(sc.nextLine().trim());
                if (Double.isFinite(d) && d > 0) return d;
            } catch (NumberFormatException e) { }
            System.out.println("Debe ser un numero mayor a 0.");
        }
    }
    static String leerTexto(String msg) {
        String t;
        do {
            System.out.print(msg);
            t = sc.nextLine().trim().replace("|", "");
            if (t.isEmpty()) System.out.println("No puede quedar vacio.");
        } while (t.isEmpty());
        return t;
    }
    static boolean confirmar(String mensaje) {
        while (true) {
            System.out.print(mensaje + " (S/N): ");
            String respuesta = sc.nextLine().trim();
            if (respuesta.equalsIgnoreCase("s")) return true;
            if (respuesta.equalsIgnoreCase("n")) return false;
            System.out.println("Respuesta invalida. Escribe S o N.");
        }
    }
    static int elegirZona() {
        for (int i = 0; i < Datos.ZONAS.length; i++) System.out.println("  " + (i + 1) + ". " + Datos.ZONAS[i]);
        return leerEntero("Zona: ", 1, Datos.ZONAS.length) - 1;
    }
    static Usuario.Rol elegirRol() {
        System.out.println("1. Conductor");
        System.out.println("2. Pasajero");
        return leerEntero("Tipo de cuenta: ", 1, 2) == 1
                ? Usuario.Rol.CONDUCTOR : Usuario.Rol.PASAJERO;
    }
    static Usuario pedirUsuario() {
        Usuario u = Datos.buscarUsuario(leerTexto("Numero de control: "));
        if (u == null) System.out.println("No existe una cuenta con ese numero de control.");
        return u;
    }
}
