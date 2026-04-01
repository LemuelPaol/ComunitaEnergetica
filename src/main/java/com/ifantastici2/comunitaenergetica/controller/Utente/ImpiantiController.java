package com.ifantastici2.comunitaenergetica.controller.Utente;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import com.ifantastici2.comunitaenergetica.controller.DataInitializable;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn.CellDataFeatures;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

/*
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class ImpiantiController implements Initializable, DataInitializable<Object> {
    @FXML
    private TableView<Object[]> tabellaImpianti;
    @FXML
    private TableColumn<Object[], Integer> idTableColumn;
    @FXML
    private TableColumn<Object[], ImageView> immagineTableColumn;
    @FXML
    private TableColumn<Object[], String> tipoImpiantoTableColumn;
    @FXML
    private TableColumn<Object[], String> batteriaTableColumn;
    @FXML
    private TableColumn<Object[], String> percentualeTableColumn;




    @Override
    public void initialize(URL location, ResourceBundle resources) {
        idTableColumn.setCellValueFactory((CellDataFeatures<Object[], Integer> param) -> {
            Integer id = (Integer) param.getValue()[0];
			return new SimpleObjectProperty<>(id);
        });
        immagineTableColumn.setCellValueFactory((CellDataFeatures<Object[], ImageView> param) -> {
            ImageView immagine = (ImageView) param.getValue()[1];
			return new SimpleObjectProperty<>(immagine);
        });
        tipoImpiantoTableColumn.setCellValueFactory((CellDataFeatures<Object[], String> param) -> {
            String tipoImpianto = (String) param.getValue()[2];
			return new SimpleStringProperty(tipoImpianto);
        });
        batteriaTableColumn.setCellValueFactory((CellDataFeatures<Object[], String> param) -> {
            String statoBatteria = (String) param.getValue()[3];
			return new SimpleStringProperty(statoBatteria);
        });
        percentualeTableColumn.setCellValueFactory((CellDataFeatures<Object[], String> param) -> {
            String percentualeAutoconsumoEnergia = (String) param.getValue()[4];
			return new SimpleStringProperty(percentualeAutoconsumoEnergia);
        });


        
        List<Object[]> listaImpianti = new ArrayList<>();

        Object[] primoImpianto = new Object[5];
        primoImpianto[0] = 1;
        ImageView primaImmagine = new ImageView();
        primaImmagine.setImage(new Image("file:src/main/resources/immagini/pannelloSolare.png"));
        primoImpianto[1] = primaImmagine;
        primoImpianto[2] = "Pannello solare";
        primoImpianto[3] = "89 %";
        primoImpianto[4] = "57 %";

        Object[] secondoImpianto = new Object[5];
        secondoImpianto[0] = 2;
        ImageView secondaImmagine = new ImageView();
        secondaImmagine.setImage(new Image("file:src/main/resources/immagini/paloEolico.png"));
        secondoImpianto[1] = secondaImmagine;
        secondoImpianto[2] = "Palo eolico";
        secondoImpianto[3] = "64 %";
        secondoImpianto[4] = "72 %";

        listaImpianti.add(primoImpianto);
        listaImpianti.add(secondoImpianto);

        ObservableList<Object[]> impiantiData = FXCollections.observableArrayList(listaImpianti);
        tabellaImpianti.setItems(impiantiData);
    }
}
