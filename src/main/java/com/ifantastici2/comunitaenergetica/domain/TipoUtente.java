package com.ifantastici2.comunitaenergetica.domain;

/*
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public enum TipoUtente {
    Privato("Privato"), Impresa("Impresa");
	
	private String tipoUtente;
	


    
	private TipoUtente(String tipoUtente) {
		this.tipoUtente = tipoUtente;
	}
	

	@Override
    public String toString(){
        return tipoUtente;
    }
}
