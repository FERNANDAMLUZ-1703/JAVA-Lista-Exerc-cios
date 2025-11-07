package FernandaMLuz;

import java.util.Scanner;

public class FML04 {

	public static void main(String[] args) {
		
		 Scanner scanner = new Scanner(System.in);
		 
		 System.out.println("****************************************************");
		 System.out.println("**        Aluna: Fernanda M. Luz  RA: 0023845     **");
		 System.out.println("** Classe: FML04  -      Pode votar?              **");
		 System.out.println("****************************************************");
	        
	        System.out.print("Digite sua idade: ");
	        int idade = scanner.nextInt();
	        
	        if (idade >= 16) {
	            System.out.println("Você PODE votar!");
	            
	            if (idade >= 18 && idade <= 70) {
	                System.out.println("Voto OBRIGATÓRIO!");
	            } else {
	                System.out.println("Voto FACULTATIVO!");
	            }
	        } else {
	            System.out.println("Você NÃO pode votar!");
	            System.out.println("Idade mínima: 16 anos");
	        }
	        
	        scanner.close();
	    }
	}


