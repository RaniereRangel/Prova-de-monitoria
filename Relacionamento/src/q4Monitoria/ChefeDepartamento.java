package q4Monitoria;

public class ChefeDepartamento extends Funcionario {
	
	private String departamento;
	private String dataPromoção;
	private double gratificação;

	public ChefeDepartamento(String nome, String CPF, String dataNascimento, String matricula, String dataAdmissao,
			double salario, String departamento, String dataPromoção, double gratificação) {
		super(nome, CPF, dataNascimento, matricula, dataAdmissao, salario);
		setDepartamento(departamento);
		setDataPromoção(dataPromoção);
		setGratificação(gratificação);
	}
	
	public void mostrarChefeDepartamento() {
		mostrarFuncinario();
		System.out.println("Departamento: " + getDepartamento() );
		System.out.println("Data de promoção: " + getDataPromoção());
		System.out.println("Gratificação: " + getGratificação());
	}
	
	private void setDepartamento(String departamento) {
		this.departamento = departamento;
	}
	
	private void setDataPromoção(String dataPromoção) {
		this.dataPromoção = dataPromoção;
	}
	
	private void setGratificação(double gratificação) {
		this.gratificação = gratificação;
	}

	protected String getDepartamento() {
		return departamento;
	}
	protected String getDataPromoção() {
		return dataPromoção;
	}
	protected double getGratificação() {
		return gratificação;
	}
	

}
