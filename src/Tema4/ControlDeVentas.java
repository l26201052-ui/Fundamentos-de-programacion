package Tema4;
import java.util.Scanner;

public class ControlDeVentas {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);

        int sucursales = 3;
        int dias = 5;
        double[][] ventas = new double[sucursales][dias];
        for (int i = 0; i < ventas.length; i++) {
            System.out.println("\n Sucursal " + (i + 1));
            for (int j = 0; j < ventas[i].length; j++) {
                System.out.print("Ventas del día " + (j + 1) + ": $");
                ventas[i][j] = entrada.nextDouble();
            }
        }
        System.out.println("\nTABLA DE VENTAS");
        System.out.print("Sucursal");
        for (int j = 0; j < dias; j++) {
            System.out.print("\tDía " + (j + 1));
        }
        System.out.println();
        for (int i = 0; i < ventas.length; i++) {
            System.out.print("Sucursal " + (i + 1));
            for (int j = 0; j < ventas[i].length; j++) {
                System.out.print("\t" + ventas[i][j]);
            }
            System.out.println();
        }
        double[] totalesSucursal = new double[sucursales];
        double totalEmpresa = 0;
        System.out.println("\nTOTAL POR SUCURSAL");
        for (int i = 0; i < ventas.length; i++) {
            for (int j = 0; j < ventas[i].length; j++) {
                totalesSucursal[i] += ventas[i][j];
            }
            totalEmpresa += totalesSucursal[i];
            System.out.println("Sucursal " + (i + 1) + ": $" + totalesSucursal[i]);
        }
        System.out.println("\nVENTAS TOTALES DE LA EMPRESA: $" + totalEmpresa);
        int mejor = 0;
        for (int i = 1; i < totalesSucursal.length; i++) {
            if (totalesSucursal[i] > totalesSucursal[mejor]) {
                mejor = i;
            }
        }
        System.out.println("SUCURSAL CON MAYORES VENTAS: Sucursal " + (mejor + 1)
                + " ($" + totalesSucursal[mejor] + ")");
        System.out.println("\nPROMEDIO DE VENTAS POR DÍA");
        for (int j = 0; j < dias; j++) {
            double totalDia = 0;
            for (int i = 0; i < sucursales; i++) {
                totalDia += ventas[i][j];
            }
            System.out.println("Día " + (j + 1) + ": total $" + totalDia + " | promedio por sucursal $" + (totalDia / sucursales));
        }
        System.out.println("Promedio diario de la empresa: $" + (totalEmpresa / dias));
    }
}
