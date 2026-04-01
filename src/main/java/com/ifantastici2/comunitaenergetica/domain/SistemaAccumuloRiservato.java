package com.ifantastici2.comunitaenergetica.domain;

/*
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class SistemaAccumuloRiservato extends SistemaAccumulo {
    private Utente utente;
    private SensibilizzazioneEnergetica sensibilizzazioneEnergetica;




    public Utente getUtente() {
        return this.utente;
    }


    public void setUtente(Utente utente) {
        this.utente = utente;
    }


    public SensibilizzazioneEnergetica getSensibilizzazioneEnergetica() {
        return this.sensibilizzazioneEnergetica;
    }

    
    public void setSensibilizzazioneEnergetica(SensibilizzazioneEnergetica sensibilizzazioneEnergetica) {
        this.sensibilizzazioneEnergetica = sensibilizzazioneEnergetica;
    }
}
