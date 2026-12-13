/**
 * @file GestioneAuleController.java
 * @brief Controller JavaFX per la schermata di gestione delle aule.
 * 
 * @author gruppo20
 * @date 07 Dicembre 2026
 * @version 1.0
 *
 */

package it.unibook.app.interfacciaUtente.controller;

import it.unibook.app.eccezioni.DatiNonValidiException;
import it.unibook.app.eccezioni.UniBookException;
import it.unibook.app.entita.Aula;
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
 * @class GestioneAuleController
 * @brief Gestore degli eventi dell'interfaccia grafica per l'anagrafica delle aule.
 * @invariant I riferimenti ai gestori di business devono essere inizializzati 
 *  tramite setGestori() prima di eseguire operazioni sui dati.
 * 
 */
public class GestioneAuleController implements Initializable {

    @FXML
    private TableColumn<Aula, String> codiceColumn; ///< Colonna relativa al codice identificativo dell'aula.
    @FXML
    private TableColumn<Aula, String> nomeColumn; ///< Colonna relativa al nome dell'aula.
    @FXML
    private TableColumn<Aula, Integer> pianoColumn; ///< Colonna relativa al piano in cui è situata l'aula.
    @FXML
    private TableColumn<Aula, String> edificioColumn; ///< Colonna relativa all'edificio di appartenenza dell'aula.
    @FXML
    private TableColumn<Aula, Integer> capienzaColumn; ///< Colonna relativa alla capienza massima di posti dell'aula.
    @FXML
    private Button indietroButton; ///< Pulsante per tornare alla schermata principale (Homepage).
    @FXML
    private Button aggiungiButton; ///< Pulsante per aprire la vista di inserimento di una nuova aula.
    @FXML
    private Button modificaButton; ///< Pulsante per aprire la vista di modifica dell'aula selezionata.
    @FXML
    private Button eliminaButton; ///< Pulsante per rimuovere l'aula selezionata dal sistema.
    @FXML
    private TextField nomeField; ///< Campo di testo per filtrare le aule per nome.
    @FXML
    private TextField codiceField; ///< Campo di testo per filtrare le aule per codice.
    @FXML
    private TextField capienzaField; ///< Campo di testo per filtrare le aule per capienza minima.
    @FXML
    private Button ricercaButton; ///< Pulsante per eseguire la ricerca filtrata delle aule.
    @FXML
    private Button logoutButton; ///< Pulsante per effettuare la disconnessione dell'utente.
    @FXML
    private TableView<Aula> auleTable; ///< Tabella principale per la visualizzazione dell'elenco delle aule.
    
    private GestoreAutenticazione gestoreAutenticazione; ///< Gestore per le operazioni di autenticazione e sessione.
    private GestoreDocente gestoreDocente; ///< Gestore per la logica relativa ai docenti.
    private GestoreAula gestoreAula; ///< Gestore per la logica relativa alle aule.
    private GestorePrenotazione gestorePrenotazione; ///< Gestore per la logica relativa alle prenotazioni.
    
    

