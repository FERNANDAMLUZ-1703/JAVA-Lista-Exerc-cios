package FernandaMLuz;

import java.util.Scanner;

public class FML12 {

	public static void main(String[] args) {
		
 Scanner scanner = new Scanner(System.in);
		System.out.println("****************************************************");
	    System.out.println("**        Aluna: Fernanda M. Luz  RA: 0023845     **");
	    System.out.println("**   Classe: FML12  -    Tabuada de um número     **");
		System.out.println("****************************************************");

		
	        System.out.print("Digite um número para ver sua tabuada: ");
	        int numero = scanner.nextInt();
	        
	        System.out.println("\nTabuada do " + numero + ":");
	        System.out.println("-------------------");
	        
	      
	        for (int i = 1; i <= 10; i++) {
	            int resultado = numero * i;
	            System.out.println(numero + " x " + i + " = " + resultado);
	        }
	        
	        scanner.close();
	    }
	
	}


