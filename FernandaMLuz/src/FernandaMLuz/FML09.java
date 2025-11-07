package FernandaMLuz;

import java.util.Scanner;

public class FML09 {

	public static void main(String[] args) {
Scanner scanner = new Scanner(System.in);

System.out.println("****************************************************");
System.out.println("**        Aluna: Fernanda M. Luz  RA: 0023845     **");
System.out.println("**   Classe: FML09  -      Ordem Crescente        **");
System.out.println("****************************************************");
        
        System.out.print("Digite três números: ");
        double a = scanner.nextDouble();
        double b = scanner.nextDouble();
        double c = scanner.nextDouble();
        
        double temp;
        
   
        if (a > b) { temp = a; a = b; b = temp; }
        if (a > c) { temp = a; a = c; c = temp; }
        if (b > c) { temp = b; b = c; c = temp; }
        
        System.out.println("Ordenados: " + a + ", " + b + ", " + c);
        
        scanner.close();
    }
}

	


