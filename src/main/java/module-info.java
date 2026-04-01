/*
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

module com.ifantastici2.comunitaenergetica {
    requires transitive javafx.graphics;


    requires javafx.controls;
    requires javafx.fxml;


    opens com.ifantastici2.comunitaenergetica to javafx.fxml;
    opens com.ifantastici2.comunitaenergetica.controller to javafx.fxml;
    opens com.ifantastici2.comunitaenergetica.controller.Amministratore to javafx.fxml;
    opens com.ifantastici2.comunitaenergetica.controller.Utente to javafx.fxml;
    opens com.ifantastici2.comunitaenergetica.domain to javafx.base;


    exports com.ifantastici2.comunitaenergetica;
    exports com.ifantastici2.comunitaenergetica.controller to javafx.fxml;
    exports com.ifantastici2.comunitaenergetica.controller.Amministratore to javafx.fxml;
    exports com.ifantastici2.comunitaenergetica.controller.Utente to javafx.fxml;
    exports com.ifantastici2.comunitaenergetica.domain to javafx.fxml;
}