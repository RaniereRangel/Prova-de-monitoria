package q4Monitoria;

public class Funcionario extends Pessoa{
	
	private String matricula;
	private String dataAdmissao;
	private double salario;
	

	public Funcionario(String nome, String CPF, String dataNascimento, String matricula, String dataAdmissao, double salario) {
		super(nome, CPF, dataNascimento);
		setMatricula(matricula);
		setDataAdmissao(dataAdmissao);
		setSalario(salario);
		
	}
	
	public void mostrarFuncinario() {
		mostrarPessoa();
		System.out.println("Matrícula: " + getMatricula() );
		System.out.println("Data de admissão: " + getDataAdmissao());
		System.out.println("Salário: " + getSalario());
	}
	
	private void setMatricula(String matricula) {
		this.matricula = matricula;
	}
	
	private void setDataAdmissao(String dataAdmissao) {
		this.dataAdmissao = dataAdmissao;
	}
	
	private void setSalario(double salario) {
		this.salario = salario;
	}
	
	protected String getMatricula() {
		return matricula;
	}
	
	protected String getDataAdmissao() {
		return dataAdmissao;
	}
	
	protected double getSalario() {
		return salario;
	}

}
