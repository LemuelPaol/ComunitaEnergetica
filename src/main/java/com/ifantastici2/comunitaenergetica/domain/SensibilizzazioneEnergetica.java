package com.ifantastici2.comunitaenergetica.domain;

import java.util.List;
import java.util.ArrayList;

/*
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class SensibilizzazioneEnergetica {
    private int punti;
    private double premi;

    private List<Utente> utenti = new ArrayList<>();
    private List<SistemaAccumuloRiservato> sistemiAccumuloRiservati = new ArrayList<>();




    public int getPunti() {
        return this.punti;
    }


    public void setPunti(int punti) {
        this.punti = punti;
    }


    public double getPremi() {
        return this.premi;
    }


    public void setPremi(double premi) {
        this.premi = premi;
    }


    public List<Utente> getUtenti() {
        return this.utenti;
    }


    public void setUtenti(List<Utente> utenti) {
        this.utenti = utenti;
    }


    public List<SistemaAccumuloRiservato> getSistemiAccumuloRiservati() {
        return this.sistemiAccumuloRiservati;
    }


    public void setSistemiAccumuloRiservati(List<SistemaAccumuloRiservato> sistemiAccumuloRiservati) {
        this.sistemiAccumuloRiservati = sistemiAccumuloRiservati;
    }


    public void visualizzaInformazioni() {}
}
