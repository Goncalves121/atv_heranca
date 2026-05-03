package br.edu.fatecpg.heranca.model;

public class Gerente implements IFuncionario{
	    private String nome;
	    private double salario;
	    private String departamento;

	    public Gerente(String nome, double salario, String departamento) {
	        this.nome         = nome;
	        this.salario      = salario;
	        this.departamento = departamento;
	    }

	    @Override
	    public String getNome() { return nome; }

	    @Override
	    public double getSalario() { return salario; }

	    @Override
	    public void baterPonto() {
	        System.out.println("Gerente " + nome + " bateu o ponto.");
	    }

	    @Override
	    public void exibirDados() {
	        System.out.println("--- Gerente ---");
	        System.out.println("Nome        : " + nome);
	        System.out.println("Salario     : R$ " + salario);
	        System.out.println("Departamento: " + departamento);
	    }

	    // Metodo especifico
	    public void fecharCaixa() {
	        System.out.println("Gerente " + nome + " fechou o caixa do departamento: " + departamento);
	    }

		@Override
		public double calcularPagamento() {
			// TODO Auto-generated method stub
			return 0;
		}
	}

