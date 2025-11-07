package FernandaMLuz;

import java.util.Scanner;

public class FML24 {

	public static void main(String[] args) {
		
		System.out.println("****************************************************");
	    System.out.println("**   Aluna: Fernanda M. Luz     RA: 0023845       **");
	    System.out.println("**Classe: FML24 -Verificar se um número é positivo**");
		System.out.println("****************************************************");
	
		 Scanner scanner = new Scanner(System.in);
	        
	        int numero;
	        
	        System.out.println("=== VERIFICADOR DE NÚMEROS POSITIVOS ===");
	        	    
	        System.out.print("Digite um número positivo: ");
	        numero = scanner.nextInt();
	        
	     
	        while (numero <= 0) {
	            System.out.println("Número inválido! O número deve ser positivo.");
	            System.out.print("Digite um número positivo: ");
	            numero = scanner.nextInt();
	        }
	        
	        System.out.println("Ótimo! Você digitou: " + numero + " (número positivo)");
	        scanner.close();
	    }
	}
	



