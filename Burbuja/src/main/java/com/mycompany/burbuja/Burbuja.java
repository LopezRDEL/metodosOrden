
package com.mycompany.burbuja;

/**
 *
 * @author DiegoEstebanLopezRic
 */
public class Burbuja {

    public static void main(String[] args) {
        int[] goles = {2,2,4,7,1,3,5,7};
        int temporal;

        System.out.println("Goles iniciales:");
        for (int i = 0; i < goles.length; i++) {
            System.out.print(", " + goles[i]);
        }

        System.out.println("\n Ordenando..");
        for (int i = goles.length - 1; i > 0; i--) {
            for (int j = 0; j < i; j++) {
                if (goles[j] > goles[j + 1]) {
                    temporal = goles[j];
                    goles[j] = goles[j + 1];
                    goles[j + 1] = temporal;
                }
            }
        }

        System.out.println("Goles Ordenados (burbuja):");
        for (int i = 0; i < goles.length; i++) {
            System.out.print(" " + goles[i]);
        }

        System.out.println("");
    }
    
    public static void insercion(){
        int[] goles = {2, 2, 4, 7, 1, 3, 5, 7};
        int p, j;
        int aux;

        System.out.println("Goles iniciales:");
        for (int i = 0; i < goles.length; i++) {
            System.out.print(", " + goles[i]);
        }

        System.out.println("\n Ordenando..");
        for (p = 1; p < goles.length; p++) {
            aux = goles[p];
            j = p - 1;

            while ((j >= 0) && (aux < goles[j])) {
                goles[j + 1] = goles[j];
                j--;
            }

            goles[j + 1] = aux;
        }

        System.out.println("Goles Ordenados (inserción):");
        for (int i = 0; i < goles.length; i++) {
            System.out.print(", " + goles[i]);
        }
       }
     public static void seleccion(){
         int[] goles = {2, 2, 4, 7, 1, 3, 5, 7};
        int i, j, menor, pos, tmp;

        System.out.println("Goles iniciales:");

        for (i = 0; i < goles.length; i++) {
            System.out.print(", " + goles[i]);
        }

        System.out.println("\n Ordenando..");

        for (i = 0; i < goles.length - 1; i++) {
            menor = goles[i];
            pos = i;

            for (j = i + 1; j < goles.length; j++) {
                if (goles[j] < menor) {
                    menor = goles[j];
                    pos = j;
                }
            }

            if (pos != i) {
                tmp = goles[i];
                goles[i] = goles[pos];
                goles[pos] = tmp;
            }
        }

        System.out.println("Goles Ordenados (selección):");

        for (i = 0; i < goles.length; i++) {
            System.out.print(", " + goles[i]);
        }

        System.out.println("");
    
      }
    }
    

