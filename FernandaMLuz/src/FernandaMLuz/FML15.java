package FernandaMLuz;

import java.util.Scanner;

public class FML15 {

	public static void main(String[] args) {

		System.out.println("*************************************************");
	    System.out.println("**  Aluna: Fernanda M. Luz     RA: 0023845     **");
	    System.out.println("**Classe: FML15  -   Números pares de 0 a 50   **");
		System.out.println("*************************************************");
		

		 Scanner scanner = new Scanner(System.in);
	        
	        System.out.print("Digite um número para calcular o fatorial: ");
	        int numero = scanner.nextInt();
	        
	        if (numero < 0) {
	            System.out.println("Fatorial não está definido para números negativos.");
	        } else {
	            long fatorial = 1;
	            
	            System.out.print(numero + "! = ");
	            
	            for (int i = 1; i <= numero; i++) {
	                fatorial *= i;
	                
	                if (i == 1) {
	                    System.out.print(i);
	                } else {
	                    System.out.print(" × " + i);
	                }
	            }
	            
	            System.out.println(" = " + fatorial);
	        }
	        
	        scanner.close();
	    }
	}
	


