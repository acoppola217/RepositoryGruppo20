/**
 * @file LoginController.java
 * @brief Controller JavaFX per la schermata di autenticazione (Login) dell'applicazione UniBook.
 * 
 * @author gruppo20
 * @date 07 Dicembre 2026
 * @version 1.0
 */
package it.unibook.app.interfacciaUtente.controller;

import it.unibook.app.eccezioni.AutenticazioneException;
import it.unibook.app.eccezioni.MaxTentativiSuperatiException;
import it.unibook.app.gestori.GestoreAula;
import it.unibook.app.gestori.GestoreAutenticazione;
import it.unibook.app.gestori.GestoreDocente;
import it.unibook.app.gestori.GestorePrenotazione;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.animation.FadeTransition;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Rectangle2D;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.SplitPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.util.Duration;

/**
 * @class LoginController
 * @brief Gestore degli eventi dell'interfaccia di accesso al sistema.
 * @invariant I gestori applicativi devono essere inizializzati tramite setGestori() prima di effettuare il login.
 */
public class LoginController implements Initializable {

    @FXML
    private TextField emailField; ///< Campo di testo per l'inserimento dell'indirizzo email dell'utente.
    @FXML
    private PasswordField passwordField; ///< Campo mascherato per l'inserimento della password.
    @FXML
    private Button invioCredenzialiButton; ///< Pulsante per inviare le credenziali e avviare l'autenticazione.
    
    private GestoreAutenticazione gestoreAutenticazione; ///< Gestore responsabile della verifica delle credenziali.
    private GestoreDocente gestoreDocente; ///< Gestore dei docenti da passare alla schermata successiva.
    private GestoreAula gestoreAula; ///< Gestore delle aule da passare alla schermata successiva.
    private GestorePrenotazione gestorePrenotazione; ///< Gestore delle prenotazioni da passare alla schermata successiva.         

    /**
     * @brief Inizializza il controller della vista di login.
     * @param[in] url Percorso utilizzato per risolvere i riferimenti relativi all'oggetto radice.
     * @param[in] rb Risorse utilizzate per localizzare l'oggetto radice.
     * @post I campi di input delle credenziali sono pronti.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        passwordField.setOnAction(this::invioCredenziali);
        
        Platform.runLater(() -> {
            Node loginCard = invioCredenzialiButton.getParent();

            Node nodoCorrente = loginCard;
            while (nodoCorrente != null && !(nodoCorrente instanceof SplitPane)) {
                nodoCorrente = nodoCorrente.getParent();
            }

            if (nodoCorrente instanceof SplitPane) {
                SplitPane splitPane = (SplitPane) nodoCorrente;
                AnchorPane leftPane = (AnchorPane) splitPane.getItems().get(0);
                VBox outerLeftVBox = (VBox) leftPane.getChildren().get(0);
                Node brandBox = outerLeftVBox.getChildren().get(0);

                Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();
                double scaleX = screenBounds.getWidth() / 1100.0;
                double scaleY = screenBounds.getHeight() / 680.0;
                double scale = Math.min(scaleX, scaleY);

                brandBox.setScaleX(scale);
                brandBox.setScaleY(scale);

                loginCard.setScaleX(scale);
                loginCard.setScaleY(scale);
            }
        });
    }    

    /**
     * @brief Verifica le credenziali inserite e, in caso di esito positivo, apre la Homepage.
     * @param[in] event Evento generato dal clic sul pulsante di invio credenziali.
     * @pre gestoreAutenticazione non deve essere null; emailField e passwordField non devono essere vuoti.
     * 
     * @post Se e-mail o password sono vuote viene mostrato un avviso e non viene conteggiato alcun tentativo.
     * @post Se l'autenticazione ha successo, viene caricata la vista Homepage passando i gestori.
     * @post Se le credenziali sono errate viene mostrato un messaggio con i tentativi residui; al terzo tentativo errato l'applicazione viene chiusa.
     * 
     * @see HomepageController
     */
    @FXML
    private void invioCredenziali(ActionEvent event) {
        String email = emailField.getText() != null ? emailField.getText().trim() : "";
        String password = passwordField.getText() != null ? passwordField.getText() : "";

        if (email.isEmpty() || password.isEmpty()) {
            Alert errore = new Alert(Alert.AlertType.ERROR);
            errore.setTitle("UniBook — Errore");
            errore.setHeaderText("Campi mancanti");
            errore.setContentText("Inserisci sia l'indirizzo e-mail che la password.");
            errore.initOwner(invioCredenzialiButton.getScene().getWindow());
            errore.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());
            errore.getDialogPane().getStyleClass().add("alert-errore");
            errore.showAndWait();
            return;
        }

