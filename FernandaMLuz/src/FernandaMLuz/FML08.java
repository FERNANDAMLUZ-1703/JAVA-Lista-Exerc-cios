package FernandaMLuz;

import java.util.Scanner;

public class FML08 {

	public static void main(String[] args) {
		 Scanner scanner = new Scanner(System.in);
		 
		 System.out.println("****************************************************");
		 System.out.println("**        Aluna: Fernanda M. Luz  RA: 0023845     **");
		 System.out.println("** Classe: FML08    -      Login simples          **");
		 System.out.println("****************************************************");
	        
	        String usuarioCorreto = "Nanda";
	        String senhaCorreta = "1703";
	        
	        System.out.print("Usuário: ");
	        String usuario = scanner.nextLine();
	        
	        System.out.print("Senha: ");
	        String senha = scanner.nextLine();
	        
	        // Verificação simples
	        if (usuario.equals(usuarioCorreto) && senha.equals(senhaCorreta)) {
	            System.out.println("Acesso permitido!");
	        } else {
	            System.out.println("Acesso negado!");
	        }
	        
	        scanner.close();
	    }
	}



