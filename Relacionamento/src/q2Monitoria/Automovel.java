package q2Monitoria;

public class Automovel {
	private Motor motor;
	private Direcao direcao;
	
	public Automovel(double potencia, String combustivel, String chassi, String cor, double tamanhoRaio, boolean kitMultimidia ) {
		setMotor(new Motor(potencia, combustivel, chassi)); 
		setDirecao(new Direcao(cor, tamanhoRaio, kitMultimidia)); 
	}
	private Direcao getDirecao() {
		return direcao;
	}
	private Motor getMotor() {
		return motor;
	}
	
	public String descriçãoAutomovel(){
		return getDirecao().descriçãoDireção() + getMotor().descriçãoMotor();
	}
	
	private void setDirecao(Direcao direcao) {
		this.direcao = direcao;
	}
	private void setMotor(Motor motor) {
		this.motor = motor;
	}

}
