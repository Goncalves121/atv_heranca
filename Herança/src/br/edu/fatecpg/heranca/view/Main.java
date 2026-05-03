package br.edu.fatecpg.heranca.view;
import br.edu.fatecpg.heranca.model.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("========== FUNCIONARIOS ==========");
        Gerente   gerente   = new Gerente  ("Kevasso", 5000.00, "Vendas");
        Vendedor  vendedor  = new Vendedor ("Murilo",    2500.00, 10);
        Faxineiro faxineiro = new Faxineiro("Kaycó",   1500.00, "Noturno");

        gerente.exibirDados();   System.out.println();
        vendedor.exibirDados();  System.out.println();
        faxineiro.exibirDados(); System.out.println();

        System.out.println("---------- Ponto ----------");
        gerente.baterPonto();
        vendedor.baterPonto();
        faxineiro.baterPonto();

        System.out.println("\n---------- Especificos ----------");
        gerente.fecharCaixa();
        System.out.println();
        vendedor.realizarVenda("Notebook", 3000.00);
        System.out.println();
        faxineiro.solicitarMaterial("Detergente e Vassoura");

        System.out.println("\n========== PAGAMENTOS ==========");
        PagamentoCartao   pgCartao   = new PagamentoCartao  (100.00);
        PagamentoDinheiro pgDinheiro = new PagamentoDinheiro(100.00);

        System.out.println(pgCartao.emitirRecibo());
        System.out.println(pgDinheiro.emitirRecibo());

        System.out.println("\n========== SISTEMA DE SEGURANCA ==========");
        SistemaDeSeguranca sistema = new SistemaDeSeguranca();

        while (!sistema.isAutenticado()) {
            System.out.print("Usuario: ");
            String usuario = sc.nextLine();
            System.out.print("Senha  : ");
            String senha = sc.nextLine();
            sistema.login(usuario, senha);
        }

        System.out.print("\nDeseja fazer logout? (s/n): ");
        String resposta = sc.nextLine();
        if (resposta.equalsIgnoreCase("s")) {
            sistema.logout();
        }

        sc.close();
    }
}
