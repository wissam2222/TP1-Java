package partie2;

import java.util.Scanner;

public class Ex7 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Lecture de la taille du tableau
        System.out.print("Entrer la taille du tableau : ");
        int N = sc.nextInt();

        if (N <= 0) {
            System.out.println("La taille doit être supérieure à 0.");
            
        }
        int[] tableau = new int[N];

        // Remplissage du tableau
        for (int i = 0; i < N; i++) {
            System.out.print("Element " + (i + 1) + " : ");
            tableau[i] = sc.nextInt();
        }

        // Recherche du maximum
        int max = tableau[0];
        for (int i = 1; i < N; i++) {
            if (tableau[i] > max) {
                max = tableau[i];
            }
        }

        // Affichage du maximum
        System.out.println("Le plus grand élément du tableau est : " + max);

        sc.close();
    }
}