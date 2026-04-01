package com.ifantastici2.comunitaenergetica.domain;

/*
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class ComponenteEsterna {
    private double parametriIncentivi;
    private double parametriConsumi;

    private Database database;




    public double getParametriIncentivi() {
        return this.parametriIncentivi;
    }


    public void setParametriIncentivi(double parametriIncentivi) {
        this.parametriIncentivi = parametriIncentivi;
    }


    public double getParametriConsumi() {
        return this.parametriConsumi;
    }


    public void setParametriConsumi(double parametriConsumi) {
        this.parametriConsumi = parametriConsumi;
    }


    public Database getDatabase() {
        return this.database;
    }


    public void setDatabase(Database database) {
        this.database = database;
    }


    public void calcolaValori() {}
}