/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paquete1;

import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author reroes
 */
public class Ejemplo044 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);
        // Declarar y generar arreglos en Java

        // arreglo de tipo entero
        int[] arreglo1 = new int[5];
        int suma = 0;
        double promedio;
        String acumulador = "";
        // System.out.println(arreglo1.length);
        // arreglo1[2] = 1000;
        
        int valor;
        for (int i = 0; i < arreglo1.length; i++) {
            System.out.printf("Ingrese el valor para la posicion %d\n", i);
            valor = entrada.nextInt();
            if (valor>=18 && valor <= 60) {
                arreglo1[i] = valor;
            }else {
                arreglo1[i] = 17;
            }
            
        }
        for (int i = 0; i < arreglo1.length; i++) {
            suma = suma + arreglo1[i];
            acumulador = String.format("%sSubíndice o Índice %d, "
                    + "con valor %d\n",
                    acumulador, i, arreglo1[i]);
        }
        promedio = (double) suma / arreglo1.length;
        acumulador = String.format("%sLa suma total es: %d\n"
                + "El promedio es: %.2f",
                acumulador, suma, promedio);
        System.out.printf("%s\n",
                acumulador);

    }

}
