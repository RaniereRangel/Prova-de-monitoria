package q2Monitoria;

public class Motor {
	private double potencia;
	private String combustivel;
	private String chassi;
	
	public Motor(double potencia, String combustivel, String chassi) {
		setPotencia(potencia);
		setCombustivel(combustivel);
		setChassi(chassi);
	}
	
	private double getPotencia() {
		return potencia;
	}
	
	private String getCombustivel() {
		return combustivel;
	}
	private String getChassi() {
		return chassi;
	}
	public String descriçãoMotor() {
		return " Potência: " + getPotencia() +
				" Combustivel: " + getCombustivel() +
				"Chassi: " + getChassi();
	}
	
	private void setPotencia(double potencia) {
		this.potencia = potencia;
	}
	
	private void setCombustivel(String combustivel) {
		this.combustivel = combustivel;
	}
	
	private void setChassi(String chassi) {
		this.chassi = chassi;
	}

}
