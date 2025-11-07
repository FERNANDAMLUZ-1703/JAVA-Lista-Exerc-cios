package FernandaMLuz;

import java.util.Scanner;

public class FML06 {

	public static void main(String[] args) {
		 Scanner scanner = new Scanner(System.in);
		 
		 System.out.println("****************************************************");
		 System.out.println("**        Aluna: Fernanda M. Luz  RA: 0023845     **");
		 System.out.println("** Classe: FML06  -      Múltiplo de 3 e/ou 5     **");
		 System.out.println("****************************************************");
	        
	        System.out.print("Digite um número: ");
	        int n = scanner.nextInt();
	        
	   
	        if (n % 3 == 0) {
	            System.out.println(n + " é múltiplo de 3");
	        }
	        
	        if (n % 5 == 0) {
	            System.out.println(n + " é múltiplo de 5");
	        }
	        
	        if (n % 3 == 0 && n % 5 == 0) {
	            System.out.println(n + " é múltiplo de 3 e 5");
	        }
	        
	        if (n % 3 != 0 && n % 5 != 0) {
	            System.out.println(n + " não é múltiplo de 3 nem de 5");
	        }
	        
	        scanner.close();
	    }
	}


