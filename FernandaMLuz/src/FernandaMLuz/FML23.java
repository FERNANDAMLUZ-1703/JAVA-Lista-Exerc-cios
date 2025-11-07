package FernandaMLuz;

import java.util.Scanner;

public class FML23 {

	public static void main(String[] args) {
		
		System.out.println("***************************************************");
	    System.out.println("**   Aluna: Fernanda M. Luz     RA: 0023845      **");
	    System.out.println("**Classe: FML23 -         Senha correta          **");
		System.out.println("***************************************************");

Scanner scanner = new Scanner(System.in);
        
        
        final String SENHA_CORRETA = "1703";
        
        String senhaDigitada;
        boolean senhaCorreta = false;
        
        System.out.println("=== SISTEMA DE LOGIN ===");
        
        while (!senhaCorreta) {
            System.out.print("Digite a senha: ");
            senhaDigitada = scanner.nextLine();
            
            if (senhaDigitada.equals(SENHA_CORRETA)) {
                senhaCorreta = true;
                System.out.println("Senha correta! Acesso concedido.");
            } else {
                System.out.println("Senha incorreta! Tente novamente.");
            }
        }
        
        scanner.close();
    }
}
	


