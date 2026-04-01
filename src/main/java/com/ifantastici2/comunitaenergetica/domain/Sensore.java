package com.ifantastici2.comunitaenergetica.domain;

/*
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class Sensore {
    private Integer id;
    private String stato;

    private SistemaAccumulo sistemaAccumulo;
    private Database database;




    public Integer getId() {
        return this.id;
    }


    public void setId(Integer id) {
        this.id = id;
    }


    public String getStato() {
        return this.stato;
    }


    public void setStato(String stato) {
        this.stato = stato;
    }


    public SistemaAccumulo getSistemaAccumulo() {
        return this.sistemaAccumulo;
    }


    public void setSistemaAccumulo(SistemaAccumulo sistemaAccumulo) {
        this.sistemaAccumulo = sistemaAccumulo;
    }


    public Database getDatabase() {
        return this.database;
    }


    public void setDatabase(Database database) {
        this.database = database;
    }


    public void scriviDatiSuDB() {}
}
