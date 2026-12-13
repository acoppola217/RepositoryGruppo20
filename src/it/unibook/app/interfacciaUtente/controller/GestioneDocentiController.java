/**
 * @file GestioneDocentiController.java
 * @brief Controller JavaFX per la schermata di gestione dei docenti.
 *
 * @author gruppo20
 * @date 07 Dicembre 2026
 * @version 1.0
 *
 */
package it.unibook.app.interfacciaUtente.controller;

import it.unibook.app.eccezioni.CancellazioneNegataException;
import it.unibook.app.eccezioni.ElementoNonTrovatoException;
import it.unibook.app.eccezioni.UniBookException;
import it.unibook.app.entita.Docente;
import it.unibook.app.gestori.GestoreAula;
import it.unibook.app.gestori.GestoreAutenticazione;
import it.unibook.app.gestori.GestoreDocente;
import it.unibook.app.gestori.GestorePrenotazione;
import java.io.IOException;
import java.net.URL;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.animation.FadeTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import javafx.util.Duration;

/**
 * @class GestioneDocentiController
 * @brief Gestore degli eventi dell'interfaccia grafica per l'anagrafica dei docenti.
 * @invariant I gestori della logica applicativa devono essere impostati prima di invocare operazioni sui dati.
 */
public class GestioneDocentiController implements Initializable {

    @FXML
    private TableView<Docente> docentiTable; ///< Tabella per la visualizzazione dell'elenco dei docenti.
    @FXML
    private TableColumn<Docente, String> nomeColumn; ///< Colonna relativa al nome del docente.
    @FXML
    private TableColumn<Docente, String> cognomeColumn; ///< Colonna relativa al cognome del docente.
    @FXML
    private TableColumn<Docente, String> emailColumn; ///< Colonna relativa all'indirizzo email del docente.
    @FXML
    private Button indietroButton; ///< Pulsante per tornare alla Homepage.
    @FXML
    private Button aggiungiButton; ///< Pulsante per aprire la schermata di inserimento docente.
    @FXML
    private Button modificaButton; ///< Pulsante per aprire la schermata di modifica del docente selezionato.
    @FXML
    private Button eliminaButton; ///< Pulsante per eliminare il docente selezionato.
    @FXML
    private TextField cognomeField; ///< Campo di testo per la ricerca per cognome.
    @FXML
    private TextField emailField; ///< Campo di testo per la ricerca per indirizzo email.
    @FXML
    private Button ricercaButton; ///< Pulsante per avviare la ricerca filtrata dei docenti.
    @FXML
    private Button logoutButton; ///< Pulsante per effettuare il logout dalla sessione.
    
    private GestoreAutenticazione gestoreAutenticazione; ///< Gestore per l'autenticazione utente.
    private GestoreDocente gestoreDocente; ///< Gestore per la logica dei docenti.
    private GestoreAula gestoreAula; ///< Gestore per la logica delle aule.
    private GestorePrenotazione gestorePrenotazione; ///< Gestore per la logica delle prenotazioni.
    

