package com.ifantastici2.comunitaenergetica.domain;

/*
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public enum TipoRichiesta {
    Assistenza("Richiesta di assistenza"), Adesione("Adesione ad una comunità");
	
	private String tipoRichiesta;
	


    
	private TipoRichiesta(String tipoRichiesta) {
		this.tipoRichiesta = tipoRichiesta;
	}
	

	@Override
    public String toString(){
        return tipoRichiesta;
    }
}
