package FernandaMLuz;

import java.util.Scanner;

public class FML25 {

	public static void main(String[] args) {

		System.out.println("****************************************************");
	    System.out.println("**   Aluna: Fernanda M. Luz     RA: 0023845       **");
	    System.out.println("**Classe: FML25 -       Tabuada com WHILE         **");
		System.out.println("****************************************************");

		
		  Scanner scanner = new Scanner(System.in);
	        
	        System.out.println("=== TABUADA ===");
	        System.out.print("Digite um número para ver sua tabuada: ");
	        int numero = scanner.nextInt();
	        
	        int multiplicador = 1;
	        
	        System.out.println("\nTabuada do " + numero + ":");
	        System.out.println("-------------------");
	        
	        while (multiplicador <= 10) {
	            int resultado = numero * multiplicador;
	            System.out.println(numero + " x " + multiplicador + " = " + resultado);
	            multiplicador++;
	        }
	        
	        scanner.close();
	    }
	}
	


