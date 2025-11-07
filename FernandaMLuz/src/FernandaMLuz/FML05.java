package FernandaMLuz;

import java.util.Scanner;

public class FML05 {

	public static void main(String[] args) {
Scanner scanner = new Scanner(System.in);

System.out.println("****************************************************");
System.out.println("**        Aluna: Fernanda M. Luz  RA: 0023845     **");
System.out.println("**    Classe: FML05  -      Notas e Aprovação     **");
System.out.println("****************************************************");
          
        System.out.print("Digite a nota da 1ª prova: ");
        double nota1 = scanner.nextDouble();
        
        System.out.print("Digite a nota da 2ª prova: ");
        double nota2 = scanner.nextDouble();
        
        System.out.print("Digite a nota da 3ª prova: ");
        double nota3 = scanner.nextDouble();
        
        double media = (nota1 + nota2 + nota3) / 3;
        
   
        System.out.printf("\nMédia do aluno: %.2f\n", media);
        
     
        if (media >= 6.0) {
            System.out.println("Situação: APROVADO!");
            System.out.println("Parabéns! Você foi aprovado.");
        } else if (media >= 5.0 && media < 6.0) {
            System.out.println("Situação: RECUPERAÇÃO");
            System.out.println("Você precisa fazer a prova final.");
            
       
            double notaNecessaria = 10 - media;
            System.out.printf("Precisa de %.2f na prova final para ser aprovado.\n", notaNecessaria);
        } else {
            System.out.println("Situação: REPROVADO");
            System.out.println("Infelizmente você foi reprovado.");
        }
        
      
        scanner.close();
    }

	}

