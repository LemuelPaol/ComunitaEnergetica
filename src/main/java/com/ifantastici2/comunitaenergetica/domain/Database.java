package com.ifantastici2.comunitaenergetica.domain;

import java.util.List;
import java.util.ArrayList;

/*
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class Database {
    private String nome;

    private List<Membro> membri = new ArrayList<>();
    private ComponenteEsterna componenteEsterna;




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


    public ComponenteEsterna getComponenteEsterna() {
        return this.componenteEsterna;
    }


    public void setComponenteEsterna(ComponenteEsterna componenteEsterna) {
        this.componenteEsterna = componenteEsterna;
    }


    public void ottieniDati() {}


    public void salvataggioDati() {}
}
