package br.edu.fatecpg.heranca.model;

public class Faxineiro implements IFuncionario {
	    private String nome;
	    private double salario;
	    private String turno;

	    public Faxineiro(String nome, double salario, String turno) {
	        this.nome    = nome;
	        this.salario = salario;
	        this.turno   = turno;
	    }

	    @Override
	    public String getNome() { return nome; }

	    @Override
	    public double getSalario() { return salario; }

	    @Override
	    public void baterPonto() {
	        System.out.println("Faxineiro " + nome + " Não bateu o ponto.");
	    }

	    @Override
	    public void exibirDados() {
	        System.out.println("--- Faxineiro ---");
	        System.out.println("Nome   : " + nome);
	        System.out.println("Salario: R$ " + salario);
	        System.out.println("Turno  : " + turno);
	    }

	    // Metodo especifico
	    public void solicitarMaterial(String material) {
	        System.out.println("Faxineiro " + nome + " solicitou: " + material);
	    }

		@Override
		public double calcularPagamento() {
			// TODO Auto-generated method stub
			return 0;
		}
	}

