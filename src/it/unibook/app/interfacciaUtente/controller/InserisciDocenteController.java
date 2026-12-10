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
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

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
     * @brief Interrompe l'operazione di inserimento docente e chiude la vista corrente.
     * @param[in] event Evento generato dal clic sul pulsante annulla.
     * @post Nessun nuovo docente viene registrato nel sistema.
     */
    @FXML
    private void annullaInserimento(ActionEvent event) {
        
        ((Stage) annullaButton.getScene().getWindow()).close();
        
    }

    /**
     * @brief Acquisisce i dati inseriti e, previa conferma, registra il nuovo docente tramite gestoreDocente.
     * @param[in] event Evento generato dal clic sul pulsante invio.
     * @pre gestoreDocente non deve essere null; nome, cognome ed email devono essere validi.
     * @post Il nuovo docente viene salvato in gestoreDocente e la finestra viene chiusa.
     */
    @FXML
    private void inviaInserimentoDocente(ActionEvent event) {
        
        String email = emailField.getText();
        String nome = nomeField.getText();
        String cognome = cognomeField.getText();

        try {
            
            gestoreDocente.verificaInserimento(email, nome, cognome);

            Alert conferma = new Alert(Alert.AlertType.CONFIRMATION, "Registrare il docente " + nome.trim() + " " + cognome.trim() + "?");
            Optional<ButtonType> risposta = conferma.showAndWait();
            if (!risposta.isPresent() || risposta.get() != ButtonType.OK)
                return;


            gestoreDocente.inserisciDocente(email, nome, cognome);
            ((Stage) invioButton.getScene().getWindow()).close();
            
        } catch (DatiNonValidiException | ElementoDuplicatoException | ArchivioException ex) {
            
            new Alert(Alert.AlertType.ERROR, ex.getMessage()).showAndWait();
            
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