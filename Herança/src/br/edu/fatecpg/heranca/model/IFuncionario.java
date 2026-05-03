package br.edu.fatecpg.heranca.model;

//=============================================
//INTERFACE: Funcionario
//=============================================
interface IFuncionario {
 String getNome();
 double getSalario();
 void baterPonto();
 void exibirDados();
 double calcularPagamento(); // relacao com interface Pagamento
}
