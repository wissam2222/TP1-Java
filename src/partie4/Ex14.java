package partie4;

import java.util.Scanner;

public class Ex14 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Lecture de la chaîne
        System.out.print("Entrer une chaîne de caractères : ");
        String texte = sc.nextLine();

        // Convertir en minuscules et enlever les espaces pour simplifier la vérification
        texte = texte.toLowerCase().replaceAll("\\s+", "");

        // Vérification du palindrome
        boolean palindrome = true;
        int longueur = texte.length();

        for (int i = 0; i < longueur / 2; i++) {
            if (texte.charAt(i) != texte.charAt(longueur - 1 - i)) {
                palindrome = false;
                break;
            }
        }

        if (palindrome) {
            System.out.println("La chaîne est un palindrome.");
        } else {
            System.out.println("La chaîne n'est pas un palindrome.");
        }

        sc.close();
    }
}