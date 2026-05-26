package q3Monitoria;

public class Tecnico extends Assistente{
	
	private double bonusSalarial;

	public Tecnico(String nome, double salario, String matricula, double bonusSalarial) {
		super(nome, salario, matricula);
		setBonusSalarial(bonusSalarial);
	}
	
	private void setBonusSalarial(double bonusSalarial) {
		this.bonusSalarial = bonusSalarial;
	}
	private double getBonusSalarial() {
		return bonusSalarial;
	}
	
	public double ganhoAnual(double bonusSalarial) {
		return (getSalario() + bonusSalarial) * 12;
	}
	
	@Override
	public void exibeDados() {
		super.exibeDados();
		System.out.println("Bônus salarial: "+ getBonusSalarial());
	}
	

}