        try {
            gestoreAutenticazione.autentica(email, password);

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/it/unibook/app/interfacciaUtente/view/HomepageView.fxml"));
            Parent root = loader.load();

            HomepageController homepageController = loader.getController();
            homepageController.setGestori(gestoreAutenticazione, gestoreDocente, gestoreAula, gestorePrenotazione);

            Scene scene = invioCredenzialiButton.getScene();
            Stage stage = (Stage) scene.getWindow();
            stage.setTitle("UniBook — Homepage");

            root.setOpacity(0.0);
            scene.setRoot(root);
            stage.setMaximized(true);

            FadeTransition fadeIn = new FadeTransition(Duration.millis(220), root);
            fadeIn.setFromValue(0.0);
            fadeIn.setToValue(1.0);
            fadeIn.play();

        } catch (MaxTentativiSuperatiException e) {
            emailField.setDisable(true);
            passwordField.setDisable(true);
            invioCredenzialiButton.setDisable(true);

            Alert errore = new Alert(Alert.AlertType.ERROR);
            errore.setTitle("UniBook — Errore");
            errore.setHeaderText("Accesso bloccato");
            errore.setContentText(e.getMessage());
            errore.initOwner(invioCredenzialiButton.getScene().getWindow());
            errore.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());
            errore.getDialogPane().getStyleClass().add("alert-errore");
            errore.showAndWait();
            
            Platform.exit();

        } catch (AutenticazioneException e) {
            passwordField.clear();
            passwordField.requestFocus();

            Alert errore = new Alert(Alert.AlertType.ERROR);
            errore.setTitle("UniBook — Errore");
            errore.setHeaderText("Credenziali non valide");
            errore.setContentText(e.getMessage());
            errore.initOwner(invioCredenzialiButton.getScene().getWindow());
            errore.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());
            errore.getDialogPane().getStyleClass().add("alert-errore");
            errore.showAndWait();

        } catch (IOException e) {
            Alert errore = new Alert(Alert.AlertType.ERROR);
            errore.setTitle("UniBook — Errore");
            errore.setHeaderText("Errore di caricamento");
            errore.setContentText("Impossibile aprire la schermata principale.");
            errore.initOwner(invioCredenzialiButton.getScene().getWindow());
            errore.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());
            errore.getDialogPane().getStyleClass().add("alert-errore");
            errore.showAndWait();
        }
    }
    
    /**
     * @brief Inietta i gestori della logica applicativa nel controller di login.
     * @param[in] ga Gestore dell'autenticazione.
     * @param[in] gd Gestore dei docenti.
     * @param[in] gau Gestore delle aule.
     * @param[in] gp Gestore delle prenotazioni.
     * @pre I gestori forniti devono essere istanze valide (non null).
     * @post Gli attributi interni dei gestori sono inizializzati e pronti per essere propagati alla Homepage.
     */
    public void setGestori(GestoreAutenticazione ga, GestoreDocente gd, GestoreAula gau, GestorePrenotazione gp){
        this.gestoreAutenticazione = ga;
        this.gestoreDocente = gd;
        this.gestoreAula = gau;
        this.gestorePrenotazione = gp;
    }
    
}
