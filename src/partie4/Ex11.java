package partie4;

import java.util.Scanner;

public class Ex11 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Lecture de la chaîne de caractères
        System.out.print("Entrer une chaîne de caractères : ");
        String texte = sc.nextLine();

        // Affichage de la longueur
        System.out.println("La longueur de la chaîne est : " + texte.length());

        sc.close();
    }
}