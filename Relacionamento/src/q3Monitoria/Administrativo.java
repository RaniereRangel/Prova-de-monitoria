package q3Monitoria;

public class Administrativo extends Assistente {
	
	private String turno;
	private double adicionalNoturno;

	public Administrativo(String nome, double salario, String matricula, String turno) {
		super(nome, salario, matricula);
		setTurno(turno);
		if(turno.equalsIgnoreCase("noite")) {
			setAdicionalNoturno(salario*0.2);
		}else {
			setAdicionalNoturno(0);
		}
		
	}
	
	private void setTurno(String turno) {
		this.turno = turno;
	}
	
	private void setAdicionalNoturno(double adicionalNoturno) {
		this.adicionalNoturno = adicionalNoturno;
	}
	
	private String getTurno() {
		return turno;
	}
	private double getAdicionalNoturno() {
		return adicionalNoturno;
	}
	
	
	public double ganhoAnual(String turno) {
		if(turno.equalsIgnoreCase("noite")) {
			return (getSalario() + getAdicionalNoturno()) * 12;
		}else {
			return ganhoAnual();
		}
	}
	
	@Override
	public void exibeDados() {
		super.exibeDados();
		System.out.println("Turno: " + getTurno());
		System.out.println("Adicional noturno: " + getAdicionalNoturno());
		
	}

}
