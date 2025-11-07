package FernandaMLuz;

import java.util.Scanner;

public class FML32 {

	public static void main(String[] args) {
		
		System.out.println("****************************************************");
	    System.out.println("**   Aluna: Fernanda M. Luz     RA: 0023845       **");
	    System.out.println("**  Classe: FML32 -      Tabuada de um número     **");
		System.out.println("****************************************************");

		 Scanner scanner = new Scanner(System.in);
	        
	        System.out.println("=== TABUADA ===");
	        System.out.print("Digite um número para ver sua tabuada: ");
	        int numero = scanner.nextInt();
	        
	        System.out.println("\nTabuada do " + numero + ":");
	        
	        int multiplicador = 1;
	        
	        do {
	            int resultado = numero * multiplicador;
	            System.out.println(numero + " x " + multiplicador + " = " + resultado);
	            multiplicador++;
	        } while (multiplicador <= 10);
	        
	        scanner.close();
	    }
	}

	


