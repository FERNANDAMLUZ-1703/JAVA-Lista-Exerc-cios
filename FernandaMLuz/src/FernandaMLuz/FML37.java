package FernandaMLuz;

import java.util.Scanner;

public class FML37 {

	public static void main(String[] args) {
		
		System.out.println("**********************************************************");
	    System.out.println("**   Aluna: Fernanda M. Luz           RA: 0023845       **");
	    System.out.println("**  Classe: FML37 -Soma até o número ser múltiplo de 10 **");
		System.out.println("**********************************************************");
		
		
		 Scanner scanner = new Scanner(System.in);
	        int numero;
	        int soma = 0;
	        
	        System.out.println("=== SOMA ATÉ MÚLTIPLO DE 10 ===");
	        System.out.println("Digite números para somar");
	        
	        do {
	            System.out.print("Digite um número: ");
	            numero = scanner.nextInt();
	            
	        
	            if (numero % 10 != 0) {
	                soma += numero;
	                System.out.println("Número adicionado: " + numero);
	                System.out.println("Soma parcial: " + soma + "\n");
	            }
	            
	        } while (numero % 10 != 0); 
	        
	        System.out.println("Número múltiplo de 10 detectado: " + numero);
	        System.out.println(" Soma total dos números digitados: " + soma);
	        
	        scanner.close();
	    }
	}
	


