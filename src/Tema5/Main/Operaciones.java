package Tema5.Main;

public class Operaciones {
    public static double calcularSubtotal(double precio, int cantidad){
        return precio * cantidad;
    }
    public static double calcularDescuento(double subtotal){
        return subtotal * 0.15;
    }
    public static double calcularIVA(double base){
        return base * 0.16;
    }
    public static double calcularTotal(double base, double iva){
        return base + iva;
    }
}
