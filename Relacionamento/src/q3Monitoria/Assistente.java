package q3Monitoria;

public class Assistente extends Funcionario {
	
	private String matricula;

	public Assistente(String nome, double salario, String matricula) {
		super(nome, salario);
		setMatricula(matricula);
	}
	
	@Override
	public void exibeDados() {
		super.exibeDados();
		System.out.println( "Matrícula: " + getMatricula());
	}
	
	protected String getMatricula() {
		return matricula;
	}
	
	private void setMatricula(String matricula) {
		this.matricula = matricula;
	}

}
