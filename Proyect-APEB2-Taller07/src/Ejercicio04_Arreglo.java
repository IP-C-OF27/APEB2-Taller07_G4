/**
 * Ejercicio 04: Dado el arreglo; determinar cuantos elementos están arriba de 
 * la media aritmética y cuantos están por debajo de la medía aritmética.

int[] arreglo = {1, 10, 11, 12, 12, 13, 16, 2, 3, 4, 9, 10, 21};
<<<<<<< HEAD
 * @author Steven Chamba y Katherine Macas
=======
 * @author Steven Chamba, Katherin Macas 
>>>>>>> 8e6fd3b248011332586d0c9b08569bc16131f262
 * @version 1.0
 */
public class Ejercicio04_Arreglo {
    public static void main(String[] args) {
        int[] arreglo = {1, 10, 11, 12, 12, 13, 16, 2, 3, 4, 9, 10, 21};
        int suma = 0;
        double media;
        int arriba = 0;
        int abajo = 0;
        for (int i = 0; i < arreglo.length; i++) {
            suma = suma + arreglo[i];
        }
        media = (double) suma / arreglo.length;
        for (int i = 0; i < arreglo.length; i++) {
            if (arreglo[i] > media) {
                arriba++;
            }
            if (arreglo[i] < media) {
                abajo++;
            }
        }
        System.out.println("Suma: " + suma);
        System.out.println("Media aritmetica: " + media);
        System.out.println("Elementos arriba de la media: " + arriba);
        System.out.println("Elementos debajo de la media: " + abajo);
    }
} 






/***
 * EVIDENCIA DEL RUN:
 * Suma: 124
Media aritmetica: 9.538461538461538
Elementos arriba de la media: 8
Elementos debajo de la media: 5
BUILD SUCCESSFUL (total time: 0 seconds)
 */