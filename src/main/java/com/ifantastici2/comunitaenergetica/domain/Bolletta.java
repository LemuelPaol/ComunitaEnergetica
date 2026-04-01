package com.ifantastici2.comunitaenergetica.domain;

import java.time.LocalDate;

/*
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class Bolletta {
    private Integer id;
    private double costo;
    private LocalDate dataFatturazione;
    private boolean pagato;

    
    private Utente utente;
    private CER cer;




    public Integer getId() {
        return this.id;
    }


    public void setId(Integer id) {
        this.id = id;
    }


    public double getCosto() {
        return this.costo;
    }


    public void setCosto(double costo) {
        this.costo = costo;
    }


    public LocalDate getDataFatturazione() {
        return this.dataFatturazione;
    }


    public void setDataFatturazione(LocalDate dataFatturazione) {
        this.dataFatturazione = dataFatturazione;
    }


    public boolean isPagato() {
        return this.pagato;
    }


    public boolean getPagato() {
        return this.pagato;
    }


    public void setPagato(boolean pagato) {
        this.pagato = pagato;
    }
    

    public Utente getUtente() {
        return this.utente;
    }


    public void setUtente(Utente utente) {
        this.utente = utente;
    }


    public CER getCer() {
        return this.cer;
    }


    public void setCer(CER cer) {
        this.cer = cer;
    }


    public void visualizzaDati() {}
}
