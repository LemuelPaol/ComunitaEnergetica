package com.ifantastici2.comunitaenergetica.controller.Amministratore;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import com.ifantastici2.comunitaenergetica.business.BusinessException;
import com.ifantastici2.comunitaenergetica.business.MembroService;
import com.ifantastici2.comunitaenergetica.business.impl.ram.RAMMembroServiceImpl;
import com.ifantastici2.comunitaenergetica.controller.DataInitializable;
import com.ifantastici2.comunitaenergetica.domain.CER;
import com.ifantastici2.comunitaenergetica.domain.Utente;
import com.ifantastici2.comunitaenergetica.view.ViewDispatcher;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn.CellDataFeatures;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;

/*
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class GestioneMembriController implements Initializable, DataInitializable<CER> {
    @FXML
    private ImageView indietro;
    @FXML
    private Label nomeVista;
    @FXML
    private ImageView aggiungi;
    @FXML
    private TableView<Utente> tabellaMembriCER;
    @FXML
    private TableColumn<Utente, String> nomeTableColumn;
    @FXML
    private TableColumn<Utente, String> cognomeTableColumn;
    @FXML
    private TableColumn<Utente, String> tipoMembroTableColumn;
    @FXML
    private TableColumn<Utente, Button> modificaTableColumn;
    @FXML
    private TableColumn<Utente, Button> eliminaTableColumn;

    private CER cer;
    private MembroService membroService;
    private ViewDispatcher dispatcher;




    public GestioneMembriController() {
        membroService = new RAMMembroServiceImpl();
        dispatcher = ViewDispatcher.getInstance();
    }


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        tabellaMembriCER.setPlaceholder(new Label("Nessun membro fa parte di questa comunità!"));

        nomeTableColumn.setCellValueFactory(new PropertyValueFactory<>("nome"));
        cognomeTableColumn.setCellValueFactory(new PropertyValueFactory<>("cognome"));
        tipoMembroTableColumn.setCellValueFactory(new PropertyValueFactory<>("tipoUtente"));
		modificaTableColumn.setCellValueFactory(
				(CellDataFeatures<Utente, Button> param) -> {
			final Button modificaButton = new Button("Modifica membro");
			modificaButton.setOnAction((ActionEvent event) -> {
				dispatcher.renderView("addEditMembroCER", param.getValue());
			});
			return new SimpleObjectProperty<Button>(modificaButton);
		});
        eliminaTableColumn.setCellValueFactory(
				(CellDataFeatures<Utente, Button> param) -> {
			final Button eliminaButton = new Button("Elimina membro");
			eliminaButton.setOnAction((ActionEvent event) -> {
				try {
                    membroService.cancellaUtente(param.getValue());
                    dispatcher.renderView("gestioneMembri", cer);
                } catch (BusinessException e) {
                    dispatcher.renderError(e);
                }
			});
			return new SimpleObjectProperty<Button>(eliminaButton);
		});
    }


    @Override
    public void initializeData(CER cer) {
        this.cer = cer;
        nomeVista.setText("TUTTI I MEMBRI DI " + cer.getNome());

        try {
            List<Utente> listaMembriCER = membroService.findAllUtentiByCER(cer);
            ObservableList<Utente> membriCERData = FXCollections.observableArrayList(listaMembriCER);
            tabellaMembriCER.setItems(membriCERData);
        } catch (BusinessException e) {
            dispatcher.renderError(e);
        }
    }


    @FXML
    public void indietroAction(MouseEvent event) {
        dispatcher.renderView("infoCER", cer);
    }


    @FXML
    public void aggiungiAction(MouseEvent event) {
        Utente utente = new Utente();
        utente.setComunitaEnergetica(cer);
        dispatcher.renderView("addEditMembroCER", utente);
    }
}
