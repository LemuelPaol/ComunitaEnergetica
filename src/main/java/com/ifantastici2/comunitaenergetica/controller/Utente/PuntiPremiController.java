package com.ifantastici2.comunitaenergetica.controller.Utente;

import java.net.URL;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Random;
import java.util.ResourceBundle;
import com.ifantastici2.comunitaenergetica.controller.DataInitializable;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;

/*
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class PuntiPremiController implements Initializable, DataInitializable<Object> {
    @FXML
    private Label numeroPunti;
    @FXML
    private Label totaleGuadagnato;




    @Override
    public void initialize(URL location, ResourceBundle resources) {
        numeroPunti.setText(generaNumeroCasuale(0, 1000) + " punti");
        totaleGuadagnato.setText(generaNumeroCasuale(0, 100) + " €");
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
        // Se massimo è diverso da 1000 (totale guadagnato) allora il risultato sarà un numero decimale.
        if (massimo != 1000) {
            risultato = numeroFormattato;
        }
        else {
            // Altrimenti, se è uguale a 100 (numero di punti) il risultato sarà un numero intero.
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
