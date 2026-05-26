package q1Monitoria;
import java.util.Scanner;

public class ControladorPalavra {
	Scanner sc = new Scanner(System.in);
	
	private Palavra palavra;
	
	private void entrada() {
		System.out.println("Digite uma palavra:");
		palavra = new Palavra();
		System.out.println("Sua palavra é: " + palavra.getPalavra());
	}
	
	private void opções() {
		

		System.out.println("Escolha um opção do que fazer:");
		System.out.println("1 - Inverter palavra");
		System.out.println("2 - Contar vogais");
		System.out.println("3 - Contar caracteres");
		System.out.println("4 - Imprimir caixa alta");
		System.out.println("5 - Imprimir minúscula");
		System.out.println("6 - Contar consoantes");
		
		int opção = sc.nextInt();
		sc.nextLine();
		
		switch (opção) {
		case 1: {
			System.out.println(palavra.imprimirPalavraInversa());
			break;
		}
		case 2: {
			System.out.println(palavra.contarVogais());
			break;
		}
		case 3: {
			System.out.println(palavra.contarCaracteres());
			break;
		}
		case 4: {
			System.out.println(palavra.imprimirCaixaAlta());
			break;
		}
		case 5: {
			System.out.println(palavra.imprimirMinusculo());
			break;
		}
		case 6: {
			System.out.println(palavra.contarConsoantes());
			break;
		}
		default:
			throw new IllegalArgumentException("Opção invalida: " + opção);
		}
		
	}
	public void menu() {
		entrada();
		int op = 0;
		while (op == 0) {
			opções();
			System.out.println("Deseja usar outra opção? S/sim | N/não");
			String op2 = sc.nextLine();
			if(op2.trim().equalsIgnoreCase("N")||op2.trim().equalsIgnoreCase("não")) {
				op = 1;
			}
		}
	}
	


}