    /**
     * @brief Inizializza il controller alla creazione della scena FXML e configura le colonne della tabella dei docenti.
     * 
     * @param[in] url Percorso utilizzato per risolvere i riferimenti relativi all'oggetto radice.
     * @param[in] rb Risorse utilizzate per localizzare l'oggetto radice.
     * 
     * @post Le colonne della tabella sono collegate a nome, cognome ed e-mail del docente.
     * @post I pulsanti modifica ed elimina sono attivi solo quando è selezionato un docente.
     * @post Quando tutti i campi di ricerca vengono svuotati, la tabella torna a mostrare l'elenco completo.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        nomeColumn.setCellValueFactory(new PropertyValueFactory<>("nome"));
        cognomeColumn.setCellValueFactory(new PropertyValueFactory<>("cognome"));
        emailColumn.setCellValueFactory(new PropertyValueFactory<>("email"));
        modificaButton.disableProperty().bind(docentiTable.getSelectionModel().selectedItemProperty().isNull());
        eliminaButton.disableProperty().bind(docentiTable.getSelectionModel().selectedItemProperty().isNull());
        cognomeField.textProperty().addListener((obs, vecchio, nuovo) -> {
            if (nuovo.trim().isEmpty() && emailField.getText().trim().isEmpty()) {
                ricercaDocenti(null);
            }
        });
        emailField.textProperty().addListener((obs, vecchio, nuovo) -> {
            if (nuovo.trim().isEmpty() && cognomeField.getText().trim().isEmpty()) {
                ricercaDocenti(null);
            }
        });
    }    

    /**
     * @brief Torna dalla schermata di gestione docenti alla Homepage.
     * 
     * @param[in] event Evento generato dal clic sul pulsante indietro.
     * 
     * @post Viene visualizzata la schermata Homepage.
     * 
     * @see HomepageController
     */
    @FXML
    private void daGestioneDocentiAHomepage(ActionEvent event) {
        
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/it/unibook/app/interfacciaUtente/view/HomepageView.fxml"));
            Parent root = loader.load();
            HomepageController controller = loader.getController();
            controller.setGestori(this.gestoreAutenticazione, this.gestoreDocente, this.gestoreAula, this.gestorePrenotazione);

            Scene scene = indietroButton.getScene();
            Stage stage = (Stage) scene.getWindow();
            stage.setTitle("UniBook — Homepage");

            root.setOpacity(0.0);
            scene.setRoot(root);
            stage.setMaximized(true);

            FadeTransition fadeIn = new FadeTransition(Duration.millis(220), root);
            fadeIn.setFromValue(0.0);
            fadeIn.setToValue(1.0);
            fadeIn.play();
        } catch (IOException ex) {
            Alert errore = new Alert(Alert.AlertType.ERROR);
            errore.setTitle("UniBook — Errore");
            errore.setHeaderText("Errore di navigazione");
            errore.setContentText("Impossibile aprire la homepage.");
            errore.initOwner(docentiTable.getScene().getWindow());
            errore.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());
            errore.getDialogPane().getStyleClass().add("alert-errore");
            errore.showAndWait();
        }
    }

    /**
     * @brief Apre la schermata per registrare un nuovo docente.
     * 
     * @param[in] event Evento generato dal clic sul pulsante aggiungi.
     * 
     * @post La schermata "Aggiungi un docente" sostituisce la pagina corrente nella stessa finestra.
     * 
     * @see InserisciDocenteController
     */
    @FXML
    private void aggiungiDocente(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/it/unibook/app/interfacciaUtente/view/InserisciDocenteView.fxml"));
            Parent root = loader.load();
            InserisciDocenteController controller = loader.getController();
            controller.setGestoreDocente(this.gestoreDocente);

            Scene scene = aggiungiButton.getScene();
            Stage stage = (Stage) scene.getWindow();
            root.setUserData(scene.getRoot());
            root.getProperties().put("titolo", stage.getTitle());
            stage.setTitle("UniBook — Nuovo Docente");

            root.setOpacity(0.0);
            scene.setRoot(root);
            stage.setMaximized(true);

            FadeTransition fadeIn = new FadeTransition(Duration.millis(220), root);
            fadeIn.setFromValue(0.0);
            fadeIn.setToValue(1.0);
            fadeIn.play();
            
        } catch (IOException ex) {
            Alert errore = new Alert(Alert.AlertType.ERROR);
            errore.setTitle("UniBook — Errore");
            errore.setHeaderText("Errore di caricamento");
            errore.setContentText("Impossibile aprire il modulo di inserimento docente.");
            errore.initOwner(docentiTable.getScene().getWindow());
            errore.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());
            errore.getDialogPane().getStyleClass().add("alert-errore");
            errore.showAndWait();
        }
    }

    /**
     * @brief Apre la schermata per modificare un docente selezionato nella tabella.
     * 
     * @param[in] event Evento generato dal clic sul pulsante modifica.
     * 
     * @pre Un docente è selezionato in docentiTable.
     * 
     * @post La schermata "Modifica un docente" sostituisce la pagina corrente nella stessa finestra, a cui vengono passati gestoreDocente e il docente selezionato tramite setDocente.
     * 
     * @see ModificaDocenteController
     */
    @FXML
    private void modificaDocente(ActionEvent event) {
        
        Docente selezionato = docentiTable.getSelectionModel().getSelectedItem();

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/it/unibook/app/interfacciaUtente/view/ModificaDocenteView.fxml"));
            Parent root = loader.load();
            ModificaDocenteController controller = loader.getController();
            controller.setGestoreDocente(this.gestoreDocente);
            controller.setDocente(selezionato);

            Scene scene = modificaButton.getScene();
            Stage stage = (Stage) scene.getWindow();
            root.setUserData(scene.getRoot());
            root.getProperties().put("titolo", stage.getTitle());
            stage.setTitle("UniBook — Modifica Docente");

            root.setOpacity(0.0);
            scene.setRoot(root);
            stage.setMaximized(true);

            FadeTransition fadeIn = new FadeTransition(Duration.millis(220), root);
            fadeIn.setFromValue(0.0);
            fadeIn.setToValue(1.0);
            fadeIn.play();
        } catch (IOException ex) {
            Alert errore = new Alert(Alert.AlertType.ERROR);
            errore.setTitle("UniBook — Errore");
            errore.setHeaderText("Errore di caricamento");
            errore.setContentText("Impossibile aprire il modulo di modifica docente.");
            errore.initOwner(docentiTable.getScene().getWindow());
            errore.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());
            errore.getDialogPane().getStyleClass().add("alert-errore");
            errore.showAndWait();
        }
    }

    /**
     * @brief Rimuove il docente selezionato nella tabella dal sistema previa conferma.
     * 
     * @param[in] event Evento generato dal clic sul pulsante elimina.
     * 
     * @pre Un docente è selezionato in docentiTable.
     * 
     * @post Se il docente non ha prenotazioni in corso o future e l'operatore conferma, viene contrassegnato come eliminato e scompare dalla tabella.
     * @post Se ha prenotazioni in corso o future viene mostrato il motivo del rifiuto; se l'operatore annulla, l'archivio resta invariato.
     */
    @FXML
    private void eliminaDocente(ActionEvent event) {
        
        Docente selezionato = docentiTable.getSelectionModel().getSelectedItem();
        
        LocalDateTime adesso = LocalDateTime.now();
        try {
            this.gestoreDocente.verificaEliminazione(selezionato.getEmail(), adesso);
        } catch (ElementoNonTrovatoException | CancellazioneNegataException ex) {
            Alert errore = new Alert(Alert.AlertType.ERROR);
            errore.setTitle("UniBook — Errore");
            errore.setHeaderText("Eliminazione non consentita");
            errore.setContentText(ex.getMessage());
            errore.initOwner(docentiTable.getScene().getWindow());
            errore.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());
            errore.getDialogPane().getStyleClass().add("alert-errore");
            errore.showAndWait();
            return;
        }

        Alert conferma = new Alert(Alert.AlertType.CONFIRMATION);
        conferma.setTitle("UniBook — Conferma eliminazione");
        conferma.setHeaderText("Eliminare il docente selezionato?");
        conferma.setContentText("Docente: " + selezionato.getCognome() + " " + selezionato.getNome() + "\nE-mail: " + selezionato.getEmail());
        conferma.initOwner(docentiTable.getScene().getWindow());
        conferma.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());
        Optional<ButtonType> risposta = conferma.showAndWait();
        if (!risposta.isPresent() || risposta.get() != ButtonType.OK) {
            return;
        }

        try {
            this.gestoreDocente.eliminaDocente(selezionato.getEmail(), adesso);
        } catch (UniBookException ex) {
            Alert errore = new Alert(Alert.AlertType.ERROR);
            errore.setTitle("UniBook — Errore");
            errore.setHeaderText("Errore di salvataggio");
            errore.setContentText(ex.getMessage());
            errore.initOwner(docentiTable.getScene().getWindow());
            errore.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());
            errore.getDialogPane().getStyleClass().add("alert-errore");
            errore.showAndWait();
            return;
        }

        docentiTable.getItems().setAll(this.gestoreDocente.getDocentiTotali());
    }

    /**
     * @brief Filtra i docenti nella tabella in base a cognome o email inseriti.
     * 
     * @param[in] event Evento generato dal clic sul pulsante ricerca.
     * 
     * @pre gestoreDocente deve essere diverso da null.
     * 
     * @post docentiTable viene aggiornata con i soli docenti che soddisfano i criteri di ricerca.
     * @post Se nessun docente corrisponde alla ricerca viene mostrato il messaggio "Nessun docente trovato".
     * @post Se cognome ed e-mail sono entrambi compilati viene mostrato un avviso e la tabella resta invariata.
     */
    @FXML
    private void ricercaDocenti(ActionEvent event) {
        
        String cognome = cognomeField.getText().trim();
        String email = emailField.getText().trim();

        if (!cognome.isEmpty() && !email.isEmpty()) {
            Alert avviso = new Alert(Alert.AlertType.WARNING);
            avviso.setTitle("UniBook — Attenzione");
            avviso.setHeaderText("Troppi criteri di ricerca");
            avviso.setContentText("Compila un solo campo di ricerca: cognome oppure e-mail.");
            avviso.initOwner(docentiTable.getScene().getWindow());
            avviso.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());
            avviso.showAndWait();
            return;
        }

        String testo = cognome.isEmpty() ? email : cognome;
        List<Docente> trovati = this.gestoreDocente.ricercaDocente(testo);
        docentiTable.getItems().setAll(trovati);
        docentiTable.refresh();
        if (trovati.isEmpty() && !testo.isEmpty()) {
            Alert info = new Alert(Alert.AlertType.INFORMATION);
            info.setTitle("UniBook — Ricerca docenti");
            info.setHeaderText("Nessun docente trovato");
            info.setContentText("Nessun docente corrisponde al testo cercato.");
            info.initOwner(docentiTable.getScene().getWindow());
            info.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());
            info.showAndWait();
        }
    }
    
    /**
     * @brief Imposta i riferimenti ai gestori della logica applicativa.
     * 
     * @param[in] ga Gestore dell'autenticazione.
     * @param[in] gd Gestore dei docenti.
     * @param[in] gau Gestore delle aule.
     * @param[in] gp Gestore delle prenotazioni.
     * 
     * @pre I gestori forniti devono essere istanze valide.
     * 
     * @post I campi interni dei gestori sono valorizzati.
     * @post La tabella mostra l'elenco dei docenti non eliminati.
     */
    public void setGestori(GestoreAutenticazione ga, GestoreDocente gd, GestoreAula gau, GestorePrenotazione gp) {
        
        this.gestoreAutenticazione = ga;
        this.gestoreDocente = gd;
        this.gestoreAula = gau;
        this.gestorePrenotazione = gp;
        docentiTable.getItems().setAll(this.gestoreDocente.getDocentiTotali());
    }

    /**
     * @brief Esegue la disconnessione dell'utente e torna alla vista di login.
     * @param[in] event Evento generato dal clic sul pulsante logout.
     * @pre gestoreAutenticazione deve essere inizializzato.
     * @post La sessione viene chiusa e viene mostrata la schermata di login.
     * @see LoginController
     */
    @FXML
    private void logout(ActionEvent event) {
        
        this.gestoreAutenticazione.logout();
        
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/it/unibook/app/interfacciaUtente/view/LoginView.fxml"));
            Parent root = loader.load();
            LoginController controller = loader.getController();
            controller.setGestori(this.gestoreAutenticazione, this.gestoreDocente, this.gestoreAula, this.gestorePrenotazione);

            Scene scene = logoutButton.getScene();
            Stage stage = (Stage) scene.getWindow();
            stage.setTitle("UniBook — Accesso");

            root.setOpacity(0.0);
            scene.setRoot(root);
            stage.setMaximized(true);

            FadeTransition fadeIn = new FadeTransition(Duration.millis(220), root);
            fadeIn.setFromValue(0.0);
            fadeIn.setToValue(1.0);
            fadeIn.play();
        } catch (IOException ex) {
            Alert errore = new Alert(Alert.AlertType.ERROR);
            errore.setTitle("UniBook — Errore");
            errore.setHeaderText("Errore di navigazione");
            errore.setContentText("Impossibile tornare alla schermata di login.");
            errore.initOwner(docentiTable.getScene().getWindow());
            errore.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());
            errore.getDialogPane().getStyleClass().add("alert-errore");
            errore.showAndWait();
        }
    }
}