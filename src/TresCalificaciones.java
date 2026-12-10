import java.util.InputMismatchException;
import java.util.Scanner;
public class TresCalificaciones {
    public static void main(String[] args){
    Scanner Scanner = new Scanner(System.in);
    double c1,c2,c3,promedio;
try{
    System.out.println(" Calificacion 1: ");
        c1 = Scanner.nextDouble();
    System.out.println(" Calificacion 2 : ");
     c2= Scanner.nextDouble();
    System.out.println(" Calificacion 3 : ");
     c3= Scanner.nextDouble();

    promedio = (c1+c2+c3)/3;

    System.out.println("El promedio es : " + promedio);

    } catch (InputMismatchException ie) {
    System.out.println("El valor tiene que ser numerico");
    }
}
}
