package FernandaMLuz;

import java.util.Scanner;

public class FML29 {

	public static void main(String[] args) {
	
		System.out.println("****************************************************");
	    System.out.println("**   Aluna: Fernanda M. Luz     RA: 0023845       **");
	    System.out.println("** Classe: FML29 -   Contar dígitos de um número  **");
		System.out.println("****************************************************");

		 Scanner scanner = new Scanner(System.in);
	        
	        System.out.println("=== CONTADOR DE DÍGITOS (SUPORTE A NÚMEROS GRANDES) ===");
	        System.out.print("Digite um número positivo: ");
	        long numero = scanner.nextLong();
	        
	        if (numero < 0) {
	            System.out.println("Erro: Digite um número positivo.");
	            scanner.close();
	            return;
	        }
	        
	        long numeroOriginal = numero;
	        int quantidadeDigitos = 0;
	        
	        if (numero == 0) {
	            quantidadeDigitos = 1;
	        } else {
	            while (numero > 0) {
	                quantidadeDigitos++;
	                numero = numero / 10;
	            }
	        }
	        
	        System.out.println("O número " + numeroOriginal + " tem " + quantidadeDigitos + " dígito(s).");
	        scanner.close();
	    }
	}
	


