/**
 * @file Main.java
 * @brief Classe principale di avvio dell'applicazione JavaFX UniBook.
 * 
 * @author gruppo20
 * @date 07 Dicembre 2026
 * @version 1.0
 */
package it.unibook.app.main;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * @class Main
 * @brief Classe radice dell'applicazione che estende javafx.application.Application.
 */
public class Main extends Application {
    
    /**
     * @brief Configura e visualizza lo Stage primario caricando la vista di login.
     * @param[in] stage Finestra principale (Stage) fornita dal runtime JavaFX all'avvio.
     * @pre La risorsa FXML `/it/unibook/app/interfacciaUtente/view/LoginView.fxml` deve essere presente e accessibile nel classpath.
     * @post La scena iniziale viene associata allo stage e resa visibile all'utente.
     * @see LoginController
     */
    @Override
    public void start(Stage stage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/it/unibook/app/interfacciaUtente/view/LoginView.fxml"));
        
        Scene scene = new Scene(root);
        
        stage.setScene(scene);
        stage.show();
    }

    /**
     * @brief Punto di ingresso principale dell'applicazione Java.
     * @param[in] args Argomenti passati da riga di comando all'avvio del programma.
     * @post Viene avviato il ciclo di vita dell'applicazione JavaFX invocando il metodo start().
     */
    public static void main(String[] args) {
        launch(args);
    }
    
}
