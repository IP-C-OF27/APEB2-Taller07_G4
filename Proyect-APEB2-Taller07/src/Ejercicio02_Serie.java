
import java.util.Scanner;

/**
 * Ejercicio 02: Escriba un programa que permita presentar la siguiente serie:
1/2, 1/3, 2/5, 3/7, 5/11, 8/13, . . . fibonaccis / primos 
Construcción de programas usando arreglos unidimensionales
 * @author NombreAutor
 * @version 1.0
 */

public class Ejercicio02_Serie {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int lim, fib, cont;
        int num1 = 0, num2 = 1;
        int primo = 2;
        System.out.println("Ingrese el limite de la serie: ");
        lim = tcl.nextInt();
        System.out.println("Serie Fibonacci / Primos:");
        for (int i = 1; i <= lim; i++) {
            fib = num1 + num2;
            num2 = num1;
            num1 = fib;
            cont = 0;
            while (cont == 0) {
                cont = 1;
                for (int j = 2; j < primo; j++) {
                    if (primo % j == 0) {
                        cont = 0;
                    }
                }
                if (cont == 0) {
                    primo++;
                }
            }
            System.out.print(fib + "/" + primo);
            if (i < lim) {
                System.out.print(", ");
            }
            primo++;
        }
        System.out.println("");
    }
}
    
/***
 * EVIDENCIA DEL RUN:
 * Ingrese el limite de la serie: 
6
Serie Fibonacci / Primos:
1/2, 1/3, 2/5, 3/7, 5/11, 8/13
BUILD SUCCESSFUL (total time: 3 seconds)

 */