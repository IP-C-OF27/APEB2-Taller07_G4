
import java.util.Scanner;
import java.util.Arrays;
/**
 * Ejercicio 03: "
Genera una aplicación que permita ingresar valores a un arreglo de cadenas. 
El arreglo almacena el número de elementos que el usuario lo disponga.
Se puede plantear el escenario que se ingresen nombres de marcas de vehículos.

Por ejemplo, si el usuario decide ingresar 5 marcas; el arreglo solo debe 
permitir ingresar ese número de elementos.

Considerar las siguientes excepciones, no se contabilizan dentro del número 
de elementos, marcas que empiecen con las letras A, C, T."
 * @author Steven Chamba, Katherine Macas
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
 * Deme el limite
3
Deme la marca:
Audi 
Deme la marca:
Toyota
Deme la marca:
Chevrolet
Deme la marca:
Nissan
Deme la marca:
Ford
Deme la marca:
Hyundai
Deme la marca:
mama
Deme la marca:
mama
MARCAS INGRESADAS: [Nissan, Ford, Hyundai]
BUILD SUCCESSFUL (total time: 1 minute 23 seconds)

 */