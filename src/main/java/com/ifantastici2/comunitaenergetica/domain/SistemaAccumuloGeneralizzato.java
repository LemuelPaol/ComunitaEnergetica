package com.ifantastici2.comunitaenergetica.domain;

/*
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class SistemaAccumuloGeneralizzato extends SistemaAccumulo {
    private MonitoraggioEnergetico monitoraggioEnergetico;




    public MonitoraggioEnergetico getMonitoraggioEnergetico() {
        return this.monitoraggioEnergetico;
    }

    
    public void setMonitoraggioEnergetico(MonitoraggioEnergetico monitoraggioEnergetico) {
        this.monitoraggioEnergetico = monitoraggioEnergetico;
    }
}
