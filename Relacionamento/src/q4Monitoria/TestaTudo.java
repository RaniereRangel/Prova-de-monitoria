package q4Monitoria;

public class TestaTudo {
	public static void main(String[] args) {
		Pessoa p = new Pessoa("João", "123.456.789-00", "10/05/1990");
		
		Aluno a = new Aluno("Carlos", "111.222.333-44", "20/11/2005", "852963741" );

		Funcionario f = new Funcionario("Maria", "987.654.321-00", "15/08/1985", "321654897", "01/03/2020", 3500.00);

		

		ChefeDepartamento c = new ChefeDepartamento("Junior", "555.666.777-88", "12/02/1980", "789456123", "10/01/2015", 8000.00, "Computação", "05/06/2022", 2000.00);
		
		p.mostrarPessoa();
		System.out.println();
		
		a.mostrarAluno();
		System.out.println();
		
		f.mostrarFuncinario();
		System.out.println();
		
		c.mostrarChefeDepartamento();
		
		
		
	}

}
