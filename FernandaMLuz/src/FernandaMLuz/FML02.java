package FernandaMLuz;

import java.util.Scanner;

public class FML02 {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner (System.in);
		
		System.out.println("****************************************************");
		System.out.println("**     Aluna: Fernanda M. Luz    RA: 0023845      **");
		System.out.println("** Classe: FML02  -        Par ou Ímpar           **");
		System.out.println("****************************************************");
		
		System.out.println("==VERIFICADOR PAR OU ÍMPAR==");
		System.out.println("Digite um número inteiro: ");
		
		int numero = scanner.nextInt();
		
		if (numero % 2== 0) {
			System.out.println("O número " +numero+ " É PAR");
		} else {
			System.out.println("O número " +numero+ " É ÍMPAR");
			
		}
		
scanner.close();
		
	}

}
