package FernandaMLuz;

import java.util.Scanner;

public class FML39 {

	public static void main(String[] args) {
		
		System.out.println("****************************************************");
	    System.out.println("**   Aluna: Fernanda M. Luz     RA: 0023845       **");
	    System.out.println("**  Classe: FML39 -    Validar número 1 entre 5   **");
		System.out.println("****************************************************");

		Scanner scanner = new Scanner(System.in);
        int numero;
        
        System.out.println("=== VALIDAÇÃO DE NÚMERO (1-5) ===");
        
        do {
            System.out.print("Digite um número entre 1 e 5: ");
            numero = scanner.nextInt();
            
            if (numero < 1 || numero > 5) {
                System.out.println(" Número inválido! Digite um valor entre 1 e 5.\n");
            }
            
        } while (numero < 1 || numero > 5);
        
        System.out.println(" Número válido: " + numero);
        System.out.println("Obrigado por digitar um número no intervalo correto!");
        
        scanner.close();
    }
}
	


