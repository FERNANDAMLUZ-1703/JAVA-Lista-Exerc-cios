package FernandaMLuz;

import java.util.Scanner;

public class FML27 {

	public static void main(String[] args) {
		
		System.out.println("***************************************************************");
	    System.out.println("**        Aluna: Fernanda M. Luz        RA: 0023845          **");
	    System.out.println("**Classe: FML27 -  Quantidade de números ímpares digitados   **");
		System.out.println("***************************************************************");
		
Scanner scanner = new Scanner(System.in);
        
        int contador = 1;
        int quantidadeImpares = 0;
        
        System.out.println("=== CONTADOR DE NÚMEROS ÍMPARES ===");
        System.out.println("Digite 10 números:");
        System.out.println("-------------------");
        
        while (contador <= 10) {
            System.out.print("Número " + contador + ": ");
            int numero = scanner.nextInt();
            
            if (numero % 2 != 0) {
                quantidadeImpares++;
                System.out.println("✓ Ímpar encontrado! Total: " + quantidadeImpares);
            } else {
                System.out.println("✗ Par");
            }
            
            contador++;
        }
        
        System.out.println("\n=== RESULTADO FINAL ===");
        System.out.println("Total de números ímpares: " + quantidadeImpares);
        System.out.println("Total de números pares: " + (10 - quantidadeImpares));
        
        scanner.close();
    }
}

		
	

