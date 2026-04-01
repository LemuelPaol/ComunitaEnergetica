package com.ifantastici2.comunitaenergetica.controller.Amministratore;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import com.ifantastici2.comunitaenergetica.business.BusinessException;
import com.ifantastici2.comunitaenergetica.business.CERService;
import com.ifantastici2.comunitaenergetica.business.impl.ram.RAMCERServiceImpl;
import com.ifantastici2.comunitaenergetica.controller.DataInitializable;
import com.ifantastici2.comunitaenergetica.domain.CER;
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

public class GestioneCERController implements Initializable, DataInitializable<CER> {
    @FXML
    private ImageView aggiungi;
    @FXML
    private TableView<CER> tabellaCER;
    @FXML
    private TableColumn<CER, Integer> idTableColumn;
    @FXML
    private TableColumn<CER, String> nomeTableColumn;
    @FXML
    private TableColumn<CER, Button> modificaTableColumn;
    @FXML
    private TableColumn<CER, Button> eliminaTableColumn;
    @FXML
    private TableColumn<CER, Button> visualizzaTableColumn;

    private CERService cerService;
    private ViewDispatcher dispatcher;




    public GestioneCERController() {
        cerService = new RAMCERServiceImpl();
        dispatcher = ViewDispatcher.getInstance();
    }


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        tabellaCER.setPlaceholder(new Label("Non fai parte di nessuna comunità energetica!"));

        idTableColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        nomeTableColumn.setCellValueFactory(new PropertyValueFactory<>("nome"));
        modificaTableColumn.setCellValueFactory((CellDataFeatures<CER, Button> param) -> {
            final Button modificaButton = new Button("Modifica");
            modificaButton.setOnAction((ActionEvent event) -> {
                dispatcher.renderView("addEditCER", param.getValue());
            });
            return new SimpleObjectProperty<Button>(modificaButton);
        });
        eliminaTableColumn.setCellValueFactory((CellDataFeatures<CER, Button> param) -> {
            final Button eliminaButton = new Button("Elimina");
            eliminaButton.setOnAction((ActionEvent event) -> {
                try {
                    cerService.cancellaCER(param.getValue());
                    dispatcher.renderView("gestioneCER", null);
                }
                catch (BusinessException e) {
                    dispatcher.renderError(e);
                }
            });
            return new SimpleObjectProperty<Button>(eliminaButton);
        });
        visualizzaTableColumn.setCellValueFactory((CellDataFeatures<CER, Button> param) -> {
            final Button visualizzaButton = new Button("Visualizza");
            visualizzaButton.setOnAction((ActionEvent event) -> {
                dispatcher.renderView("infoCER", param.getValue());
            });
            return new SimpleObjectProperty<Button>(visualizzaButton);
        });

        try {
            List<CER> listaCER = cerService.findAllCER();
            ObservableList<CER> CERData = FXCollections.observableArrayList(listaCER);
            tabellaCER.setItems(CERData);
        } catch (BusinessException e) {
            dispatcher.renderError(e);
        }
    }


    @FXML
    public void aggiungiAction(MouseEvent event) {
        CER cer = new CER();
        dispatcher.renderView("addEditCER", cer);
    }
}