    /**
     * @brief Inizializza il controller dopo il caricamento del file FXML e configura le colonne della tabella delle aule.
     * @param[in] url Percorso utilizzato per risolvere i riferimenti relativi all'oggetto radice.
     * @param[in] rb Risorse utilizzate per localizzare l'oggetto radice.
     * @post I componenti grafici della vista sono pronti per l'interazione.
     * @post Quando tutti i campi di ricerca vengono svuotati, la tabella torna a mostrare l'elenco completo.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        codiceColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        nomeColumn.setCellValueFactory(new PropertyValueFactory<>("nome"));
        pianoColumn.setCellValueFactory(new PropertyValueFactory<>("piano"));
        edificioColumn.setCellValueFactory(new PropertyValueFactory<>("edificio"));
        capienzaColumn.setCellValueFactory(new PropertyValueFactory<>("capienza"));

        modificaButton.disableProperty().bind(auleTable.getSelectionModel().selectedItemProperty().isNull());
        eliminaButton.disableProperty().bind(auleTable.getSelectionModel().selectedItemProperty().isNull());
        
        nomeField.textProperty().addListener((obs, vecchio, nuovo) -> {
            if (!nuovo.isEmpty()) {
                codiceField.clear();
                capienzaField.clear();
            } else if (codiceField.getText().isEmpty() && capienzaField.getText().isEmpty()) {
                ricercaAule(null);
            }
        });
        codiceField.textProperty().addListener((obs, vecchio, nuovo) -> {
            if (!nuovo.isEmpty()) {
                nomeField.clear();
                capienzaField.clear();
            } else if (nomeField.getText().isEmpty() && capienzaField.getText().isEmpty()) {
                ricercaAule(null);
            }
        });
        capienzaField.textProperty().addListener((obs, vecchio, nuovo) -> {
            if (!nuovo.isEmpty()) {
                nomeField.clear();
                codiceField.clear();
            } else if (nomeField.getText().isEmpty() && codiceField.getText().isEmpty()) {
                ricercaAule(null);
            }
        });
    }    


    /**
     * @brief Apre l'interfaccia dedicata all'inserimento di una nuova aula.
     * @param[in] event Evento generato dal clic sul pulsante aggiungi.
     * @post La schermata "Aggiungi un'aula" sostituisce la pagina corrente nella stessa finestra.
     * @see InserisciAulaController
     */
    @FXML
    private void aggiungiAula(ActionEvent event) {
        
        try {
            
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/it/unibook/app/interfacciaUtente/view/InserisciAulaView.fxml"));
            Parent root = loader.load();

            InserisciAulaController controller = loader.getController();
            controller.setGestoreAula(gestoreAula);

            Scene scene = aggiungiButton.getScene();
            Stage stage = (Stage) scene.getWindow();
            root.setUserData(scene.getRoot());
            root.getProperties().put("titolo", stage.getTitle());
            stage.setTitle("UniBook — Nuova Aula");

            root.setOpacity(0.0);
            scene.setRoot(root);
            stage.setMaximized(true);

            FadeTransition fadeIn = new FadeTransition(Duration.millis(220), root);
            fadeIn.setFromValue(0.0);
            fadeIn.setToValue(1.0);
            fadeIn.play();
            
        } catch (IOException ex) {
            
            Alert alert = new Alert(Alert.AlertType.ERROR, "Impossibile aprire il modulo di inserimento aula.");
            alert.initOwner(auleTable.getScene().getWindow());
            alert.setTitle("UniBook — Errore");
            alert.setHeaderText("Errore di caricamento");
            alert.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());
            alert.getDialogPane().getStyleClass().add("alert-errore");
            alert.showAndWait();
            
        }
        
    }

    /**
     * @brief Apre l'interfaccia dedicata alla modifica dell'aula attualmente selezionata nella tabella.
     * @param[in] event Evento generato dal clic sul pulsante modifica.
     * @pre Un'aula deve essere selezionata in auleTable.
     * @post La schermata "Modifica un'aula" sostituisce la pagina corrente nella stessa finestra, a cui vengono passati gestoreAula e l'aula selezionata tramite setAula.
     * @see ModificaAulaController
     */
    @FXML
    private void modificaAula(ActionEvent event) {
        
        Aula selezionata = auleTable.getSelectionModel().getSelectedItem();
        if (selezionata == null)
            return;
        

        try {
            
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/it/unibook/app/interfacciaUtente/view/ModificaAulaView.fxml"));
            Parent root = loader.load();

            ModificaAulaController controller = loader.getController();
            controller.setGestoreAula(gestoreAula);
            controller.setAula(selezionata);

            Scene scene = modificaButton.getScene();
            Stage stage = (Stage) scene.getWindow();
            root.setUserData(scene.getRoot());
            root.getProperties().put("titolo", stage.getTitle());
            stage.setTitle("UniBook — Modifica Aula");

            root.setOpacity(0.0);
            scene.setRoot(root);
            stage.setMaximized(true);

            FadeTransition fadeIn = new FadeTransition(Duration.millis(220), root);
            fadeIn.setFromValue(0.0);
            fadeIn.setToValue(1.0);
            fadeIn.play();
            
        } catch (IOException ex) {
            
            Alert alert = new Alert(Alert.AlertType.ERROR, "Impossibile aprire il modulo di modifica aula.");
            alert.initOwner(auleTable.getScene().getWindow());
            alert.setTitle("UniBook — Errore");
            alert.setHeaderText("Errore di caricamento");
            alert.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());
            alert.getDialogPane().getStyleClass().add("alert-errore");
            alert.showAndWait();
            
        }
        
    }

    /**
     * @brief Elimina l'aula selezionata nella tabella previa conferma.
     * @param[in] event Evento generato dal clic sul pulsante elimina.
     * @pre Un'aula deve essere selezionata in auleTable.
     * @post Se l'aula non ha prenotazioni in corso o future e l'operatore conferma, viene contrassegnata come eliminata e scompare dalla tabella.
     * @post Se ha prenotazioni in corso o future viene mostrato il motivo del rifiuto; se l'operatore annulla, l'archivio resta invariato.
     */
    @FXML
    private void eliminaAula(ActionEvent event) {
        
        Aula selezionata = auleTable.getSelectionModel().getSelectedItem();
        if (selezionata == null)
            return;
        
        try {
            
            gestoreAula.verificaEliminazione(selezionata.getId(), LocalDateTime.now());

            Alert conferma = new Alert(Alert.AlertType.CONFIRMATION);
            conferma.initOwner(eliminaButton.getScene().getWindow());
            conferma.setTitle("UniBook — Conferma eliminazione");
            conferma.setHeaderText("Eliminare l'aula selezionata?");
            conferma.setContentText(selezionata.getId() + " - " + selezionata.getNome());
            conferma.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());
            Optional<ButtonType> risposta = conferma.showAndWait();
            
            if (!risposta.isPresent() || risposta.get() != ButtonType.OK)
                return;

            gestoreAula.eliminaAula(selezionata.getId(), LocalDateTime.now());
            auleTable.getItems().setAll(gestoreAula.getAuleTotali());
            
        } catch (UniBookException ex) {
            
            Alert alert = new Alert(Alert.AlertType.ERROR, ex.getMessage());
            alert.initOwner(auleTable.getScene().getWindow());
            alert.setTitle("UniBook — Errore");
            alert.setHeaderText("Impossibile eliminare l'aula");
            alert.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());
            alert.getDialogPane().getStyleClass().add("alert-errore");
            alert.showAndWait();
            
        }
        
    }

    
    /**
     * @brief Inietta i gestori della logica applicativa nel controller.
     * @param[in] ga Istanza del gestore dell'autenticazione.
     * @param[in] gd Istanza del gestore dei docenti.
     * @param[in] gau Istanza del gestore delle aule.
     * @param[in] gp Istanza del gestore delle prenotazioni.
     * @pre Tutti i parametri passati devono essere istanze valide (non null).
     * @post Gli attributi interni dei gestori sono inizializzati e pronti all'uso.
     * @post La tabella mostra l'elenco delle aule non eliminate.
     */
    public void setGestori(GestoreAutenticazione ga, GestoreDocente gd, GestoreAula gau, GestorePrenotazione gp){
        
        this.gestoreAutenticazione = ga;
        this.gestoreDocente = gd;
        this.gestoreAula = gau;
        this.gestorePrenotazione = gp;
        auleTable.getItems().setAll(gestoreAula.getAuleTotali());
        
    }

    /**
     * @brief Termina la sessione corrente e riporta l'utente alla schermata di login.
     * @param[in] event Evento generato dal clic sul pulsante logout.
     * @pre gestoreAutenticazione deve essere inizializzato.
     * @post La sessione utente viene invalidata e viene caricata la schermata di login.
     * @see LoginController
     */
    @FXML
    private void logout(ActionEvent event) {
        
        gestoreAutenticazione.logout();
        try {
            
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/it/unibook/app/interfacciaUtente/view/LoginView.fxml"));
            Parent root = loader.load();

            LoginController controller = loader.getController();
            controller.setGestori(gestoreAutenticazione, gestoreDocente, gestoreAula, gestorePrenotazione);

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
            
            Alert alert = new Alert(Alert.AlertType.ERROR, "Impossibile tornare alla schermata di login.");
            alert.initOwner(auleTable.getScene().getWindow());
            alert.setTitle("UniBook — Errore");
            alert.setHeaderText("Errore di navigazione");
            alert.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());
            alert.getDialogPane().getStyleClass().add("alert-errore");
            alert.showAndWait();
            
        }
        
    }

    /**
     * @brief Filtra l'elenco delle aule visualizzate in base ai criteri inseriti nei campi di ricerca.
     * @param[in] event Evento generato dal clic sul pulsante ricerca.
     * @pre gestoreAula deve essere diverso da null.
     * @post La tabella auleTable mostra solo le aule corrispondenti ai filtri di nome, codice e capienza.
     */
    @FXML
    private void ricercaAule(ActionEvent event) {
    
        String errore = null;
        try {

            String nome = nomeField.getText().trim();
            String codice = codiceField.getText().trim();
            String capienza = capienzaField.getText().trim();

            List<Aula> risultato;
            if (!nome.isEmpty())
                risultato = gestoreAula.ricercaPerNome(nome);
            else if (!codice.isEmpty())
                risultato = gestoreAula.ricercaPerCodice(codice);
            else if (!capienza.isEmpty())
                risultato = gestoreAula.ricercaPerCapienzaMinima(Integer.parseInt(capienza));
            else
                risultato = gestoreAula.getAuleTotali();

            auleTable.getItems().setAll(risultato);
            auleTable.refresh();

            if (risultato.isEmpty() && !(nome.isEmpty() && codice.isEmpty() && capienza.isEmpty())) {
                Alert info = new Alert(Alert.AlertType.INFORMATION);
                info.setTitle("UniBook — Ricerca aule");
                info.setHeaderText("Nessuna aula trovata");
                info.setContentText("Nessuna aula corrisponde al criterio di ricerca.");
                info.initOwner(auleTable.getScene().getWindow());
                info.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());
                info.showAndWait();
            }

        } catch (NumberFormatException ex) {

            errore = "La capienza deve essere un numero intero.";

        } catch (DatiNonValidiException ex) {

            errore = ex.getMessage();

        }

        if (errore != null) {

            Alert alert = new Alert(Alert.AlertType.ERROR, errore);
            alert.initOwner(auleTable.getScene().getWindow());
            alert.setTitle("UniBook — Errore");
            alert.setHeaderText("Capienza non valida");
            alert.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());
            alert.getDialogPane().getStyleClass().add("alert-errore");
            alert.showAndWait();

        }

    }

    /**
     * @brief Reindirizza l'utente dalla schermata di gestione aule alla Homepage.
     * @param[in] event Evento generato dal clic sul pulsante indietro.
     * @post La scena attiva viene cambiata nella vista Homepage.
     * @see HomepageController
     */
    @FXML
    private void daGestioneAuleAHomepage(ActionEvent event) {
        
        try {
            
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/it/unibook/app/interfacciaUtente/view/HomepageView.fxml"));
            Parent root = loader.load();

            HomepageController controller = loader.getController();
            controller.setGestori(gestoreAutenticazione, gestoreDocente, gestoreAula, gestorePrenotazione);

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
            
            Alert alert = new Alert(Alert.AlertType.ERROR, "Impossibile tornare alla Homepage.");
            alert.initOwner(auleTable.getScene().getWindow());
            alert.setTitle("UniBook — Errore");
            alert.setHeaderText("Errore di navigazione");
            alert.getDialogPane().getStylesheets().add(getClass().getResource("/it/unibook/app/interfacciaUtente/view/style.css").toExternalForm());
            alert.getDialogPane().getStyleClass().add("alert-errore");
            alert.showAndWait();
            
        }
        
    }
    
}