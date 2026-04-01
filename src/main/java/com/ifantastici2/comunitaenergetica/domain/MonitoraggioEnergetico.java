package com.ifantastici2.comunitaenergetica.domain;

import java.util.List;
import java.util.ArrayList;

/*
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class MonitoraggioEnergetico {
    private double energiaProdotta;
    private double energiaConsumata;
    private double stimaCosti;

    private SistemaAccumuloGeneralizzato sistemaAccumuloGeneralizzato;
    private List<Utente> utenti = new ArrayList<>();




    public double getEnergiaProdotta() {
        return this.energiaProdotta;
    }


    public void setEnergiaProdotta(double energiaProdotta) {
        this.energiaProdotta = energiaProdotta;
    }


    public double getEnergiaConsumata() {
        return this.energiaConsumata;
    }


    public void setEnergiaConsumata(double energiaConsumata) {
        this.energiaConsumata = energiaConsumata;
    }


    public double getStimaCosti() {
        return this.stimaCosti;
    }


    public void setStimaCosti(double stimaCosti) {
        this.stimaCosti = stimaCosti;
    }


    public SistemaAccumuloGeneralizzato getSistemaAccumuloGeneralizzato() {
        return this.sistemaAccumuloGeneralizzato;
    }


    public void setSistemaAccumuloGeneralizzato(SistemaAccumuloGeneralizzato sistemaAccumuloGeneralizzato) {
        this.sistemaAccumuloGeneralizzato = sistemaAccumuloGeneralizzato;
    }


    public List<Utente> getUtenti() {
        return this.utenti;
    }


    public void setUtenti(List<Utente> utenti) {
        this.utenti = utenti;
    }


    public void visualizzaDati() {}
}
