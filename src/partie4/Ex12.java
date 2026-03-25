package partie4;

import java.util.Scanner;

public class Ex12 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Lecture de la chaîne
        System.out.print("Entrer une chaîne de caractères : ");
        String texte = sc.nextLine();

        int nbVoyelles = 0;

        // Convertir en minuscules pour simplifier la comparaison
        texte = texte.toLowerCase();

        // Parcours de chaque caractère
        for (int i = 0; i < texte.length(); i++) {
            char c = texte.charAt(i);
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u' || c == 'y') {
                nbVoyelles++;
            }
        }

        System.out.println("Le nombre de voyelles dans la chaîne est : " + nbVoyelles);

        sc.close();
    }
}
