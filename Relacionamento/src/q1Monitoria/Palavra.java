package q1Monitoria;
import java.util.Scanner;

public class Palavra {
	Scanner sc = new Scanner(System.in);
	
	private String palavra;
	
	public Palavra() {
		this.palavra = sc.nextLine();
	}
	
	protected String getPalavra() {
		return palavra;
	}
	
	protected String imprimirPalavraInversa() {
		char[] palavra_recebida = palavra.toCharArray();
		
		int cont = 0;
		
		for(int i = 0; i < palavra_recebida.length; i++) {
			cont++;
		}
		
		char[] palavra_invertida = new char[cont];
		
		int invert= 0;
		
		for(int j = cont-1; j>=0; j--) {
			palavra_invertida[invert] = palavra_recebida[j];
			invert++;
		}
		
		return new String(palavra_invertida);
	}
	
	protected int contarVogais() {
		char[] palavra_recebida = palavra.toLowerCase().toCharArray();
		int cont = 0;
		for(int i = 0; i < palavra_recebida.length ; i++) {
			char c = palavra_recebida[i];
			if(c == 'a'||c == 'e'|| c == 'i'||c == 'o'||c =='u') {
				cont++;
			}
		}
		return cont;
	}
	
	protected int contarCaracteres() {
		
		return palavra.length();
	}
	
	protected String imprimirCaixaAlta() {
		String caixa_alta = palavra.toUpperCase();
		return caixa_alta;
	}
	
	protected String imprimirMinusculo() {
		String minusculo = palavra.toLowerCase();
		return minusculo;
	}
	
	protected int contarConsoantes() {
		int consoantes = palavra.length() - contarVogais();
		return consoantes;
	}

}
