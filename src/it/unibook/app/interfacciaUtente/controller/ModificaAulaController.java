/**
 * @file ModificaAulaController.java
 * @brief Controller JavaFX per la schermata di modifica di un'aula esistente.
 * 
 * @author gruppo20
 * @date 07 Dicembre 2026
 * @version 1.0
 */
package it.unibook.app.interfacciaUtente.controller;

import it.unibook.app.eccezioni.DatiNonValidiException;
import it.unibook.app.eccezioni.ElementoNonTrovatoException;
import it.unibook.app.eccezioni.UniBookException;
import it.unibook.app.entita.Aula;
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
 * @class ModificaAulaController
 * @brief Gestore del modulo di aggiornamento dei dati di un'aula.
 * @invariant gestoreAula deve essere impostato tramite setGestoreAula() prima di salvare le modifiche.
 */
public class ModificaAulaController implements Initializable {

    @FXML
    private TextField codiceField; ///< Campo di testo per la visualizzazione del codice univoco dell'aula.
    @FXML
    private TextField nomeField; ///< Campo di testo per la modifica del nome dell'aula.
    @FXML
    private TextField pianoField; ///< Campo di testo per la modifica del piano dell'aula.
    @FXML
    private TextField edificioField; ///< Campo di testo per la modifica dell'edificio di appartenenza.
    @FXML
    private TextField capienzaField; ///< Campo di testo per la modifica della capienza massima di posti.
    @FXML
    private Button annullaButton; ///< Pulsante per annullare le modifiche e chiudere il modulo.
    @FXML
    private Button modificaButton; ///< Pulsante per confermare e salvare l'aggiornamento dell'aula.
    
    private GestoreAula gestoreAula; ///< Gestore per la logica di validazione e aggiornamento delle aule.
    private Aula aula; ///< Aula selezionata nella tabella, di cui si stanno modificando i dati.
        
    /**
     * @brief Inizializza il controller della vista di modifica aula.
     * 
     * @param[in] url Percorso utilizzato per risolvere i riferimenti relativi all'oggetto radice.
     * @param[in] rb Risorse utilizzate per localizzare l'oggetto radice.
     * 
     * @post Il campo codice non è modificabile.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        codiceField.setEditable(false);
    }    

    /**
     * @brief Valida i nuovi valori inseriti e, previa conferma, aggiorna i dati dell'aula tramite gestoreAula.
     * 
     * @param[in] event Evento generato dal clic sul pulsante modifica.
     * 
     * @pre gestoreAula non deve essere null ed è stato chiamato setAula.
     * 
     * @post Se i dati sono validi e l'operatore conferma, nome, edificio, piano e capienza dell'aula vengono aggiornati e si torna alla pagina di gestione, con la tabella aggiornata.
     * @post Altrimenti viene mostrato un messaggio di errore e la finestra resta aperta con i dati inseriti.
     * 
     * @see GestioneAuleController
     */
    @FXML
    private void inviaModificaAula(ActionEvent event) {
        
        String codice = this.aula.getId();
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
            errore.initOwner(modificaButton.getScene().getWindow());
            errore.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());
            errore.getDialogPane().getStyleClass().add("alert-errore");
            errore.showAndWait();
            return;
        }
        
        try {
            this.gestoreAula.verificaModifica(codice, nome, edificio, piano, capienza);
        } catch (DatiNonValidiException | ElementoNonTrovatoException ex) {
            Alert errore = new Alert(Alert.AlertType.ERROR);
            errore.setTitle("UniBook — Errore");
            errore.setHeaderText("Impossibile modificare l'aula");
            errore.setContentText(ex.getMessage());
            errore.initOwner(modificaButton.getScene().getWindow());
            errore.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());
            errore.getDialogPane().getStyleClass().add("alert-errore");
            errore.showAndWait();
            return;
        }
        
        Alert conferma = new Alert(Alert.AlertType.CONFIRMATION);
        conferma.setTitle("UniBook — Conferma modifica");
        conferma.setHeaderText("Salvare le modifiche all'aula " + codice + "?");
        conferma.setContentText("Nome: " + nome.trim() + "\nEdificio: " + edificio.trim() + "\nPiano: " + piano + "\nCapienza: " + capienza);
        conferma.initOwner(modificaButton.getScene().getWindow());
        conferma.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());
        
        Optional<ButtonType> risposta = conferma.showAndWait();
        if (!risposta.isPresent() || risposta.get() != ButtonType.OK) {
            return;
        }

        try {
            this.gestoreAula.modificaAula(codice, nome, edificio, piano, capienza);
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
     * @brief Annulla l'operazione di modifica senza alterare i dati esistenti dell'aula.
     * 
     * @param[in] event Evento generato dal clic sul pulsante annulla.
     * 
     * @post Si torna alla pagina di gestione senza applicare variazioni in gestoreAula.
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
     * @brief Inietta il gestore delle aule nel controller.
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
    
    /**
     * @brief Imposta l'aula da modificare e compila il form con i suoi dati.
     * 
     * @param[in] a L'aula selezionata nella tabella.
     * 
     * @pre a non è null e non è eliminata.
     * 
     * @post I campi codice, nome, piano, edificio e capienza contengono i dati di a; il campo codice non è modificabile.
     */
    public void setAula(Aula a) {
        
        this.aula = a;
        codiceField.setText(a.getId());
        nomeField.setText(a.getNome());
        edificioField.setText(a.getEdificio());
        pianoField.setText(String.valueOf(a.getPiano()));
        capienzaField.setText(String.valueOf(a.getCapienza()));
    }
}
