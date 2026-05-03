package br.edu.fatecpg.heranca.model;

public class Vendedor implements IFuncionario {
	    private String nome;
	    private double salario;
	    private double comissao;

	    public Vendedor(String nome, double salario, double comissao) {
	        this.nome     = nome;
	        this.salario  = salario;
	        this.comissao = comissao;
	    }

	    @Override
	    public String getNome() { return nome; }

	    @Override
	    public double getSalario() { return salario; }

	    @Override
	    public void baterPonto() {
	        System.out.println("Vendedor " + nome + " bateu o ponto.");
	    }

	    public void exibirDados() {
	        System.out.println("--- Vendedor ---");
	        System.out.println("Nome     : " + nome);
	        System.out.println("Salario  : R$ " + salario);
	        System.out.println("Comissao : " + comissao + "%");
	    }

	    // Metodo especifico
	    public void realizarVenda(String produto, double valor) {
	        double valorComissao = valor * (comissao / 100);
	        System.out.println("Vendedor " + nome + " vendeu: " + produto);
	        System.out.println("Valor da venda   : R$ " + valor);
	        System.out.println("Comissao recebida: R$ " + valorComissao);
	    }

		public double calcularPagamento() {
			// TODO Auto-generated method stub
			return 0;
		}
	}

