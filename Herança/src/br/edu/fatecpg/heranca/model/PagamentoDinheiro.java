package br.edu.fatecpg.heranca.model;

public class PagamentoDinheiro implements IPagamento {
	    private double valor;
	    private static final double DESCONTO = 0.10;

	    public PagamentoDinheiro(double valor) {
	        this.valor = valor;
	    }

	    @Override
	    public double calcularPagamento() {
	        return valor - (valor * DESCONTO);
	    }

	    @Override
	    public String emitirRecibo() {
	        return "\n--- Recibo Dinheiro ---\n"
	             + "Valor original : R$ " + valor + "\n"
	             + "Desconto (10%) : R$ " + (valor * DESCONTO) + "\n"
	             + "Total pago     : R$ " + calcularPagamento();
	    }
	}


