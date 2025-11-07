package FernandaMLuz;

import java.util.Scanner;

public class FML20 {

	@SuppressWarnings("resource")
	public static void main(String[] args) {
	
		System.out.println("***************************************************");
	    System.out.println("**   Aluna: Fernanda M. Luz     RA: 0023845      **");
	    System.out.println("**Classe: FML20 - Números de Fibonacci (n termos)**");
		System.out.println("***************************************************");

Scanner scanner = new Scanner(System.in);
        
        System.out.print("Digite quantos termos da sequência de Fibonacci deseja: ");
        int n = scanner.nextInt();
        
        if (n <= 0) {
            System.out.println("Número inválido!");
            return;
        }
        
        System.out.println("Sequência de Fibonacci com " + n + " termos:");
        
        long a = 0, b = 1;
        
        for (int i = 1; i <= n; i++) {
            System.out.print(a + " ");
            long proximo = a + b;
            a = b;
            b = proximo;
        }
        
        System.out.println();
        scanner.close();
    }
}
	


