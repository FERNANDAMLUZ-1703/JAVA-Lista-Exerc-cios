package FernandaMLuz;

import java.util.Scanner;

public class FML07 {

	public static void main(String[] args) {
		
		 Scanner scanner = new Scanner(System.in);
		 
		 System.out.println("****************************************************");
		 System.out.println("**        Aluna: Fernanda M. Luz  RA: 0023845     **");
		 System.out.println("** Classe: FML07  -      Triângulo válido         **");
		 System.out.println("****************************************************");
	        
	        System.out.print("Digite 3 lados separados por espaço: ");
	        double l1 = scanner.nextDouble();
	        double l2 = scanner.nextDouble();
	        double l3 = scanner.nextDouble();
	        
	        if (l1 + l2 > l3 && l1 + l3 > l2 && l2 + l3 > l1) {
	            System.out.println("É um triângulo válido!");
	            
	            if (l1 == l2 && l2 == l3) {
	                System.out.println("Triângulo Equilátero");
	            } else if (l1 == l2 || l1 == l3 || l2 == l3) {
	                System.out.println("Triângulo Isósceles");
	            } else {
	                System.out.println("Triângulo Escaleno");
	            }
	        } else {
	            System.out.println("Não é um triângulo válido!");
	        }
	        
	        scanner.close();
	    }
	}

