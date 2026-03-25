package partie3;

import java.util.Scanner;

public class Ex9 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] matrice = new int[3][3];

        // Lecture des éléments de la matrice
        System.out.println("Entrer les éléments de la matrice 3x3 :");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("Element [" + i + "][" + j + "] : ");
                matrice[i][j] = sc.nextInt();
            }
        }

        // Calcul de la somme
        int somme = 0;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                somme += matrice[i][j];
            }
        }

        System.out.println("La somme de tous les éléments de la matrice est : " + somme);

        sc.close();
    }
}
