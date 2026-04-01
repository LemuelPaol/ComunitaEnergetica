package com.ifantastici2.comunitaenergetica.domain;

import java.util.List;
import java.util.ArrayList;

/*
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class Utente extends Membro {
    private double limiteConsumo;
    private TipoUtente tipoUtente;

    private SensibilizzazioneEnergetica sensibilizzazioneEnergetica;
    private MonitoraggioEnergetico monitoraggioEnergetico;
    private List<Bolletta> bollette = new ArrayList<>();
    private List<SistemaAccumuloRiservato> sistemiAccumuloRiservati = new ArrayList<>();




    public double getLimiteConsumo() {
        return this.limiteConsumo;
    }


    public void setLimiteConsumo(double limiteConsumo) {
        this.limiteConsumo = limiteConsumo;
    }


    public TipoUtente getTipoUtente() {
        return this.tipoUtente;
    }

    
    public void setTipoUtente(TipoUtente tipoUtente) {
        this.tipoUtente = tipoUtente;
    }


    public SensibilizzazioneEnergetica getSensibilizzazioneEnergetica() {
        return this.sensibilizzazioneEnergetica;
    }


    public void setSensibilizzazioneEnergetica(SensibilizzazioneEnergetica sensibilizzazioneEnergetica) {
        this.sensibilizzazioneEnergetica = sensibilizzazioneEnergetica;
    }


    public MonitoraggioEnergetico getMonitoraggioEnergetico() {
        return this.monitoraggioEnergetico;
    }


    public void setMonitoraggioEnergetico(MonitoraggioEnergetico monitoraggioEnergetico) {
        this.monitoraggioEnergetico = monitoraggioEnergetico;
    }


    public List<Bolletta> getBollette() {
        return this.bollette;
    }


    public void setBollette(List<Bolletta> bollette) {
        this.bollette = bollette;
    }


    public List<SistemaAccumuloRiservato> getSistemiAccumuloRiservati() {
        return this.sistemiAccumuloRiservati;
    }

    
    public void setSistemiAccumuloRiservati(List<SistemaAccumuloRiservato> sistemiAccumuloRiservati) {
        this.sistemiAccumuloRiservati = sistemiAccumuloRiservati;
    }
}
