package com.ifantastici2.comunitaenergetica.controller;

/*
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class MenuElement {
	private String nome;
	private String vista;
	private String icona;




	public MenuElement(String nome, String vista, String icona) {
		super();
		this.nome = nome;
		this.vista = vista;
		this.icona = icona;
	}


	public String getNome() {
		return nome;
	}


	public void setNome(String nome) {
		this.nome = nome;
	}


	public String getVista() {
		return vista;
	}


	public void setVista(String vista) {
		this.vista = vista;
	}


	public String getIcona() {
		return icona;
	}

	
	public void setIcona(String icona) {
		this.icona = icona;
	}
}