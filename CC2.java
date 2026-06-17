package CleanCode;

import java.util.Scanner;

public class CC2 {
	public static void main(String[] args) {

		Scanner ler = new Scanner(System.in);

		System.out.println("cadastre uma senha (apenas numeros) : ");
		int SenhaMestre = ler.nextInt();

		Double n1, n2;
		System.out.println("digite um numero: ");
		n1 = ler.nextDouble();

		System.out.println("digite outro numero: ");
		n2 = ler.nextDouble();

		ler.close();

		System.out.println("digite a senha para desbloquear a soma: ");
		int SenhaTentativa = ler.nextInt();

		Double soma = n1 + n2;

		if (SenhaTentativa == SenhaMestre)
			System.out.println("a soma é" + soma);
		else
			System.out.println("erro! senha incorreta.");
	}
}
