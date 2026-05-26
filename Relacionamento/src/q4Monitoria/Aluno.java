package q4Monitoria;

public class Aluno extends Pessoa {
	
	private String matricula;

	public Aluno(String nome, String CPF, String dataNascimento, String matricula) {
		super(nome, CPF, dataNascimento);
		setMatricula(matricula);
	}
	
	public void mostrarAluno() {
		mostrarPessoa();
		System.out.println("Matricula: " + getMatricula());
	}
	
	private void setMatricula(String matricula) {
		this.matricula = matricula;
	}
	protected String getMatricula() {
		return matricula;
	}
	
}
