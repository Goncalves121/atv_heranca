package br.edu.fatecpg.heranca.model;

public interface IAutenticavel {
	 boolean login(String usuario, String senha);
	    void logout();
}
