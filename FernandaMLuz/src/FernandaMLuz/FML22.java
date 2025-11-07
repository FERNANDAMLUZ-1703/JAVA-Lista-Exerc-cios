package FernandaMLuz;

import java.util.Scanner;

public class FML22 {

	public static void main(String[] args) {
		
		System.out.println("***************************************************");
	    System.out.println("**   Aluna: Fernanda M. Luz     RA: 0023845      **");
	    System.out.println("**Classe: FML22 -Soma de números até digitar zero**");
		System.out.println("***************************************************");

		 Scanner scanner = new Scanner(System.in);
	        
	        int numero;
	        int soma = 0;
	        
	        System.out.println("Digite números para somar :");
	        
	
	        System.out.print("Digite um número: ");
	        numero = scanner.nextInt();
	        
	        while (numero != 0) {
	            soma += numero; 
	            
	            System.out.print("Digite outro número: ");
	            numero = scanner.nextInt();
	        }
	        
	        System.out.println("A soma total é: " + soma);
	        scanner.close();
	    }
	}



