package partie3;

import java.util.Scanner;

public class Ex10 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Définition de la taille de la matrice (exemple 3x3)
        int lignes = 3;
        int colonnes = 3;

        int[][] matrice = new int[lignes][colonnes];

        // Lecture des éléments de la matrice
        System.out.println("Entrer les éléments de la matrice 3x3 :");

        for (int i = 0; i < lignes; i++) {
            for (int j = 0; j < colonnes; j++) {
                System.out.print("Element [" + i + "][" + j + "] : ");
                matrice[i][j] = sc.nextInt();
            }
        }

        // Création de la matrice transposée
        int[][] transposée = new int[colonnes][lignes];

        for (int i = 0; i < lignes; i++) {
            for (int j = 0; j < colonnes; j++) {
                transposée[j][i] = matrice[i][j];
            }
        }

        // Affichage de la matrice transposée
        System.out.println("La matrice transposée est :");
        for (int i = 0; i < colonnes; i++) {
            for (int j = 0; j < lignes; j++) {
                System.out.print(transposée[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}