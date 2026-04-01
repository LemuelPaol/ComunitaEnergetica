package com.ifantastici2.comunitaenergetica.domain;

import java.util.List;
import java.util.ArrayList;

/*
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class SistemaAccumulo {
    private Integer id;
    private int statoBatteria;

    private Amministratore amministratore;
    private List<Sensore> sensori = new ArrayList<>();




    public Integer getId() {
        return this.id;
    }


    public void setId(Integer id) {
        this.id = id;
    }


    public int getStatoBatteria() {
        return this.statoBatteria;
    }


    public void setStatoBatteria(int statoBatteria) {
        this.statoBatteria = statoBatteria;
    }


    public Amministratore getAmministratore() {
        return this.amministratore;
    }


    public void setAmministratore(Amministratore amministratore) {
        this.amministratore = amministratore;
    }


    public List<Sensore> getSensori() {
        return this.sensori;
    }


    public void setSensori(List<Sensore> sensori) {
        this.sensori = sensori;
    }


    public void visualizzaInformazioni() {}
}
