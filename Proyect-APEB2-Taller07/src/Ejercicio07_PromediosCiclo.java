/**
 Ejercicio 07: "El primer ciclo paralelo C, cuenta con 24 estudiantes,
 de los cuales al finalizar el ciclo, la Dirección de la carrera de 
 Computación a solicitado las siguientes estadísticas en función a los 
 promedios obtenidos del ciclo por estudiantes (use 1 arreglo, no matrices,
 y para el promedio por estudiante, no ingrese el valor, si se debe autogenerar).

Promedio del ciclo, del paralelo C.
Listado de estudiantes con su nota por encima del promedio.
Listado de estudiantes con su nota por debajo del promedio.
Estudiante con la mejor calificación.
Estudiante con la calificación mas baja."
 * @author Steven Chamba y Katherine Macas
 * @version 1.0
 */

public class Ejercicio07_PromediosCiclo {
    public static void main(String[] args) {
        double[] promedios = new double[24];
        double suma = 0, promedioCiclo, mayor = 0, menor = 10;
        int posMayor = 0, posMenor = 0;
        for (int i = 0; i < promedios.length; i++) {
            promedios[i] = Math.random() * 10;
            suma = suma + promedios[i];
        }
        promedioCiclo = suma / promedios.length;
        for (int i = 0; i < promedios.length; i++) {
            if (promedios[i] > mayor) {
                mayor = promedios[i];
                posMayor = i;
            }
            if (promedios[i] < menor) {
                menor = promedios[i];
                posMenor = i;
            }
        }
        System.out.printf("PROMEDIO DEL PARALELO C: %.2f%n", promedioCiclo);
        System.out.println("\nESTUDIANTES POR ENCIMA DEL PROMEDIO");
        for (int i = 0; i < promedios.length; i++) {
            if (promedios[i] > promedioCiclo) {
                System.out.printf("Estudiante %d: %.2f%n", i + 1, promedios[i]);
            }
        }
        System.out.println("\nESTUDIANTES POR DEBAJO DEL PROMEDIO");
        for (int i = 0; i < promedios.length; i++) {
            if (promedios[i] < promedioCiclo) {
                System.out.printf("Estudiante %d: %.2f%n", i + 1, promedios[i]);
            }
        }
        System.out.println("\nMEJOR CALIFICACION");
        System.out.printf("Estudiante %d: %.2f%n", posMayor + 1, mayor);
        System.out.println("\nCALIFICACION MAS BAJA");
        System.out.printf("Estudiante %d: %.2f%n",
                posMenor + 1, menor);
    }
}

/***
 * EVIDENCIA DEL RUN:
 * PROMEDIO DEL PARALELO C: 5,24

ESTUDIANTES POR ENCIMA DEL PROMEDIO
Estudiante 1: 6,03
Estudiante 2: 5,97
Estudiante 5: 7,64
Estudiante 6: 6,25
Estudiante 7: 8,04
Estudiante 8: 8,24
Estudiante 9: 6,00
Estudiante 10: 9,24
Estudiante 11: 5,38
Estudiante 17: 6,74
Estudiante 18: 5,86
Estudiante 19: 5,97
Estudiante 20: 8,27
Estudiante 22: 5,51
Estudiante 24: 7,29

ESTUDIANTES POR DEBAJO DEL PROMEDIO
Estudiante 3: 2,27
Estudiante 4: 2,93
Estudiante 12: 2,27
Estudiante 13: 0,79
Estudiante 14: 3,85
Estudiante 15: 1,10
Estudiante 16: 4,67
Estudiante 21: 1,22
Estudiante 23: 4,17

MEJOR CALIFICACION
Estudiante 10: 9,24

CALIFICACION MAS BAJA
Estudiante 13: 0,79
BUILD SUCCESSFUL (total time: 0 seconds)
 */