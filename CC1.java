package CleanCode;

import java.util.Scanner;

public class CC1 {
	public static void main(String[] args) {
		double a;
		Scanner ler = new Scanner(System.in);

		// entrada de dados
		System.out.println("informe um valor: ");
		a = ler.nextDouble();
		ler.close();

		if (a % 5 == 0)
			;
		System.out.println("o numero" + a + "é multiplo de 5");
		if (a % 5 >= 1)
			;
		System.out.println("o numero " + a + "é diferente de 5");
	}
}
