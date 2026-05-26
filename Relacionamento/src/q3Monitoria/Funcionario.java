package q3Monitoria;

public class Funcionario {
	private String nome;
	private double salario;
	
	public Funcionario(String nome, double salario) {
		setNome(nome);
		setSalario(salario);

	}
	
	public void addAumento(double aumento) {
		System.out.println("Recebeu um aumento de R$" + aumento);
		setSalario(getSalario() + aumento);
	}
	 
	public double ganhoAnual() {
		double salarioAnual = salario*12;
		
		return salarioAnual;
	}
	
	
	public void exibeDados() {
		System.out.println("Nome: " + getNome());
		System.out.println("Salario: "+ getSalario());
	}
	
	private String getNome() {
		return nome;
	}
	
	protected double getSalario() {
		return salario;
	}
	
	private void setSalario(double salario) {
		this.salario = salario;
	}
	private void setNome(String nome) {
		this.nome = nome;
	}

}
