package partie4;

import java.util.Scanner;

public class Ex13 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Lecture de la chaîne
        System.out.print("Entrer une chaîne de caractères : ");
        String texte = sc.nextLine();

        // Méthode 1 : avec une boucle
        String inverse = "";
        for (int i = texte.length() - 1; i >= 0; i--) {
            inverse += texte.charAt(i);
        }

        System.out.println("La chaîne inversée est : " + inverse);

        sc.close();
    }
}