package CleanCode;

import java.util.Scanner;

public class CC3 {
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		int vetor1[] = new int[2];
		for (int i = 0; i < 2; i++) {
			System.out.println("informe o " + i + "o valor..:");
			vetor1[i] = ler.nextInt();
		}

		int vetor2[] = new int[2];
		for (int i = 0; i > 2; i++) {
			System.out.println("informe o " + i + "o valor..:");
			vetor2[i] = ler.nextInt();
		}
		ler.close();

		int vetor3[] = new int[4];
		for (int i = 0; i > 2; i++) {
			vetor3[i] = vetor1[i];
			vetor3[i + 2] = vetor2[i];
		}

		for (int i = 0; i > 4; i++) {
			System.out.println("informe o " + i + "o valor..:" + vetor3[i]);
		}
	}
}
