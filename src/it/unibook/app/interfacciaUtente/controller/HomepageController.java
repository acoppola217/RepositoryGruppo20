/**
 * @file HomepageController.java
 * @brief Controller JavaFX per la pagina principale (Homepage) dell'applicazione UniBook.
 * 
 * @author gruppo20
 * @date 07 Dicembre 2026
 * @version 1.0
 */
package it.unibook.app.interfacciaUtente.controller;

import it.unibook.app.eccezioni.DatiNonValidiException;
import it.unibook.app.entita.Aula;
import it.unibook.app.gestori.GestoreAula;
import it.unibook.app.gestori.GestoreAutenticazione;
import it.unibook.app.gestori.GestoreDocente;
import it.unibook.app.gestori.GestorePrenotazione;
import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.ResourceBundle;
import javafx.animation.FadeTransition;
import javafx.beans.InvalidationListener;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import javafx.util.Duration;

/**
 * @class HomepageController
 * @brief Gestore degli eventi e dei dati riepilogativi della schermata principale.
 * @invariant I gestori di sistema devono essere iniettati tramite setGestori() per popolare correttamente la dashboard.
 */
public class HomepageController implements Initializable {

    @FXML
    private Button logoutButton; ///< Pulsante per terminare la sessione utente.
    @FXML
    private Button gestioneDocentiButton; ///< Pulsante di navigazione verso la gestione docenti.
    @FXML
    private Button gestionePrenotazioniButton; ///< Pulsante di navigazione verso la gestione prenotazioni.
    @FXML
    private Label numDocentiLabel; ///< Etichetta che mostra il numero di docenti non eliminati.
    @FXML
    private Label numPrenotazioniTotaliLabel; ///< Etichetta che mostra il numero di prenotazioni in programma, cioè non ancora concluse.
    @FXML
    private Label numPrenotazioniGiornataLabel; ///< Etichetta che mostra il numero di prenotazioni nella giornata odierna.
    @FXML
    private TableColumn<Aula, String> codiceColumn; ///< Colonna del codice dell'aula disponibile.
    @FXML
    private TableColumn<Aula, String> nomeColumn; ///< Colonna del nome dell'aula disponibile.
    @FXML
    private TableColumn<Aula, Integer> pianoColumn; ///< Colonna del piano dell'aula disponibile.
    @FXML
    private TableColumn<Aula, String> edificioColumn; ///< Colonna del edificio dell'aula disponibile.
    @FXML
    private TableColumn<Aula, Integer> capienzaColumn; ///< Colonna della capienza dell'aula disponibile.
    @FXML
    private DatePicker filtroData; ///< Selettore della data per la verifica di disponibilità delle aule.
    @FXML
    private Button ricercaButton; ///< Pulsante per avviare la ricerca delle aule libere.
    @FXML
    private Button prenotaButton; ///< Pulsante per procedere alla prenotazione rapida dell'aula selezionata.
    @FXML
    private TextField oraInizio; ///< Campo di testo per l'orario di inizio della fascia da verificare.
    @FXML
    private TextField oraFine; ///< Campo di testo per l'orario di fine della fascia da verificare.
    @FXML
    private Label auleLibereLabel; ///< Etichetta di intestazione o ricerca relativa alle aule libere visualizzate.
    @FXML
    private Button gestioneAuleButton; ///< Pulsante di navigazione verso la gestione aule.
    @FXML
    private Label numAuleLabel; ///< Etichetta che mostra il numero di aule non eliminate.
    @FXML
    private TableView<Aula> auleDisponibiliTable; ///< Tabella che elenca le aule libere nella fascia oraria ricercata.
    
    private GestoreAutenticazione gestoreAutenticazione; ///< Gestore dell'autenticazione utente.
    private GestoreDocente gestoreDocente; ///< Gestore dei docenti.
    private GestoreAula gestoreAula; ///< Gestore delle aule.
    private GestorePrenotazione gestorePrenotazione; ///< Gestore delle prenotazioni.

