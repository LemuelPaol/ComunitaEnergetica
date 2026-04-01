package com.ifantastici2.comunitaenergetica.domain;

import java.util.List;
import java.util.ArrayList;

/*
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class Amministratore extends Membro {
    private List<CER> comunitaEnergetiche = new ArrayList<>();
    private List<SistemaAccumulo> sistemiAccumulo = new ArrayList<>();




    public List<CER> getComunitaEnergetiche() {
        return this.comunitaEnergetiche;
    }


    public void setComunitaEnergetiche(List<CER> comunitaEnergetiche) {
        this.comunitaEnergetiche = comunitaEnergetiche;
    }


    public List<SistemaAccumulo> getSistemiAccumulo() {
        return this.sistemiAccumulo;
    }


    public void setSistemiAccumulo(List<SistemaAccumulo> sistemiAccumulo) {
        this.sistemiAccumulo = sistemiAccumulo;
    }


    public void aggiungiComunitaEnergetica() {}


    public void modificaComunitaEnergetica() {}


    public void rimuoviComunitaEnergetica() {}


    public void visualizzaComunitaEnergetica() {}
}
