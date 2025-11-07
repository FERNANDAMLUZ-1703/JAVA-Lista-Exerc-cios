package FernandaMLuz;

public class FML28 {

	public static void main(String[] args) {
		
		System.out.println("****************************************************");
	    System.out.println("**   Aluna: Fernanda M. Luz     RA: 0023845       **");
	    System.out.println("**Classe: FML28 -   Soma dos pares entre 1 e 100  **");
		System.out.println("****************************************************");
		
		  int numero = 1;
	        int soma = 0;
	        int quantidadePares = 0;
	        
	        System.out.println("=== SOMA DOS NÚMEROS PARES ENTRE 1 E 100 ===");
	        System.out.println("Números pares encontrados:");
	        System.out.println("---------------------------");
	        
	        while (numero <= 100) {
	 
	            if (numero % 2 == 0) {
	                soma += numero;
	                quantidadePares++;
	                System.out.print(numero + " ");
	                
	                if (quantidadePares % 10 == 0) {
	                    System.out.println();
	                }
	            }
	            numero++;
	        }
	        
	        System.out.println("\n\n=== RESULTADO FINAL ===");
	        System.out.println("Quantidade de números pares: " + quantidadePares);
	        System.out.println("Soma total dos números pares: " + soma);
	        
	     
	    }
	}