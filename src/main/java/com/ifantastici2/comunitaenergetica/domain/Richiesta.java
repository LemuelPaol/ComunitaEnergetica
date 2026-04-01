package com.ifantastici2.comunitaenergetica.domain;

/*
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class Richiesta {
    private Integer id;
    private TipoRichiesta tipoRichiesta;
    private String domanda;
    private String risposta;

    private Membro membro;
    private CER cer;




    public Integer getId() {
        return this.id;
    }


    public void setId(Integer id) {
        this.id = id;
    }


    public TipoRichiesta getTipoRichiesta() {
        return this.tipoRichiesta;
    }

    
    public void setTipoRichiesta(TipoRichiesta tipoRichiesta) {
        this.tipoRichiesta = tipoRichiesta;
    }


    public String getDomanda() {
        return this.domanda;
    }


    public void setDomanda(String domanda) {
        this.domanda = domanda;
    }


    public String getRisposta() {
        return this.risposta;
    }

    
    public void setRisposta(String risposta) {
        this.risposta = risposta;
    }


    public Membro getMembro() {
        return this.membro;
    }


    public void setMembro(Membro membro) {
        this.membro = membro;
    }

    
    public CER getCer() {
        return this.cer;
    }


    public void setCer(CER cer) {
        this.cer = cer;
    }
}
