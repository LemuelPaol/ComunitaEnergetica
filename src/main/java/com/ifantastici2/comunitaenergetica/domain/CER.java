package com.ifantastici2.comunitaenergetica.domain;

import java.util.List;
import java.util.ArrayList;

/*
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class CER {
    private Integer id;
    private String nome;

    private List<Membro> membri = new ArrayList<>();
    private List<Richiesta> richieste = new ArrayList<>();
    private List<Bolletta> bollette = new ArrayList<>();
    private Amministratore amministratore;




    public Integer getId() {
        return this.id;
    }


    public void setId(Integer id) {
        this.id = id;
    }


    public String getNome() {
        return this.nome;
    }


    public void setNome(String nome) {
        this.nome = nome;
    }


    public List<Membro> getMembri() {
        return this.membri;
    }


    public void setMembri(List<Membro> membri) {
        this.membri = membri;
    }


    public List<Richiesta> getRichieste() {
        return this.richieste;
    }


    public void setRichieste(List<Richiesta> richieste) {
        this.richieste = richieste;
    }


    public List<Bolletta> getBollette() {
        return this.bollette;
    }


    public void setBollette(List<Bolletta> bollette) {
        this.bollette = bollette;
    }

    
    public Amministratore getAmministratore() {
        return this.amministratore;
    }


    public void setAmministratore(Amministratore amministratore) {
        this.amministratore = amministratore;
    }


    public void aggiungiMembro() {}


    public void modificaMembro() {}


    public void eliminaMembro() {}


    public void visualizzaMembro() {}
}
