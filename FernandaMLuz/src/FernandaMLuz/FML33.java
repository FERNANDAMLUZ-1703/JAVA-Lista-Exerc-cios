package FernandaMLuz;

import java.util.Scanner;

public class FML33 {

	public static void main(String[] args) {
		
		System.out.println("****************************************************");
	    System.out.println("**   Aluna: Fernanda M. Luz     RA: 0023845       **");
	    System.out.println("**  Classe: FML33 -     Menu até escolher sair    **");
		System.out.println("****************************************************");

		Scanner scanner = new Scanner(System.in);
        int opcao;
        
        System.out.println("=== MENU DE OPÇÕES ===");
        
        do {
           
            System.out.println("\nEscolha uma opção:");
            System.out.println("1 - Mostrar mensagem");
            System.out.println("2 - Sair");
            System.out.print("Digite sua opção: ");
            
            opcao = scanner.nextInt();
            
         
            switch (opcao) {
                case 1:
                    System.out.println("Você escolheu a mensagem!");
                    break;
                case 2:
                    System.out.println("Saindo do programa... Até logo!");
                    break;
                default:
                    System.out.println("Opção inválida! Digite 1 ou 2.");
                    break;
            }
            
        } while (opcao != 2);
        
        scanner.close();
    }
}

	


