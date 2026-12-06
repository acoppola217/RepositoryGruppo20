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
     * @brief Inizializza l'applicazione e mostra la schermata di login.
     *
     * Crea un'unica istanza di GestoreDati, legge le credenziali e carica l'archivio, 
     * crea i quattro gestori passando a ciascuno lo stesso GestoreDati e li
     * consegna al LoginController tramite setGestori.
     *
     * @param[in] stage Finestra principale fornita dal runtime JavaFX.
     *
     * @post Se credenziali e archivio sono stati letti, la schermata di login è visibile
     *       e il LoginController dispone dei quattro gestori.
     * @post Se il file delle credenziali manca o non è leggibile, viene mostrato un messaggio
     *       che invita a contattare il personale tecnico e l'applicazione termina (ED1.8).
     * @post Se il file di archivio esiste ma non è leggibile, viene mostrato un messaggio di
     *       errore e l'applicazione termina senza sovrascriverlo (ED1.11).
     *
     * @throws Exception Se la vista di login non può essere caricata.
     *
     * @see GestoreDati, LoginController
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
