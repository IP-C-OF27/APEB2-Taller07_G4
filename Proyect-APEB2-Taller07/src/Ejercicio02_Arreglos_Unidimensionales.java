
import java.util.Scanner;

/**
 * Ejercicio 02: Escriba un programa que permita presentar la siguiente serie:
1/2, 1/3, 2/5, 3/7, 5/11, 8/13, . . . fibonaccis / primos 
Construcción de programas usando arreglos unidimensionales
 * @author NombreAutor
 * @version 1.0
 */

public class Ejercicio02_Arreglos_Unidimensionales {
    public static boolean esPrimo(int numero) {
        if (numero < 2) {
            return false;
        }
        for (int divisor = 2; divisor * divisor <= numero; divisor++) {
            if (numero % divisor == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("¿Cuántos términos de la serie desea mostrar?: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Ingrese un número mayor que 0.");
            sc.close();
            return;
        }
        int[] fib = new int[n];
        int[] primos = new int[n];
        for (int i = 0; i < n; i++) {
            if (i == 0 || i == 1) {
                fib[i] = 1;
            } else {
                fib[i] = fib[i - 1] + fib[i - 2];
            }
        }
        int encontrados = 0;
        int candidato = 2;
        while (encontrados < n) {
            if (esPrimo(candidato)) {
                primos[encontrados] = candidato;
                encontrados++;
            }
            candidato++;
        }
        System.out.println("\nSerie Fibonacci / Primos:");
        for (int i = 0; i < n; i++) {
            System.out.print(fib[i] + "/" + primos[i]);
            if (i < n - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();

        sc.close();
    }
}
    





/***
 * EVIDENCIA DEL RUN:
 * Pegue aquí la evidencia de la ejecución del .java
 */