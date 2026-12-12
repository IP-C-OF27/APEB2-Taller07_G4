/**
 * Ejercicio 04: Dado el arreglo; determinar cuantos elementos están arriba de 
 * la media aritmética y cuantos están por debajo de la medía aritmética.

int[] arreglo = {1, 10, 11, 12, 12, 13, 16, 2, 3, 4, 9, 10, 21};
 * @author Steven Chamba y Katherine Macas
 * @version 1.0
 */
public class Ejercicio04_Arreglo {
    public static void main(String[] args) {
        int[] arreglo = {1, 10, 11, 12, 12, 13, 16, 2, 3, 4, 9, 10, 21};
        int suma = 0;
        for (int i = 0; i < arreglo.length; i++) {
            suma += arreglo[i];
        }
        double media = (double) suma / arreglo.length;
        int arriba = 0;
        int debajo = 0;
        for (int i = 0; i < arreglo.length; i++) {
            if (arreglo[i] > media) {
                arriba++;
            } else if (arreglo[i] < media) {
                debajo++;
            }
        }
        System.out.println("Suma total: " + suma);
        System.out.println("Media aritmética: " + media);
        System.out.println("Elementos arriba de la media: " + arriba);
        System.out.println("Elementos por debajo de la media: " + debajo);
    }
}
    
    






/***
 * EVIDENCIA DEL RUN:
 * Pegue aquí la evidencia de la ejecución del .java
 */