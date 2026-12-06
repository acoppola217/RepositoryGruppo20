/**
 * @file InserisciAulaController.java
 * @brief Controller JavaFX per la schermata di inserimento di una nuova aula.
 * 
 * @author gruppo20
 * @date 07 Dicembre 2026
 * @version 1.0
 */
package it.unibook.app.interfacciaUtente.controller;

import it.unibook.app.gestori.GestoreAula;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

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
     * @param[in] url Percorso utilizzato per risolvere i riferimenti relativi all'oggetto radice.
     * @param[in] rb Risorse utilizzate per localizzare l'oggetto radice.
     * @post I campi del modulo sono inizializzati.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    /**
     * @brief Valida i dati inseriti nei campi e, previa conferma, registra la nuova aula tramite gestoreAula.
     * @param[in] event Evento generato dal clic sul pulsante invio.
     * @pre gestoreAula non deve essere null; i campi obbligatori devono contenere valori sintatticamente validi.
     * @post Se i dati sono validi, la nuova aula viene aggiunta al sistema e la finestra viene chiusa.
     */
    @FXML
    private void inviaInserimentoAula(ActionEvent event) {
    }

    /**
     * @brief Annulla l'inserimento dell'aula senza salvare alcuna modifica.
     * @param[in] event Evento generato dal clic sul pulsante annulla.
     * @post La finestra di inserimento viene chiusa senza alterare lo stato di gestoreAula.
     */
    @FXML
    private void annullaInserimento(ActionEvent event) {
    }
    
    /**
     * @brief Imposta il gestore delle aule utilizzato dal controller.
     * @param[in] ga Istanza del gestore delle aule.
     * @pre ga deve essere diverso da null.
     * @post L'attributo interno gestoreAula è inizializzato.
     */
    public void setGestoreAula(GestoreAula ga){
    }
}
