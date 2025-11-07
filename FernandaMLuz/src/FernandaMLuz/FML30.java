package FernandaMLuz;

import java.util.Scanner;

public class FML30 {

	public static void main(String[] args) {
	
		System.out.println("****************************************************");
	    System.out.println("**   Aluna: Fernanda M. Luz     RA: 0023845       **");
	    System.out.println("**  Classe: FML30 -     Menu até escolher sair    **");
		System.out.println("****************************************************");

		   Scanner scanner = new Scanner(System.in);
	        int opcao = 0;	       
	        
	        while (opcao != 4) {
	          
	            System.out.println("\n--- MENU PRINCIPAL ---");
	            System.out.println("1. Ver mensagem de boas-vindas");
	            System.out.println("2. Calcular tabuada");
	            System.out.println("3. Verificar número par/ímpar");
	            System.out.println("4. Sair");
	            System.out.print("Escolha uma opção (1-4): ");
	            
	            opcao = scanner.nextInt();
	            
	            switch (opcao) {
	                case 1:
	                    System.out.println("\n>>> Bem-vindo ao Sistema Menu! <<<");
	                    break;
	                    
	                case 2:
	                    System.out.print("\nDigite um número para ver a tabuada: ");
	                    int numero = scanner.nextInt();
	                    System.out.println("Tabuada do " + numero + ":");
	                    for (int i = 1; i <= 10; i++) {
	                        System.out.println(numero + " x " + i + " = " + (numero * i));
	                    }
	                    break;
	                    
	                case 3:
	                    System.out.print("\nDigite um número para verificar: ");
	                    int num = scanner.nextInt();
	                    if (num % 2 == 0) {
	                        System.out.println(num + " é PAR");
	                    } else {
	                        System.out.println(num + " é ÍMPAR");
	                    }
	                    break;
	                    
	                case 4:
	                    System.out.println("\n>>> Obrigado por usar o sistema! Até logo! <<<");
	                    break;
	                    
	                default:
	                    System.out.println("\n>>> Opção inválida! Digite um número entre 1 e 4. <<<");
	            }
	        }
	        
	        scanner.close();
	    }
	}



