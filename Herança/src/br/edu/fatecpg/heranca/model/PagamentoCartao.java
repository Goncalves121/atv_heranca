package br.edu.fatecpg.heranca.model;

public class PagamentoCartao implements IPagamento {
	    private double valor;
	    private static final double TAXA = 0.05;

	    public PagamentoCartao(double valor) {
	        this.valor = valor;
	    }

	    @Override
	    public double calcularPagamento() {
	        return valor + (valor * TAXA);
	    }

	    @Override
	    public String emitirRecibo() {
	        return "\n--- Recibo Cartao ---\n"
	             + "Valor original : R$ " + valor + "\n"
	             + "Taxa (5%)      : R$ " + (valor * TAXA) + "\n"
	             + "Total pago     : R$ " + calcularPagamento();
	    }
	}

