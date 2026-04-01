package com.ifantastici2.comunitaenergetica.controller;

import java.net.URL;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Random;
import java.util.ResourceBundle;
import com.ifantastici2.comunitaenergetica.business.BusinessException;
import com.ifantastici2.comunitaenergetica.business.CERService;
import com.ifantastici2.comunitaenergetica.business.impl.ram.RAMCERServiceImpl;
import com.ifantastici2.comunitaenergetica.domain.Amministratore;
import com.ifantastici2.comunitaenergetica.domain.Membro;
import com.ifantastici2.comunitaenergetica.domain.Utente;
import com.ifantastici2.comunitaenergetica.view.ViewDispatcher;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;

/*
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class DashboardController implements Initializable, DataInitializable<Membro> {
    @FXML
    private Label saluto;
    @FXML
    private ImageView cerImmagine; // Solo per l'amministratore.
    @FXML
    private ImageView impiantiImmagine; // Solo per l'amministratore.
    @FXML
    private ImageView consumoCERImmagine; // Solo per l'amministratore.
    @FXML
    private Label primaIndicazioneCER; // Solo per l'amministratore.
    @FXML
    private Label secondaIndicazioneCER; // Solo per l'amministratore.
    @FXML
    private Label indicazioneImpianti; // Solo per l'amministratore.
    @FXML
    private Label indicazioneConsumoCER; // Solo per l'amministratore.
    @FXML
    private Label numeroCER; // Solo per l'amministratore.
    @FXML
    private Label nomeCER; // Solo per l'utente (facente parte di una CER).
    @FXML
    private ImageView consumoImmagine; // Solo per l'utente (facente parte di una CER).
    @FXML
    private ImageView produzioneImmagine; // Solo per l'utente (facente parte di una CER).
    @FXML
    private Label indicazioneConsumo; // Solo per l'utente (facente parte di una CER).
    @FXML
    private Label indicazioneProduzione; // Solo per l'utente (facente parte di una CER).
    @FXML
    private Label consumo; // Solo per l'utente (facente parte di una CER).
    @FXML
    private Label produzione; // Solo per l'utente (facente parte di una CER).

    private CERService cerService;
    private ViewDispatcher dispatcher;




    public DashboardController() {
        cerService = new RAMCERServiceImpl();
        dispatcher = ViewDispatcher.getInstance();
    }


    @Override
    public void initialize(URL location, ResourceBundle resources) {}

    
    @Override
    public void initializeData(Membro membro) {
        if (membro instanceof Utente) {
            Utente utente = (Utente) membro;
            saluto.setText("Benvenuto, " + utente.getNome() + " " + utente.getCognome() + "!");

            // Questo "if" viene eseguito solo se il membro fa parte di una CER.
            if (membro.getComunitaEnergetica() != null) {
                nomeCER.setVisible(true);
                nomeCER.setText(membro.getComunitaEnergetica().getNome());

                consumoImmagine.setVisible(true);
                produzioneImmagine.setVisible(true);

                indicazioneConsumo.setVisible(true);
                indicazioneProduzione.setVisible(true);

                consumo.setVisible(true);
                produzione.setVisible(true);

                consumo.setText(generaNumeroCasuale(0, 150) + " KWh");
                produzione.setText(generaNumeroCasuale(0, 150) + " KWh");
            }
        }

        if (membro instanceof Amministratore) {
            Amministratore amministratore = (Amministratore) membro;
            saluto.setText("Benvenuto, " + amministratore.getNome() + "!");
            cerImmagine.setVisible(true);
            primaIndicazioneCER.setVisible(true);
            secondaIndicazioneCER.setVisible(true);
            numeroCER.setVisible(true);

            try {
                numeroCER.setText(Integer.toString(cerService.findAllCER().size()));
                if (cerService.findAllCER().size() == 1) {
                    secondaIndicazioneCER.setText("COMUNITÀ ENERGETICA");
                }
                else {
                    secondaIndicazioneCER.setText("COMUNITÀ ENERGETICHE");
                }

                if (cerService.findAllCER().size() >= 1) {
                    impiantiImmagine.setVisible(true);
                    consumoCERImmagine.setVisible(true);
                    indicazioneImpianti.setVisible(true);
                    indicazioneConsumoCER.setVisible(true);

                    // E in particolare...
                    if (cerService.findAllCER().size() == 1) {
                        indicazioneConsumoCER.setText("LA COMUNITÀ STA CONSUMANDO ENERGIA CORRETTAMENTE");
                    }
                    else {
                        indicazioneConsumoCER.setText("LE COMUNITÀ STANNO CONSUMANDO ENERGIA CORRETTAMENTE");
                    }
                }
            } catch (BusinessException e) {
                dispatcher.renderError(e);
            }
        }
    }


    // Metodo che permette di generare un numero random sotto forma di stringa, specificando in input un range (intervallo) di valori.
    public String generaNumeroCasuale(double minimo, double massimo) {
        double min = minimo;
        double max = massimo;
        Random random = new Random();

        double numeroGenerato = (random.nextDouble() * (max - min)) + min;

        NumberFormat formatter = new DecimalFormat("#0.00");     
        String numeroFormattato = formatter.format(numeroGenerato);

        String risultato = "";
        // Se massimo è diverso da 100 (produzione e consumo) allora il risultato sarà un numero decimale.
        if (massimo != 100) {
            risultato = numeroFormattato;
        }
        else {
            // Altrimenti, se è uguale a 100 (batteria) il risultato sarà un numero intero.
            boolean finito = false;
            for(int i = 0; i < numeroFormattato.length() && !finito; i++) {
                if (numeroFormattato.charAt(i) != ',') {
                    risultato = risultato + numeroFormattato.charAt(i);
                }
                else {
                    finito = true;
                }
            }
        }
        return risultato;
    }
}