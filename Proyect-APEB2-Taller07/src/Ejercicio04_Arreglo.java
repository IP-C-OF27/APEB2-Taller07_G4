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
        // 1. Sumar todos los elementos del arreglo
        int suma = 0;
        for (int i = 0; i < arreglo.length; i++) {
            suma = suma + arreglo[i];
        }
        // 2. Calcular la media aritmética (usamos double para no perder decimales)
        double media = (double) suma / arreglo.length;
        // 3. Contar cuántos están arriba y cuántos por debajo de la media
        int arribaDeLaMedia = 0;
        int debajoDeLaMedia = 0;
        for (int i = 0; i < arreglo.length; i++) {
            if (arreglo[i] > media) {
                arribaDeLaMedia++;
            } else if (arreglo[i] < media) {
                debajoDeLaMedia++;
            }
        }
        System.out.println("Suma total: " + suma);
        System.out.println("Cantidad de elementos: " + arreglo.length);
        System.out.println("Media aritmética: " + media);
        System.out.println("Elementos arriba de la media: " + arribaDeLaMedia);
        System.out.println("Elementos por debajo de la media: " + debajoDeLaMedia);
    }
} 






/***
 * EVIDENCIA DEL RUN:
 * Pegue aquí la evidencia de la ejecución del .java
 */