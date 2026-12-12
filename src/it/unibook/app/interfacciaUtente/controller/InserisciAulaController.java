/**
 * @file InserisciAulaController.java
 * @brief Controller JavaFX per la schermata di inserimento di una nuova aula.
 * 
 * @author gruppo20
 * @date 07 Dicembre 2026
 * @version 1.0
 */
package it.unibook.app.interfacciaUtente.controller;

import it.unibook.app.eccezioni.DatiNonValidiException;
import it.unibook.app.eccezioni.ElementoDuplicatoException;
import it.unibook.app.eccezioni.UniBookException;
import it.unibook.app.gestori.GestoreAula;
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
 * @class InserisciAulaController
 * @brief Gestore del modulo di creazione di un'aula.
 * @invariant gestoreAula deve essere impostato tramite setGestoreAula() prima di confermare l'inserimento.
 */
public class InserisciAulaController implements Initializable {

    @FXML
    private TextField codiceField; ///< Campo di testo per l'inserimento del codice univoco dell'aula.
    @FXML
    private TextField nomeField; ///< Campo di testo per l'inserimento del nome dell'aula.
    @FXML
    private TextField pianoField; ///< Campo di testo per l'inserimento del piano dell'aula.
    @FXML
    private TextField edificioField; ///< Campo di testo per l'inserimento dell'edificio dell'aula.
    @FXML
    private TextField capienzaField; ///< Campo di testo per l'inserimento della capienza dell'aula.
    @FXML
    private Button invioButton; ///< Pulsante per confermare e salvare la nuova aula.
    @FXML
    private Button annullaButton; ///< Pulsante per annullare l'operazione e chiudere il modulo.
    
    private GestoreAula gestoreAula; ///< Gestore per la persistenza e validazione delle aule.

    /**
     * @brief Inizializza il controller della vista di inserimento aula.
     * 
     * Non esegue operazioni: i campi del modulo sono definiti nel file FXML e partono vuoti.
     * 
     * @param[in] url Percorso utilizzato per risolvere i riferimenti relativi all'oggetto radice.
     * @param[in] rb Risorse utilizzate per localizzare l'oggetto radice.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
    }    

    /**
     * @brief Valida i dati inseriti nei campi e, previa conferma, registra la nuova aula tramite gestoreAula.
     * 
     * @param[in] event Evento generato dal clic sul pulsante invio.
     * 
     * @pre gestoreAula non è null.
     * 
     * @post Se i dati non sono validi o il codice è già registrato viene mostrato un messaggio di errore e il modulo resta aperto.
     * @post Se i dati sono validi e l'operatore conferma, la nuova aula viene aggiunta al sistema e si torna alla pagina di gestione, con la tabella aggiornata.
     * @post Se l'operatore non conferma, il modulo resta aperto e l'archivio non viene modificato.
     */
    @FXML
    private void inviaInserimentoAula(ActionEvent event) {
        
        String codice = codiceField.getText();
        String nome = nomeField.getText();
        String edificio = edificioField.getText();
        int piano;
        int capienza;
        String campo = "Il piano";

        try {
            piano = Integer.parseInt(pianoField.getText().trim());
            campo = "La capienza";
            capienza = Integer.parseInt(capienzaField.getText().trim());
        } catch (NumberFormatException ex) {
            Alert errore = new Alert(Alert.AlertType.ERROR);
            errore.setTitle("UniBook — Errore");
            errore.setHeaderText("Dati non validi");
            errore.setContentText(campo + " deve essere un numero intero.");
            errore.initOwner(invioButton.getScene().getWindow());
            errore.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());
            errore.getDialogPane().getStyleClass().add("alert-errore");
            errore.showAndWait();
            return;
        }

        try {
            this.gestoreAula.verificaInserimento(codice, nome, edificio, piano, capienza);
        } catch (DatiNonValidiException | ElementoDuplicatoException ex) {
            Alert errore = new Alert(Alert.AlertType.ERROR);
            errore.setTitle("UniBook — Errore");
            errore.setHeaderText("Impossibile inserire l'aula");
            errore.setContentText(ex.getMessage());
            errore.initOwner(invioButton.getScene().getWindow());
            errore.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());
            errore.getDialogPane().getStyleClass().add("alert-errore");
            errore.showAndWait();
            return;
        }
        
        Alert conferma = new Alert(Alert.AlertType.CONFIRMATION);
        conferma.setTitle("UniBook — Conferma inserimento");
        conferma.setHeaderText("Inserire la nuova aula?");
        conferma.setContentText("Codice: " + codice.trim().toUpperCase() + "\nNome: " + nome.trim() + "\nEdificio: " + edificio.trim() + "\nPiano: " + piano + "\nCapienza: " + capienza);
        conferma.initOwner(invioButton.getScene().getWindow());
        conferma.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());
        
        Optional<ButtonType> risposta = conferma.showAndWait();
        if (!risposta.isPresent() || risposta.get() != ButtonType.OK) {
            return;
        }

        try {
            this.gestoreAula.inserisciAula(codice, nome, edificio, piano, capienza);
        } catch (UniBookException ex) {
            Alert errore = new Alert(Alert.AlertType.ERROR);
            errore.setTitle("UniBook — Errore");
            errore.setHeaderText("Errore di salvataggio");
            errore.setContentText(ex.getMessage());
            errore.initOwner(invioButton.getScene().getWindow());
            errore.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());
            errore.getDialogPane().getStyleClass().add("alert-errore");
            errore.showAndWait();
            return;
        }

        annullaInserimento(null);
    }

    /**
     * @brief Annulla l'inserimento dell'aula senza salvare alcuna modifica.
     * 
     * @param[in] event Evento generato dal clic sul pulsante annulla.
     * 
     * @post Si torna alla pagina di gestione senza alterare lo stato di gestoreAula.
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
     * @brief Imposta il gestore delle aule utilizzato dal controller.
     * 
     * @param[in] ga Istanza del gestore delle aule.
     * 
     * @pre ga deve essere diverso da null.
     * 
     * @post L'attributo interno gestoreAula è inizializzato.
     */
    public void setGestoreAula(GestoreAula ga) {
        
        this.gestoreAula = ga;
    }
}
