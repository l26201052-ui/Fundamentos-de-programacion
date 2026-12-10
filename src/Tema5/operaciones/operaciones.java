package Tema5.operaciones;
import java.util.Scanner;
public class operaciones {
        public static int suma(int a,int b){
            return (a + b);
        }
        public static int resta(int a,int b){
            return (a - b);
        }
        public static int multipicacion(int a,int b){
            return (a * b);
        }
        public static int division(int a,int b){
            return b != 0 ? (a / b):null;
        }
    }