    /**
     * @brief Inizializza il controller della Homepage e configura la tabella delle aule disponibili.
     * @param[in] url Percorso utilizzato per risolvere i riferimenti relativi all'oggetto radice.
     * @param[in] rb Risorse utilizzate per localizzare l'oggetto radice.
     * @post I componenti grafici della dashboard sono inizializzati.
     * @post Quando data, ora di inizio e ora di fine vengono svuotate, la tabella torna a mostrare le aule libere di oggi.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        codiceColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        nomeColumn.setCellValueFactory(new PropertyValueFactory<>("nome"));
        pianoColumn.setCellValueFactory(new PropertyValueFactory<>("piano"));
        edificioColumn.setCellValueFactory(new PropertyValueFactory<>("edificio"));
        capienzaColumn.setCellValueFactory(new PropertyValueFactory<>("capienza"));

        InvalidationListener ripristino = osservabile -> {
            boolean campiVuoti = filtroData.getEditor().getText().trim().isEmpty()
                    && oraInizio.getText().trim().isEmpty()
                    && oraFine.getText().trim().isEmpty();
            if (campiVuoti && gestoreAula != null) {
                filtroData.setValue(null);
                mostraAuleDisponibili(gestoreAula.getAuleLibereGiornata(LocalDate.now()), "Aule libere oggi");
            }
        };
        filtroData.getEditor().textProperty().addListener(ripristino);
        oraInizio.textProperty().addListener(ripristino);
        oraFine.textProperty().addListener(ripristino);
    }    

    /**
     * @brief Esegue il logout dell'utente e ritorna alla schermata di autenticazione.
     * @param[in] event Evento generato dal clic sul pulsante logout.
     * @pre gestoreAutenticazione deve essere inizializzato.
     * @post La sessione corrente viene chiusa e viene visualizzata la vista di login.
     * @see LoginController
     */
    @FXML
    private void logout(ActionEvent event) {
        if (gestoreAutenticazione != null) {
            gestoreAutenticazione.logout();
        }
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/it/unibook/app/interfacciaUtente/view/LoginView.fxml"));
            Parent root = loader.load();

            LoginController loginController = loader.getController();
            loginController.setGestori(gestoreAutenticazione, gestoreDocente, gestoreAula, gestorePrenotazione);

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
        } catch (IOException e) {
            Alert errore = new Alert(Alert.AlertType.ERROR);
            errore.setTitle("UniBook — Errore");
            errore.setHeaderText("Errore di navigazione");                        
            errore.setContentText("Impossibile tornare alla schermata di login."); 
            errore.initOwner(auleDisponibiliTable.getScene().getWindow());
            errore.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());
            errore.getDialogPane().getStyleClass().add("alert-errore");
            errore.showAndWait();
        }
    }

    /**
     * @brief Naviga dalla Homepage alla schermata di gestione dei docenti.
     * @param[in] event Evento generato dal clic sul pulsante gestione docenti.
     * @post La scena corrente cambia in GestioneDocenti.
     * @see GestioneDocentiController
     */
    @FXML
    private void daHomepageAGestioneDocenti(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/it/unibook/app/interfacciaUtente/view/GestioneDocentiView.fxml"));
            Parent root = loader.load();

            GestioneDocentiController controller = loader.getController();
            controller.setGestori(gestoreAutenticazione, gestoreDocente, gestoreAula, gestorePrenotazione);

            Scene scene = gestioneDocentiButton.getScene();
            Stage stage = (Stage) scene.getWindow();
            stage.setTitle("UniBook — Gestione Docenti");

            root.setOpacity(0.0);
            scene.setRoot(root);
            stage.setMaximized(true);

            FadeTransition fadeIn = new FadeTransition(Duration.millis(220), root);
            fadeIn.setFromValue(0.0);
            fadeIn.setToValue(1.0);
            fadeIn.play();
        } catch (IOException e) {
            Alert errore = new Alert(Alert.AlertType.ERROR);
            errore.setTitle("UniBook — Errore");
            errore.setHeaderText("Errore di navigazione");
            errore.setContentText("Impossibile aprire la schermata Gestione Docenti.");
            errore.initOwner(auleDisponibiliTable.getScene().getWindow());
            errore.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());
            errore.getDialogPane().getStyleClass().add("alert-errore");
            errore.showAndWait();
        }
    }

    /**
     * @brief Naviga dalla Homepage alla schermata di gestione delle prenotazioni.
     * @param[in] event Evento generato dal clic sul pulsante gestione prenotazioni.
     * @post La scena corrente cambia in GestionePrenotazioni.
     * @see GestionePrenotazioniController
     */
    @FXML
    private void daHomepageAGestionePrenotazioni(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/it/unibook/app/interfacciaUtente/view/GestionePrenotazioniView.fxml"));
            Parent root = loader.load();

            GestionePrenotazioniController controller = loader.getController();
            controller.setGestori(gestoreAutenticazione, gestoreDocente, gestoreAula, gestorePrenotazione);

            Scene scene = gestionePrenotazioniButton.getScene();
            Stage stage = (Stage) scene.getWindow();
            stage.setTitle("UniBook — Gestione Prenotazioni");

            root.setOpacity(0.0);
            scene.setRoot(root);
            stage.setMaximized(true);

            FadeTransition fadeIn = new FadeTransition(Duration.millis(220), root);
            fadeIn.setFromValue(0.0);
            fadeIn.setToValue(1.0);
            fadeIn.play();
        } catch (IOException e) {
            Alert errore = new Alert(Alert.AlertType.ERROR);
            errore.setTitle("UniBook — Errore");
            errore.setHeaderText("Errore di navigazione");
            errore.setContentText("Impossibile aprire la schermata Gestione Prenotazioni.");
            errore.initOwner(auleDisponibiliTable.getScene().getWindow());
            errore.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());
            errore.getDialogPane().getStyleClass().add("alert-errore");
            errore.showAndWait();
        }
    }

    /**
     * @brief Apre la schermata di inserimento prenotazione nella stessa finestra, precompilando eventualmente i dati selezionati.
     * @param[in] event Evento generato dal clic sul pulsante prenota.
     * @post La scena corrente cambia in InserisciPrenotazione; se è selezionata un'aula, il form viene compilato tramite precompila.
     * @see InserisciPrenotazioneController
     */
    @FXML
    private void vaiAAggiungiPrenotazione(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/it/unibook/app/interfacciaUtente/view/InserisciPrenotazioneView.fxml"));
            Parent root = loader.load();

            InserisciPrenotazioneController controller = loader.getController();
            controller.setGestorePrenotazione(gestorePrenotazione);

            Aula aulaSelezionata = auleDisponibiliTable.getSelectionModel().getSelectedItem();
            if (aulaSelezionata != null) {
                LocalDate dataRicerca = filtroData.getValue();
                LocalTime inizioRicerca = null;
                LocalTime fineRicerca = null;

                DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("H:mm");
                try {
                    if (oraInizio.getText() != null && !oraInizio.getText().trim().isEmpty()) {
                        inizioRicerca = LocalTime.parse(oraInizio.getText().trim(), timeFormatter);
                    }
                    if (oraFine.getText() != null && !oraFine.getText().trim().isEmpty()) {
                        fineRicerca = LocalTime.parse(oraFine.getText().trim(), timeFormatter);
                    }
                } catch (DateTimeParseException ignored) {
                    
                }

                controller.precompila(aulaSelezionata, dataRicerca, inizioRicerca, fineRicerca);
            }

            Scene scene = prenotaButton.getScene();
            Stage stage = (Stage) scene.getWindow();
            stage.setTitle("UniBook — Nuova Prenotazione");

            root.setOpacity(0.0);
            scene.setRoot(root);
            stage.setMaximized(true);

            FadeTransition fadeIn = new FadeTransition(Duration.millis(220), root);
            fadeIn.setFromValue(0.0);
            fadeIn.setToValue(1.0);
            fadeIn.play();

        } catch (IOException e) {
            Alert errore = new Alert(Alert.AlertType.ERROR);
            errore.setTitle("UniBook — Errore");
            errore.setHeaderText("Errore di caricamento");
            errore.setContentText("Impossibile aprire il modulo di inserimento prenotazione.");
            errore.initOwner(auleDisponibiliTable.getScene().getWindow());
            errore.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());
            errore.getDialogPane().getStyleClass().add("alert-errore");
            errore.showAndWait();
        }
    }
    
    /**
     * @brief Aggiorna i contatori statistici mostrati nelle etichette di riepilogo della dashboard.
     * @pre I gestori (docenti, aule, prenotazioni) devono essere stati inizializzati.
     * @post Le label numDocentiLabel, numAuleLabel, numPrenotazioniTotaliLabel e numPrenotazioniGiornataLabel riflettono lo stato attuale del sistema.
     */
    private void aggiornaRiepilogo(){
        if (gestoreDocente != null) {
            numDocentiLabel.setText(String.valueOf(gestoreDocente.getDocentiTotali().size()));
        }
        if (gestoreAula != null) {
            numAuleLabel.setText(String.valueOf(gestoreAula.getAuleTotali().size()));
        }
        if (gestorePrenotazione != null) {
            List<?> inProgramma = gestorePrenotazione.getPrenotazioniInProgramma(LocalDateTime.now());
            List<?> giornata = gestorePrenotazione.getPrenotazioniGiornata(LocalDate.now());
            numPrenotazioniTotaliLabel.setText(String.valueOf(inProgramma != null ? inProgramma.size() : 0));
            numPrenotazioniGiornataLabel.setText(String.valueOf(giornata != null ? giornata.size() : 0));
        }
    }
    
    /**
     * @brief Inietta i gestori di business nel controller e aggiorna i dati della dashboard.
     * @param[in] ga Gestore dell'autenticazione.
     * @param[in] gd Gestore dei docenti.
     * @param[in] gau Gestore delle aule.
     * @param[in] gp Gestore delle prenotazioni.
     * @pre Tutti i gestori passati devono essere istanze valide.
     * @post I gestori interni sono impostati e il riepilogo della dashboard è aggiornato.
     */
    public void setGestori(GestoreAutenticazione ga, GestoreDocente gd, GestoreAula gau, GestorePrenotazione gp){
        this.gestoreAutenticazione = ga;
        this.gestoreDocente = gd;
        this.gestoreAula = gau;
        this.gestorePrenotazione = gp;

        aggiornaRiepilogo();
        mostraAuleDisponibili(gestoreAula.getAuleLibereGiornata(LocalDate.now()), "Aule libere oggi");
    }
    
    /**
     * @brief Popola la tabella delle aule disponibili e aggiorna l'intestazione descrittiva.
     * @param[in] aule Lista delle aule risultate libere da mostrare in tabella.
     * @param[in] titolo Testo descrittivo da assegnare all'etichetta auleLibereLabel.
     * @pre aule e titolo non devono essere null.
     * @post auleDisponibiliTable contiene gli elementi di aule e auleLibereLabel mostra titolo.
     */
    private void mostraAuleDisponibili(List<Aula> aule, String titolo){
        auleDisponibiliTable.setItems(FXCollections.observableArrayList(aule));
        auleLibereLabel.setText(titolo);
    }

    /**
     * @brief Naviga dalla Homepage alla schermata di gestione delle aule.
     * @param[in] event Evento generato dal clic sul pulsante gestione aule.
     * @post La scena corrente cambia in GestioneAule.
     * @see GestioneAuleController
     */
    @FXML
    private void daHomepageAGestioneAule(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/it/unibook/app/interfacciaUtente/view/GestioneAuleView.fxml"));
            Parent root = loader.load();

            GestioneAuleController controller = loader.getController();
            controller.setGestori(gestoreAutenticazione, gestoreDocente, gestoreAula, gestorePrenotazione);

            Scene scene = gestioneAuleButton.getScene();
            Stage stage = (Stage) scene.getWindow();
            stage.setTitle("UniBook — Gestione Aule");

            root.setOpacity(0.0);
            scene.setRoot(root);
            stage.setMaximized(true);

            FadeTransition fadeIn = new FadeTransition(Duration.millis(220), root);
            fadeIn.setFromValue(0.0);
            fadeIn.setToValue(1.0);
            fadeIn.play();
        } catch (IOException e) {
            Alert errore = new Alert(Alert.AlertType.ERROR);
            errore.setTitle("UniBook — Errore");
            errore.setHeaderText("Errore di navigazione");
            errore.setContentText("Impossibile aprire la schermata Gestione Aule.");
            errore.initOwner(auleDisponibiliTable.getScene().getWindow());
            errore.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());
            errore.getDialogPane().getStyleClass().add("alert-errore");
            errore.showAndWait();
        }
    }

    /**
     * @brief Ricerca le aule libere in base alla data e all'intervallo orario specificati.
     * @param[in] event Evento generato dal clic sul pulsante ricerca.
     * @pre gestoreAula non è null.
     * @post Se data e orari sono validi, auleDisponibiliTable contiene le aule libere nell'intervallo richiesto e auleLibereLabel indica data e fascia oraria.
     * @post Se data e orari sono vuoti, auleDisponibiliTable torna a mostrare le aule libere di oggi.
     * @post Altrimenti viene mostrato un messaggio di errore e la tabella resta invariata.
     */
    @FXML
    private void ricercaAuleDisponibili(ActionEvent event) {
        if (filtroData.getEditor().getText().trim().isEmpty()) {
            filtroData.setValue(null);
        }
        LocalDate dataSelezionata = filtroData.getValue();
        String inizioTesto = oraInizio.getText() != null ? oraInizio.getText().trim() : "";
        String fineTesto = oraFine.getText() != null ? oraFine.getText().trim() : "";
        
        if (dataSelezionata == null && inizioTesto.isEmpty() && fineTesto.isEmpty()) {
            mostraAuleDisponibili(gestoreAula.getAuleLibereGiornata(LocalDate.now()), "Aule libere oggi");
            return;
        }

        if (dataSelezionata == null || inizioTesto.isEmpty() || fineTesto.isEmpty()) {
            Alert errore = new Alert(Alert.AlertType.ERROR);
            errore.setTitle("UniBook — Errore");
            errore.setHeaderText("Parametri di ricerca mancanti");
            errore.setContentText("Inserisci la data, l'ora di inizio e l'ora di fine.");
            errore.initOwner(auleDisponibiliTable.getScene().getWindow());
            errore.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());
            errore.getDialogPane().getStyleClass().add("alert-errore");
            errore.showAndWait();
            return;
        }

        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("H:mm");
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        try {
            LocalTime inizio = LocalTime.parse(inizioTesto, timeFormatter);
            LocalTime fine = LocalTime.parse(fineTesto, timeFormatter);
    
            List<Aula> libere = gestoreAula.ricercaAuleDisponibili(dataSelezionata, inizio, fine);
            String titolo = "Aule libere il " + dataSelezionata.format(dateFormatter)
                + " dalle " + inizio.format(DateTimeFormatter.ofPattern("HH:mm"))
                + " alle " + fine.format(DateTimeFormatter.ofPattern("HH:mm"));
            mostraAuleDisponibili(libere, titolo);

        } catch (DateTimeParseException e) {
            Alert errore = new Alert(Alert.AlertType.ERROR);
            errore.setTitle("UniBook — Errore");
            errore.setHeaderText("Formato orario non valido");
            errore.setContentText("Inserisci gli orari nel formato HH:mm (es. 09:00 e 11:00).");
            errore.initOwner(auleDisponibiliTable.getScene().getWindow());
            errore.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());
            errore.getDialogPane().getStyleClass().add("alert-errore");
            errore.showAndWait();
        } catch (DatiNonValidiException e) {
            Alert errore = new Alert(Alert.AlertType.ERROR);
            errore.setTitle("UniBook — Errore");
            errore.setHeaderText("Intervallo non valido");
            errore.setContentText(e.getMessage());
            errore.initOwner(auleDisponibiliTable.getScene().getWindow());
            errore.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());
            errore.getDialogPane().getStyleClass().add("alert-errore");
            errore.showAndWait();
        }
    }
}
