package partie2;

import java.util.Scanner;

public class Ex5 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Lecture de la taille du tableau
        System.out.print("Entrer la taille du tableau : ");
        int N = sc.nextInt();

        // Création du tableau
        int[] tableau = new int[N];

        // Remplissage du tableau
        for (int i = 0; i < N; i++) {
            System.out.print("Element " + (i + 1) + " : ");
            tableau[i] = sc.nextInt();
        }

        // Affichage des éléments
        System.out.println("Les éléments du tableau sont :");
        for (int i = 0; i < N; i++) {
            System.out.print(tableau[i] + " ");
        }

        sc.close();
    }
}