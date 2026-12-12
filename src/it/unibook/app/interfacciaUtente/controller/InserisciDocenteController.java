/**
 * @file InserisciDocenteController.java
 * @brief Controller JavaFX per la schermata di inserimento di un nuovo docente.
 * 
 * @author gruppo20
 * @date 07 Dicembre 2026
 * @version 1.0
 */
package it.unibook.app.interfacciaUtente.controller;

import it.unibook.app.eccezioni.*;
import it.unibook.app.gestori.GestoreDocente;
import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.animation.FadeTransition;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.util.Duration;

/**
 * @class InserisciDocenteController
 * @brief Gestore del modulo di creazione di un docente.
 * @invariant gestoreDocente deve essere inizializzato tramite setGestoreDocente() prima del salvataggio.
 */
public class InserisciDocenteController implements Initializable {

    @FXML
    private Button annullaButton; ///< Pulsante per annullare l'inserimento e tornare indietro.
    @FXML
    private Button invioButton; ///< Pulsante per confermare la registrazione del docente.
    @FXML
    private TextField nomeField; ///< Campo di testo per il nome del docente.
    @FXML
    private TextField cognomeField; ///< Campo di testo per il cognome del docente.
    @FXML
    private TextField emailField; ///< Campo di testo per l'indirizzo email istituzionale del docente.
    
    private GestoreDocente gestoreDocente; ///< Gestore per la logica di business relativa ai docenti.

    /**
     * @brief Inizializza il controller della vista di inserimento docente.
     * @param[in] url Percorso utilizzato per risolvere i riferimenti relativi all'oggetto radice.
     * @param[in] rb Risorse utilizzate per localizzare l'oggetto radice.
     * @post I componenti grafici del form sono inizializzati.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        invioButton.disableProperty().bind(nomeField.textProperty().isEmpty().or(cognomeField.textProperty().isEmpty()).or(emailField.textProperty().isEmpty()));
        Platform.runLater(() -> ((Stage) nomeField.getScene().getWindow()).setMaximized(true));
        
    }    

    /**
     * @brief Interrompe l'operazione di inserimento docente e si torna alla pagina di gestione.
     * @param[in] event Evento generato dal clic sul pulsante annulla.
     * @post Nessun nuovo docente viene registrato nel sistema.
     */
    @FXML
    private void annullaInserimento(ActionEvent event) {
        
        Scene scene = annullaButton.getScene();
        Parent precedente = (Parent) scene.getRoot().getUserData();
        String titolo = (String) scene.getRoot().getProperties().get("titolo");

        precedente.setOpacity(0.0);
        scene.setRoot(precedente);
        ((Stage) scene.getWindow()).setTitle(titolo);

        FadeTransition fadeIn = new FadeTransition(Duration.millis(220), precedente);
        fadeIn.setFromValue(0.0);
        fadeIn.setToValue(1.0);
        fadeIn.play();

        Button cerca = (Button) precedente.lookup("#ricercaButton");
        if (cerca != null)
            cerca.fire();
        
    }

    /**
     * @brief Acquisisce i dati inseriti e, previa conferma, registra il nuovo docente tramite gestoreDocente.
     * @param[in] event Evento generato dal clic sul pulsante invio.
     * @pre gestoreDocente non deve essere null.
     * @post Se i dati sono validi e l'operatore conferma, il nuovo docente viene registrato e si torna alla pagina di gestione, con la tabella aggiornata.
     * @post Se i dati non sono validi o l'e-mail è già registrata viene mostrato un messaggio di errore e il modulo resta aperto.
     * @post Se l'operatore non conferma, il modulo resta aperto e l'archivio non viene modificato.
     */
    @FXML
    private void inviaInserimentoDocente(ActionEvent event) {
        
        String email = emailField.getText();
        String nome = nomeField.getText();
        String cognome = cognomeField.getText();

        try {
            
            gestoreDocente.verificaInserimento(email, nome, cognome);

            Alert conferma = new Alert(Alert.AlertType.CONFIRMATION);
            conferma.setTitle("UniBook — Conferma inserimento");
            conferma.setHeaderText("Registrare il nuovo docente?");
            conferma.setContentText("Nome: " + nome.trim() + "\nCognome: " + cognome.trim() + "\nE-mail: " + email.trim().toLowerCase());
            conferma.initOwner(invioButton.getScene().getWindow());
            conferma.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());
            Optional<ButtonType> risposta = conferma.showAndWait();
            if (!risposta.isPresent() || risposta.get() != ButtonType.OK)
                return;

            gestoreDocente.inserisciDocente(email, nome, cognome);
            annullaInserimento(null);
            
        } catch (DatiNonValidiException | ElementoDuplicatoException | ArchivioException ex) {
            
            Alert errore = new Alert(Alert.AlertType.ERROR);
            errore.setTitle("UniBook — Errore");
            errore.setHeaderText("Impossibile registrare il docente");
            errore.setContentText(ex.getMessage());
            errore.initOwner(invioButton.getScene().getWindow());
            errore.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());
            errore.getDialogPane().getStyleClass().add("alert-errore");
            errore.showAndWait();
            
        }
        
    }
    
    /**
     * @brief Inietta il gestore dei docenti nel controller.
     * @param[in] gd Istanza del gestore dei docenti.
     * @pre gd deve essere diverso da null.
     * @post L'attributo interno gestoreDocente è valorizzato.
     */
    public void setGestoreDocente(GestoreDocente gd){
        
        this.gestoreDocente = gd;
        
    }
}