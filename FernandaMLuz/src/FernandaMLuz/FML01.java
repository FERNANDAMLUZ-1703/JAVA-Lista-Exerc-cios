package FernandaMLuz;

import java.util.Scanner;

public class FML01 {

	public static void main(String[] args) {
		
		 Scanner scanner = new Scanner(System.in);
	        
		 System.out.println("****************************************************");
		 System.out.println("**        Aluna: Fernanda M. Luz  RA: 0023845     **");
		 System.out.println("** Classe: FML01  -  Número positivo ou negativo  **");
		 System.out.println("****************************************************");
		 
	        System.out.println("=== VERIFICADOR DE NÚMERO ===");
	        System.out.print("Digite um número: ");
	        
	        double numero = scanner.nextDouble();
	        
	        if (numero > 0) {
	            System.out.println("O número " + numero + " é POSITIVO");
	        } else if (numero < 0) {
	            System.out.println("O número " + numero + " é NEGATIVO");
	        } else {
	            System.out.println("O número é ZERO");
	        }
	        
	        scanner.close();
	    }
	}