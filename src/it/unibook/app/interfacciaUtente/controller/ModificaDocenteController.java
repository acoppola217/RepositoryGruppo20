/**
 * @file ModificaDocenteController.java
 * @brief Controller JavaFX per la schermata di modifica di un docente esistente.
 * 
 * @author gruppo20
 * @date 07 Dicembre 2026
 * @version 1.0
 */
package it.unibook.app.interfacciaUtente.controller;

import it.unibook.app.eccezioni.DatiNonValidiException;
import it.unibook.app.eccezioni.ElementoNonTrovatoException;
import it.unibook.app.eccezioni.UniBookException;
import it.unibook.app.entita.Docente;
import it.unibook.app.gestori.GestoreDocente;
import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.animation.FadeTransition;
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
 * @class ModificaDocenteController
 * @brief Gestore del modulo di aggiornamento dei dati di un docente.
 * @invariant gestoreDocente deve essere inizializzato tramite setGestoreDocente() prima di confermare le modifiche.
 */
public class ModificaDocenteController implements Initializable {

    @FXML
    private Button annullaButton; ///< Pulsante per annullare le modifiche e tornare indietro.
    @FXML
    private Button modificaButton; ///< Pulsante per confermare e salvare i dati aggiornati del docente.
    @FXML
    private TextField nomeField; ///< Campo di testo per la modifica del nome del docente.
    @FXML
    private TextField cognomeField; ///< Campo di testo per la modifica del cognome del docente.
    @FXML
    private TextField emailField; ///< Campo di testo per la visualizzazione dell'indirizzo email del docente.
    
    private GestoreDocente gestoreDocente; ///< Gestore per la logica di business relativa ai docenti.

    private Docente docente; ///< Docente selezionato nella tabella, di cui si stanno modificando i dati.
    
    /**
     * @brief Inizializza il controller della vista di modifica docente.
     * 
     * @param[in] url Percorso utilizzato per risolvere i riferimenti relativi all'oggetto radice.
     * @param[in] rb Risorse utilizzate per localizzare l'oggetto radice.
     * 
     * @post Il campo email non è modificabile.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        emailField.setEditable(false);
    }    

    /**
     * @brief Interrompe l'operazione di modifica docente e si torna alla pagina di gestione.
     * 
     * @param[in] event Evento generato dal clic sul pulsante annulla.
     * 
     * @post Nessuna modifica viene apportata al docente nel sistema.
     */
    @FXML
    private void annullaModifica(ActionEvent event) {
        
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
     * @brief Valida i dati aggiornati e salva le modifiche al docente tramite gestoreDocente.
     * 
     * @param[in] event Evento generato dal clic sul pulsante modifica.
     * 
     * @pre gestoreDocente non deve essere null ed è stato chiamato setDocente.
     * 
     * @post Se i dati sono validi e l'operatore conferma, nome e cognome del docente vengono aggiornati e si torna alla pagina di gestione, con la tabella aggiornata.
     * @post Altrimenti viene mostrato un messaggio di errore e la finestra resta aperta con i dati inseriti.
     * 
     * @see GestioneDocentiController
     */
    @FXML
    private void inviaModificaDocente(ActionEvent event) {
        
        String email = this.docente.getEmail();
        String nome = nomeField.getText();
        String cognome = cognomeField.getText();

        try {
            this.gestoreDocente.verificaModifica(email, nome, cognome);
        } catch (DatiNonValidiException | ElementoNonTrovatoException ex) {
            Alert errore = new Alert(Alert.AlertType.ERROR);
            errore.setTitle("UniBook — Errore");
            errore.setHeaderText("Impossibile modificare il docente");
            errore.setContentText(ex.getMessage());
            errore.initOwner(modificaButton.getScene().getWindow());
            errore.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());
            errore.getDialogPane().getStyleClass().add("alert-errore");
            errore.showAndWait();
            return;
        }
        
        Alert conferma = new Alert(Alert.AlertType.CONFIRMATION);
        conferma.setTitle("UniBook — Conferma modifica");
        conferma.setHeaderText("Salvare le modifiche al docente " + email + "?");
        conferma.setContentText("Nome: " + nome.trim() + "\nCognome: " + cognome.trim());
        conferma.initOwner(modificaButton.getScene().getWindow());
        conferma.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());
        
        Optional<ButtonType> risposta = conferma.showAndWait();
        if (!risposta.isPresent() || risposta.get() != ButtonType.OK) {
            return;
        }

        try {
            this.gestoreDocente.modificaDocente(email, nome, cognome);
        } catch (UniBookException ex) {
            Alert errore = new Alert(Alert.AlertType.ERROR);
            errore.setTitle("UniBook — Errore");
            errore.setHeaderText("Errore di salvataggio");
            errore.setContentText(ex.getMessage());
            errore.initOwner(modificaButton.getScene().getWindow());
            errore.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());
            errore.getDialogPane().getStyleClass().add("alert-errore");
            errore.showAndWait();
            return;
        }

        annullaModifica(null);
    }
    
    /**
     * @brief Imposta il gestore dei docenti utilizzato dal controller.
     * 
     * @param[in] gd Istanza del gestore dei docenti.
     * 
     * @pre gd deve essere diverso da null.
     * 
     * @post L'attributo interno gestoreDocente è valorizzato.
     */
    public void setGestoreDocente(GestoreDocente gd) {
        
        this.gestoreDocente = gd;
    }
    
    /**
     * @brief Imposta il docente da modificare e compila il form con i suoi dati.
     * 
     * @param[in] d Il docente selezionato nella tabella.
     * 
     * @pre d non è null e non è eliminato.
     * 
     * @post I campi nome, cognome ed email contengono i dati di d; il campo email non è modificabile.
     */
    public void setDocente(Docente d) {
        
        this.docente = d;
        nomeField.setText(d.getNome());
        cognomeField.setText(d.getCognome());
        emailField.setText(d.getEmail());
    }
}
