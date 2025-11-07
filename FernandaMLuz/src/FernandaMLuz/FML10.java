package FernandaMLuz;

import java.util.Scanner;

public class FML10 {

	public static void main(String[] args) {
		 Scanner scanner = new Scanner(System.in);
		 System.out.println("****************************************************");
		 System.out.println("**        Aluna: Fernanda M. Luz  RA: 0023845     **");
		 System.out.println("**   Classe: FML10  -         Ano Bissexto        **");
		 System.out.println("****************************************************");
		         
	        System.out.print("Digite um ano: ");
	        int ano = scanner.nextInt();
	        
	
	        if ((ano % 4 == 0 && ano % 100 != 0) || ano % 400 == 0) {
	            System.out.println(ano + " é bissexto!");
	        } else {
	            System.out.println(ano + " não é bissexto!");
	        }
	        
	        scanner.close();
	    }
	}


