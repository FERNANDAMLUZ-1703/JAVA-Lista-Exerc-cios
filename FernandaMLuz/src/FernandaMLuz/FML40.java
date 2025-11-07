package FernandaMLuz;

import java.util.Scanner;

public class FML40 {

	public static void main(String[] args) {
		
		System.out.println("****************************************************************************");
	    System.out.println("**           Aluna: Fernanda M. Luz        RA: 0023845                    **");
	    System.out.println("**  Classe: FML40 - Ler números e mostrar o maior (até digitar negativo)  **");
		System.out.println("****************************************************************************");

		  Scanner scanner = new Scanner(System.in);
	        int numero;
	        int maior = Integer.MIN_VALUE; 
	        
	        System.out.println("=== ENCONTRE O MAIOR NÚMERO ===");
	        System.out.println("Digite números positivos (negativo para parar):");
	        
	        do {
	            System.out.print("Digite um número: ");
	            numero = scanner.nextInt();
	            
	            if (numero >= 0) {
	                if (numero > maior) {
	                    maior = numero;
	                    System.out.println("Novo maior número: " + maior);
	                }
	            }
	            
	        } while (numero >= 0);
	        
	        if (maior != Integer.MIN_VALUE) {
	            System.out.println("\n MAIOR NÚMERO DIGITADO: " + maior);
	        } else {
	            System.out.println("\n Nenhum número positivo foi digitado.");
	        }
	        
	        scanner.close();
	    }
	}
	

