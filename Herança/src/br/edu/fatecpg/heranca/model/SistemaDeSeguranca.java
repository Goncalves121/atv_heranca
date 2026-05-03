package br.edu.fatecpg.heranca.model;

public class SistemaDeSeguranca implements IAutenticavel {
	    private final String USUARIO_CORRETO = "admin";
	    private final String SENHA_CORRETA   = "1234";
	    private boolean autenticado = false;

	    @Override
	    public boolean login(String usuario, String senha) {
	        if (usuario.equals(USUARIO_CORRETO) && senha.equals(SENHA_CORRETA)) {
	            autenticado = true;
	            System.out.println("Login realizado! Bem-vindo, " + usuario + "!");
	            return true;
	        } else {
	            System.out.println("Usuario ou senha incorretos. Tente novamente.");
	            return false;
	        }
	    }

	    @Override
	    public void logout() {
	        if (autenticado) {
	            autenticado = false;
	            System.out.println("Logout realizado! Ate logo.");
	        } else {
	            System.out.println("Nenhum usuario autenticado.");
	        }
	    }

	    public boolean isAutenticado() { return autenticado; }
	}

