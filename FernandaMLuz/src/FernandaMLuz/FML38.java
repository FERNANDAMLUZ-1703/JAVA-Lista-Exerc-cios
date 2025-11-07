package FernandaMLuz;

import java.util.Scanner;

public class FML38 {

	public static void main(String[] args) {
		
		System.out.println("****************************************************");
	    System.out.println("**   Aluna: Fernanda M. Luz     RA: 0023845       **");
	    System.out.println("**  Classe: FML38 -     Confirma saída com 's'    **");
		System.out.println("****************************************************");

		 Scanner scanner = new Scanner(System.in);
	        char opcao = 0;
	        
	        System.out.println("=== SISTEMA DE MENU ===");
	        
	        do {
	            
	            System.out.println("\n--- MENU PRINCIPAL ---");
	            System.out.println("1 - Ver mensagem");
	            System.out.println("2 - Calculadora simples");
	            System.out.println("3 - Sair");
	            System.out.print("Escolha uma opção: ");
	            
	            int escolha = scanner.nextInt();
	            
	           
	            switch (escolha) {
	                case 1:
	                    System.out.println(" Bem-vindo ao sistema! ✨");
	                    break;	                
	                case 2:
	                    System.out.print("Digite um número: ");
	                    double num1 = scanner.nextDouble();
	                    System.out.print("Digite outro número: ");
	                    double num2 = scanner.nextDouble();
	                    System.out.println("Soma: " + (num1 + num2));
	                    break;
	                case 3:
	                    
	                    System.out.print("Tem certeza que deseja sair? (s/n): ");
	                    opcao = scanner.next().toLowerCase().charAt(0);
	                    
	                    if (opcao == 's') {
	                        System.out.println("Saindo do sistema... Até logo!");
	                    } else {
	                        System.out.println("Retornando ao menu principal...");
	                        escolha = 0; 
	                    }
	                    break;
	                default:
	                    System.out.println(" Opção inválida! Tente novamente.");
	                    break;
	            }
	            
	         
	        } while (opcao != 's');
	        
	        scanner.close();
	    }
	}
	

