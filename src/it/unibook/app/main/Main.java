/**
 * @file Main.java
 * @brief Classe principale di avvio dell'applicazione JavaFX UniBook.
 * 
 * @author gruppo20
 * @date 07 Dicembre 2026
 * @version 1.0
 */
package it.unibook.app.main;

import it.unibook.app.archivio.GestoreDati;
import it.unibook.app.eccezioni.ArchivioException;
import it.unibook.app.eccezioni.CredenzialiFileException;
import it.unibook.app.entita.Credenziali;
import it.unibook.app.gestori.GestoreAula;
import it.unibook.app.gestori.GestoreAutenticazione;
import it.unibook.app.gestori.GestoreDocente;
import it.unibook.app.gestori.GestorePrenotazione;
import it.unibook.app.interfacciaUtente.controller.LoginController;
import java.io.File;
import java.util.Locale;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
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
     * @post La lingua predefinita è l'italiano, così date, mesi e pulsanti delle finestre di dialogo rispettano NF5 su qualunque sistema.
     *
     * @throws Exception Se la vista di login non può essere caricata.
     *
     * @see GestoreDati, LoginController
     */
    @Override
    public void start(Stage stage) throws Exception {
        Locale.setDefault(Locale.ITALY);
        File fileDati = new File("archivio.dat");
        File fileCredenziali = new File("credenziali.txt");
        GestoreDati gestoreDati = new GestoreDati(fileDati, fileCredenziali);

        Credenziali credenziali;
        try {
            credenziali = gestoreDati.leggiCredenziali();
        } catch (CredenzialiFileException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("UniBook — Errore critico");
            alert.setHeaderText("File delle credenziali non disponibile");
            alert.setContentText("Impossibile leggere il file delle credenziali. Contattare il personale tecnico.");
            alert.showAndWait();
            Platform.exit();
            return;
        }

        try {
            gestoreDati.caricaArchivio();
        } catch (ArchivioException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("UniBook — Errore critico");
            alert.setHeaderText("Errore di caricamento dell'archivio");
            alert.setContentText("Il file di archivio non è leggibile o non può essere inizializzato. L'applicazione verrà chiusa per evitare perdite di dati.");
            alert.showAndWait();
            Platform.exit();
            return;
        }

        GestoreAutenticazione ga = new GestoreAutenticazione(credenziali);
        GestoreDocente gd = new GestoreDocente(gestoreDati);
        GestoreAula gau = new GestoreAula(gestoreDati);
        GestorePrenotazione gp = new GestorePrenotazione(gestoreDati);

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/it/unibook/app/interfacciaUtente/view/LoginView.fxml"));
        Parent root = loader.load();

        LoginController loginController = loader.getController();
        loginController.setGestori(ga, gd, gau, gp);

        Scene scene = new Scene(root);
        scene.getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());
        stage.setTitle("UniBook — Accesso");
        stage.setScene(scene);
        stage.setMaximized(true);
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
