package q4Monitoria;

public class Pessoa {
	private String nome;
	private String CPF;
	private String dataNascimento;
	
	public Pessoa(String nome, String CPF, String dataNascimento) {
		setNome(nome);
		setCPF(CPF);
		setDataNascimento(dataNascimento);
	}
	
	public void mostrarPessoa() {
		System.out.println("Nome: " + getNome() );
		System.out.println("CPF: " + getCPF());
		System.out.println("Data de nascimento: " + getDataNascimento());
	}
	
	private void setNome(String nome) {
		this.nome = nome;
	}
	
	private void setCPF(String cPF) {
		CPF = cPF;
	}
	private void setDataNascimento(String dataNascimento) {
		this.dataNascimento = dataNascimento;
	}
	
	protected String getNome() {
		return nome;
	}
	
	protected String getCPF() {
		return CPF;
	}
	
	protected String getDataNascimento() {
		return dataNascimento;
	}

}
