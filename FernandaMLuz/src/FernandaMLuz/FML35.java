package FernandaMLuz;

import java.util.Scanner;

public class FML35 {

	public static void main(String[] args) {
		
		System.out.println("****************************************************");
	    System.out.println("**   Aluna: Fernanda M. Luz     RA: 0023845       **");
	    System.out.println("**  Classe: FML35 -  Número positivo obrigatório  **");
		System.out.println("****************************************************");

		Scanner scanner = new Scanner(System.in);
        double numero;
        
        System.out.println("=== VALIDAÇÃO DE NÚMERO POSITIVO ===");
        
        do {
            System.out.print("Digite um número positivo: ");
            numero = scanner.nextDouble();
            
            if (numero <= 0) {
                System.out.println("Erro: O número deve ser maior que zero!\n");
            }
            
        } while (numero <= 0);
        
        System.out.println(" Número válido: " + numero);
        System.out.println("Obrigado por digitar um número positivo!");
        
        scanner.close();
    }
}

	
