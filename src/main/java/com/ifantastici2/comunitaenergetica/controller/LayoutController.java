package com.ifantastici2.comunitaenergetica.controller;

import java.net.URL;
import java.util.ResourceBundle;
import com.ifantastici2.comunitaenergetica.domain.Amministratore;
import com.ifantastici2.comunitaenergetica.domain.Membro;
import com.ifantastici2.comunitaenergetica.domain.Utente;
import com.ifantastici2.comunitaenergetica.view.ViewDispatcher;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;

/*
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class LayoutController implements Initializable, DataInitializable<Membro> {
    @FXML
    private VBox menuBar;
    @FXML
    private Label tipoMembro;
    @FXML
    private ImageView uscita;

    private static final MenuElement[] MENU_AMMINISTRATORE = {
            new MenuElement("Dashboard", "dashboard", "file:src/main/resources/immagini/home.png"),
            new MenuElement("Gestione delle CER", "gestioneCER", "file:src/main/resources/immagini/cer.png"),
            new MenuElement("Consumi e incentivi", "consumiIncentivi", "file:src/main/resources/immagini/consumiIncentivi.png")
    };
    private static final MenuElement[] MENU_UTENTE = {
            new MenuElement("Dashboard", "dashboard", "file:src/main/resources/immagini/home.png"),
            new MenuElement("La mia CER", "noCER", "file:src/main/resources/immagini/cer.png"),
            new MenuElement("I miei consumi", "noCER", "file:src/main/resources/immagini/consumiIncentivi.png"),
            new MenuElement("Le mie richieste", "noCER", "file:src/main/resources/immagini/richieste.png"),
            new MenuElement("Punti e premi", "noCER", "file:src/main/resources/immagini/puntiPremi.png"),
            new MenuElement("I miei impianti", "noCER", "file:src/main/resources/immagini/impianti.png")
    };
    private Membro membro;
    private ViewDispatcher dispatcher;




    public LayoutController() {
        dispatcher = ViewDispatcher.getInstance();
    }


    @Override
    public void initialize(URL location, ResourceBundle resources) {}


    @Override
    public void initializeData(Membro membro) {
        this.membro = membro;

        if (membro instanceof Amministratore) {
            for (MenuElement menu : MENU_AMMINISTRATORE) {
                tipoMembro.setText("Amministratore");
                menuBar.getChildren().add(createButton(menu));
            }
        }

        if (membro instanceof Utente) {
            for (MenuElement menu : MENU_UTENTE) {
                Utente utente = (Utente) membro;
                tipoMembro.setText(utente.getNome() + " " + utente.getCognome());
                menuBar.getChildren().add(createButton(menu));
            }
        }
    }


    private Button createButton(MenuElement viewItem) {
        Button button = new Button(" " + viewItem.getNome());
        button.setGraphic(new ImageView(viewItem.getIcona()));
        button.setOnAction((ActionEvent event) -> {
            /* Solo per l'utente: rendiamo dinamico il pulsante della voce di menù chiamato "La mia CER". Se nel momento in cui il membro è un utente
               (membro instanceof Utente), il nome della voce di menù si chiama "La mia CER" e fa parte di una comunità, premendo il pulsante "La mia
               CER" viene mostrata la vista chiamata "homeCER.fxml"; se, invece, il membro comunque è un utente, il nome della voce di menù si chiama
               "La mia CER" e "non" fa parte di una comunità, premendo il pulsante "La mia CER" viene mostrata la vista chiamata "noCER.fxml". */
            if (membro instanceof Utente && viewItem.getNome().equals("La mia CER") && membro.getComunitaEnergetica() != null) {
                viewItem.setVista("homeCER");
            } else if (membro instanceof Utente && viewItem.getNome().equals("La mia CER") && membro.getComunitaEnergetica() == null) {
                viewItem.setVista("noCER");
            }

            // Stesso comportamento dell'if-else precedente.
            if (membro instanceof Utente && viewItem.getNome().equals("I miei consumi") && membro.getComunitaEnergetica() != null) {
                viewItem.setVista("bollette");
            } else if (membro instanceof Utente && viewItem.getNome().equals("I miei consumi") && membro.getComunitaEnergetica() == null) {
                viewItem.setVista("noCER");
            }

            // Stesso comportamento dell'if-else precedente.
            if (membro instanceof Utente && viewItem.getNome().equals("Le mie richieste") && membro.getComunitaEnergetica() != null) {
                viewItem.setVista("richieste");
            } else if (membro instanceof Utente && viewItem.getNome().equals("Le mie richieste") && membro.getComunitaEnergetica() == null) {
                viewItem.setVista("noCER");
            }

            // Stesso comportamento dell'if-else precedente.
            if (membro instanceof Utente && viewItem.getNome().equals("Punti e premi") && membro.getComunitaEnergetica() != null) {
                viewItem.setVista("puntiPremi");
            } else if (membro instanceof Utente && viewItem.getNome().equals("Punti e premi") && membro.getComunitaEnergetica() == null) {
                viewItem.setVista("noCER");
            }

            // Stesso comportamento dell'if-else precedente.
            if (membro instanceof Utente && viewItem.getNome().equals("I miei impianti") && membro.getComunitaEnergetica() != null) {
                viewItem.setVista("impianti");
            } else if (membro instanceof Utente && viewItem.getNome().equals("I miei impianti") && membro.getComunitaEnergetica() == null) {
                viewItem.setVista("noCER");
            }
            
            dispatcher.renderView(viewItem.getVista(), membro);
        });

        return button;
    }

    
    @FXML
    public void uscitaAction(MouseEvent event) {
        dispatcher.esci();
    }
}