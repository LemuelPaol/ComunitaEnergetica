package com.ifantastici2.comunitaenergetica.domain;

import java.util.ArrayList;
import java.util.List;

/*
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class Membro {
    private Integer id;
    private String nome;
    private String cognome;
    private String username;
    private String password;

    private List<Richiesta> richieste = new ArrayList<>();
    private CER comunitaEnergetica;
    private Database database;




    public Integer getId() {
        return this.id;
    }


    public void setId(Integer id) {
        this.id = id;
    }


    public String getNome() {
        return this.nome;
    }


    public void setNome(String nome) {
        this.nome = nome;
    }


    public String getCognome() {
        return this.cognome;
    }


    public void setCognome(String cognome) {
        this.cognome = cognome;
    }


    public String getUsername() {
        return this.username;
    }


    public void setUsername(String username) {
        this.username = username;
    }


    public String getPassword() {
        return this.password;
    }


    public void setPassword(String password) {
        this.password = password;
    }


    public List<Richiesta> getRichieste() {
        return this.richieste;
    }


    public void setRichieste(List<Richiesta> richieste) {
        this.richieste = richieste;
    }

    
    public CER getComunitaEnergetica() {
        return this.comunitaEnergetica;
    }


    public void setComunitaEnergetica(CER comunitaEnergetica) {
        this.comunitaEnergetica = comunitaEnergetica;
    }


    public Database getDatabase() {
        return this.database;
    }


    public void setDatabase(Database database) {
        this.database = database;
    }


    public void leggiDatiDaDB() {}

    
    public void scriviDatiSuDB() {}
}
