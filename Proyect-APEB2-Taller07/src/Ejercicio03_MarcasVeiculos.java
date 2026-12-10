
import java.util.Scanner;
import java.util.Arrays;
/**
 * Ejercicio 03: "Texto del enunciado del ejercicio/problema...."
 * @author Steven Chamba, Katherin Macas
 * @version 1.0
 */

public class Ejercicio03_MarcasVeiculos {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        //sintaxis;
        //
        //tipoArreglo nombArr[] = new tipoArreglo[cantidadValores];
        int cont =0, lim;
        System.out.println("Deme el limite");
        lim = tcl.nextInt();
        String marcas[] = new String[lim];
        String marca;
        while (cont < lim) {
            while (true){
                System.out.println("Deme la marca:");
                marca = tcl.next();
                if(marca.charAt(0)!= 'A'&& marca.charAt(0) != 'C' &&
                        marca.charAt(0) != 'T'){
                    break;
                }
            }
            marcas[cont] = marca;
            cont++;
        }
        System.out.println("MARCAS INGRESADAS: " + Arrays.toString(marcas));
    }
 
}

/***
 * EVIDENCIA DEL RUN:
 * Pegue aquí la evidencia de la ejecución del .java
 */