package q2Monitoria;

public class Direcao {
	private String cor; 
	private double tamanhoRaio;
	private boolean kitMultimidia;
	
	public Direcao(String cor, double tamanhoRaio, boolean kitMultimidia) {
		setCor(cor);
		setTamanhoRaio(tamanhoRaio);
		setKitMultimidia(kitMultimidia);
	}
	
	private String getCor() {
		return cor;
	}
	private double getTamanhoRaio() {
		return tamanhoRaio;
	}
	private boolean getKitMultimidia() {
		return kitMultimidia;
	}
	
	public String descriçãoDireção() {
		return " Cor: " + getCor() +
				" Tamanho Raio: " + getTamanhoRaio() +
				" Kit multimidia: " + getKitMultimidia();
	}
	
	private void setCor(String cor) {
		this.cor = cor;
	}
	private void setTamanhoRaio(double tamanhoRaio) {
		this.tamanhoRaio = tamanhoRaio;
	}
	private void setKitMultimidia(boolean kitMultimidia) {
		this.kitMultimidia = kitMultimidia;
	}

}
