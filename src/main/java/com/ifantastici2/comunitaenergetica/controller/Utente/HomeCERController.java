package com.ifantastici2.comunitaenergetica.controller.Utente;

import java.net.URL;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.List;
import java.util.Random;
import java.util.ResourceBundle;
import com.ifantastici2.comunitaenergetica.business.BusinessException;
import com.ifantastici2.comunitaenergetica.business.MembroService;
import com.ifantastici2.comunitaenergetica.business.impl.ram.RAMMembroServiceImpl;
import com.ifantastici2.comunitaenergetica.controller.DataInitializable;
import com.ifantastici2.comunitaenergetica.domain.Utente;
import com.ifantastici2.comunitaenergetica.view.ViewDispatcher;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;

/*
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class HomeCERController implements Initializable, DataInitializable<Utente> {
    @FXML
    private Label nomeCER;
    @FXML
    private Label percentualeSistemaAccumuloGeneralizzato;
    @FXML
    private Label numeroPunti;
    @FXML
    private Label numeroMembriCER;

    private MembroService membroService;
    private ViewDispatcher dispatcher;




    public HomeCERController() {
        membroService = new RAMMembroServiceImpl();
        dispatcher = ViewDispatcher.getInstance();
    }


    @Override
    public void initialize(URL location, ResourceBundle resources) {}


    @Override
    public void initializeData(Utente utente) {
        nomeCER.setText(utente.getComunitaEnergetica().getNome().toUpperCase());
        percentualeSistemaAccumuloGeneralizzato.setText(generaNumeroCasuale(0, 100) + "%");
        numeroPunti.setText(generaNumeroCasuale(0, 1000) + " punti");
        
        try {
            List<Utente> membriCER = membroService.findAllUtentiByCER(utente.getComunitaEnergetica());
            numeroMembriCER.setText(Integer.toString(membriCER.size()));
        } catch (BusinessException e) {
            dispatcher.renderError(e);
        }
    }


    // Metodo che permette di generare un numero intero random sotto forma di stringa, specificando in input un range (intervallo) di valori.
    public String generaNumeroCasuale(double minimo, double massimo) {
        double min = minimo;
        double max = massimo;
        Random random = new Random();

        double numeroGenerato = (random.nextDouble() * (max - min)) + min;

        NumberFormat formatter = new DecimalFormat("#0.00");   
        String numeroFormattato = formatter.format(numeroGenerato);

        String risultato = "";
        boolean finito = false;
        for(int i = 0; i < numeroFormattato.length() && !finito; i++) {
            if (numeroFormattato.charAt(i) != ',') {
                risultato = risultato + numeroFormattato.charAt(i);
            }
            else {
                finito = true;
            }
        }
        return risultato;
    }
}
