package partie3;

import java.util.Scanner;

public class Ex8 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int[][] matrice = new int[3][3];

		// Remplissage de la matrice
		System.out.println("Entrer les éléments de la matrice 3x3 :");

		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				System.out.print("Element [" + i + "][" + j + "] : ");
				matrice[i][j] = sc.nextInt();
			}
		}

		// Affichage de la matrice
		System.out.println("La matrice est :");

		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				System.out.print(matrice[i][j] + " ");
			}
			System.out.println();
		}

		sc.close();
	}
}