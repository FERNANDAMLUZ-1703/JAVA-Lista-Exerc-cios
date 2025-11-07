package FernandaMLuz;

import java.util.Scanner;

public class FML19 {

	public static void main(String[] args) {
		
		System.out.println("**************************************************");
	    System.out.println("**  Aluna: Fernanda M. Luz     RA: 0023845      **");
	    System.out.println("**Classe: FML19 - Verificar se um número é primo**");
		System.out.println("**************************************************");
		
		 Scanner scanner = new Scanner(System.in);
	        
	        System.out.print("Digite um número para verificar se é primo: ");
	        int numero = scanner.nextInt();
	        
	        if (numero <= 1) {
	            System.out.println(numero + " NÃO é primo.");
	        } else {
	            int divisores = 0;
	            
	            System.out.println("Divisores de " + numero + ":");
	            
	            for (int i = 1; i <= numero; i++) {
	                if (numero % i == 0) {
	                    divisores++;
	                    System.out.println("→ " + i);
	                }
	            }
	            
	            System.out.println("Total de divisores: " + divisores);
	            
	            if (divisores == 2) {
	                System.out.println(numero + " É PRIMO! (tem exatamente 2 divisores)");
	            } else {
	                System.out.println(numero + " NÃO é primo. (tem " + divisores + " divisores)");
	            }
	        }
	        
	        scanner.close();
	    }
	}

	

