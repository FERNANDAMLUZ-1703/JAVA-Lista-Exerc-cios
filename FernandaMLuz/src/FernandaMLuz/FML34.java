package FernandaMLuz;

import java.util.Scanner;

public class FML34 {

	public static void main(String[] args) {
		
		System.out.println("****************************************************");
	    System.out.println("**   Aluna: Fernanda M. Luz     RA: 0023845       **");
	    System.out.println("**  Classe: FML34 -    Pedir a senha até aceitar  **");
		System.out.println("****************************************************");

		  Scanner scanner = new Scanner(System.in);
	        int senha;
	        final int SENHA_CORRETA = 1111;
	        
	        System.out.println("=== SISTEMA DE ACESSO ===");
	        
	        do {
	            System.out.print("Digite a senha: ");
	            senha = scanner.nextInt();
	            
	            if (senha != SENHA_CORRETA) {
	                System.out.println("Senha incorreta! Tente novamente.\n");
	            }
	            
	        } while (senha != SENHA_CORRETA);
	        
	        System.out.println(" Acesso liberado!");
	        scanner.close();
	    }
	}
		
	
