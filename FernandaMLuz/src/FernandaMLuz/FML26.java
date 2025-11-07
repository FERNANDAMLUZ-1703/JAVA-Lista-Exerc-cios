package FernandaMLuz;

import java.util.Scanner;

public class FML26 {

	public static void main(String[] args) {
		
		System.out.println("****************************************************");
	    System.out.println("**   Aluna: Fernanda M. Luz     RA: 0023845       **");
	    System.out.println("**Classe: FML26 -     Número primo com WHILE      **");
		System.out.println("****************************************************");
		
	     Scanner scanner = new Scanner(System.in);
	        
	        System.out.println("=== VERIFICADOR DE NÚMERO PRIMO ===");
	        System.out.print("Digite um número inteiro positivo: ");
	        int numero = scanner.nextInt();
	        
	        // Tratamento para números menores que 2
	        if (numero < 2) {
	            System.out.println(numero + " NÃO é primo.");
	            scanner.close();
	            return;
	            
	        }
	        
	        boolean ehPrimo = true;
	        int divisor = 2;
	        
	        while (divisor <= Math.sqrt(numero)) {
	            if (numero % divisor == 0) {
	                ehPrimo = false;
	                break;  
	            }
	            divisor++;
	        }
	        
	        if (ehPrimo) {
	            System.out.println(numero + " É PRIMO!");
	        } else {
	            System.out.println(numero + " NÃO é primo.");
	            System.out.println("É divisível por " + divisor);
	        }
	        
	        scanner.close();
	    }
	}

	


