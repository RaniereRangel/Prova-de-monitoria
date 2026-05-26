package q3Monitoria;

public class Main {
	public static void main(String[] args) {
		Funcionario f1 = new Funcionario("Carlos", 2500.0);

		Assistente a1 = new Assistente("Maria", 3200.0, "321654987");

		Tecnico t1 = new Tecnico("João", 4000.0, "123654789", 800.0);

		Administrativo adm1 = new Administrativo("Ana",3500.0,"369852147","Noite");
		
		f1.exibeDados();
		f1.addAumento(100);
		f1.exibeDados();
		System.out.println(f1.ganhoAnual());
		System.out.println();
		
		a1.exibeDados();
		a1.addAumento(100);
		a1.exibeDados();
		System.out.println(a1.ganhoAnual());
		System.out.println();
		
		t1.exibeDados();
		t1.addAumento(100);
		t1.exibeDados();
		System.out.println(t1.ganhoAnual());
		System.out.println("");
		
		adm1.exibeDados();
		adm1.addAumento(100);
		adm1.exibeDados();
		System.out.println(adm1.ganhoAnual());
	}
	

}
