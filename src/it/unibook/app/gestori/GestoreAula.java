/**
 * @file GestoreAula.java
 *
 * @brief Gestisce le operazioni sulle aule.
 *
 * @author gruppo20
 * @date 07 Dicembre 2026
 * @version 1.0
 */
package it.unibook.app.gestori;

import it.unibook.app.archivio.GestoreDati;
import it.unibook.app.entita.Aula;
import it.unibook.app.eccezioni.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import java.util.List;

/**
 * @brief Gestore delle aule.
 *
 * Si occupa di inserire, modificare, eliminare e cercare le aule.
 * Controlla che i dati siano corretti e che le operazioni rispettino le regole del sistema. 
 * Dopo ogni modifica salva i dati nell'archivio.
 */
public class GestoreAula {

    private GestoreDati gestoreDati;  ///< Gestore usato per accedere all'archivio.

    /**
     * @brief Crea il gestore delle aule.
     *
     * @param[in] gestoreDati Gestore utilizzato per accedere all'archivio.
     *
     * @pre gestoreDati non è null.
     */
    public GestoreAula(GestoreDati gestoreDati) {

        //da implementare

    }
    
    /**
     * @brief Verifica i dati di una nuova aula senza modificare l'archivio.
     *
     * Va chiamato dal controller prima di chiedere la conferma all'operatore.
     * Esegue gli stessi controlli di inserisciAula.
     *
     * @param[in] codice Codice univoco dell'aula.
     * @param[in] nome Nome dell'aula.
     * @param[in] edificio Edificio in cui si trova.
     * @param[in] piano Piano in cui si trova.
     * @param[in] capienza Numero di posti disponibili.
     *
     * @post L'archivio non viene modificato.
     *
     * @throws DatiNonValidiException Se un campo obbligatorio è vuoto o la capienza non è positiva.
     * @throws ElementoDuplicatoException Se esiste già un'aula con lo stesso codice, anche se eliminata.
     */
    public void verificaInserimento(String codice, String nome, String edificio, int piano, int capienza) throws DatiNonValidiException, ElementoDuplicatoException {
        //da implementare
    }
    
    /**
     * @brief Inserisce una nuova aula nell'archivio.
     *
     * @param[in] codice Codice univoco dell'aula.
     * @param[in] nome Nome dell'aula.
     * @param[in] edificio Edificio in cui si trova.
     * @param[in] piano Piano in cui si trova.
     * @param[in] capienza Numero di posti disponibili.
     *
     * @pre codice, nome ed edificio non sono null né vuoti.
     * @pre capienza > 0.
     * @pre Non deve esistere già un'aula con lo stesso codice.
     * @post La nuova aula viene aggiunta all'archivio.
     * @post Le modifiche vengono salvate su file.
     * @post Se il salvataggio su file non va a buon fine, i dati in memoria tornano allo stato precedente l'operazione.
     *
     * @throws DatiNonValidiException Se un campo obbligatorio è vuoto o la capienza non è positiva.
     * @throws ElementoDuplicatoException Se esiste già un'aula con lo stesso codice, anche se eliminata.
     * @throws ArchivioException Se il salvataggio su file non va a buon fine; l'operazione viene annullata.
     */
    public void inserisciAula(String codice, String nome, String edificio, int piano, int capienza) throws DatiNonValidiException, ElementoDuplicatoException, ArchivioException {

        //da implementare

    }
    
    /**
     * @brief Verifica i nuovi dati di un'aula esistente senza modificare l'archivio.
     *
     * Va chiamato dal controller prima di chiedere la conferma all'operatore.
     * Esegue gli stessi controlli di modificaAula.
     *
     * @param[in] codice Codice dell'aula da modificare.
     * @param[in] nome Nuovo nome dell'aula.
     * @param[in] edificio Nuovo edificio.
     * @param[in] piano Nuovo piano.
     * @param[in] capienza Nuovo numero di posti.
     *
     * @post L'archivio non viene modificato.
     *
     * @throws DatiNonValidiException Se un campo obbligatorio è vuoto o la capienza non è positiva.
     * @throws ElementoNonTrovatoException Se l'aula con il codice specificato non esiste o è eliminata.
     */
    public void verificaModifica(String codice, String nome, String edificio, int piano, int capienza) throws DatiNonValidiException, ElementoNonTrovatoException {

        //da implementare

    }

    /**
     * @brief Modifica i dati di un'aula già presente nell'archivio.
     *
     * Il codice dell'aula non può essere modificato.
     *
     * @param[in] codice Codice dell'aula da modificare.
     * @param[in] nome Nuovo nome dell'aula.
     * @param[in] edificio Nuovo edificio.
     * @param[in] piano Nuovo piano.
     * @param[in] capienza Nuovo numero di posti.
     *
     * @pre codice identifica un'aula presente e non eliminata.
     * @pre nome ed edificio non sono null né vuoti.
     * @pre capienza > 0.
     * @post I dati dell'aula vengono aggiornati.
     * @post Le modifiche vengono salvate su file.
     * @post Se il salvataggio su file non va a buon fine, i dati in memoria tornano allo stato precedente l'operazione.
     *
     * @throws DatiNonValidiException Se un campo obbligatorio è vuoto o la capienza non è positiva.
     * @throws ElementoNonTrovatoException Se l'aula con il codice specificato non esiste o è eliminata.
     * @throws ArchivioException Se il salvataggio su file non va a buon fine; l'operazione viene annullata.
     */
    public void modificaAula(String codice, String nome, String edificio, int piano, int capienza) throws DatiNonValidiException, ElementoNonTrovatoException, ArchivioException {

        //da implementare

    }
    
    /**
     * @brief Verifica che un'aula possa essere eliminata, senza modificare l'archivio.
     *
     * Va chiamato dal controller prima di chiedere la conferma all'operatore.
     * Esegue gli stessi controlli di eliminaAula.
     *
     * @param[in] codice Codice dell'aula da eliminare.
     * @param[in] adesso Data e ora attuali, usate per stabilire quali prenotazioni non sono concluse.
     *
     * @pre adesso non è null.
     * @post L'archivio non viene modificato.
     *
     * @throws ElementoNonTrovatoException Se l'aula con il codice specificato non esiste o è eliminata.
     * @throws CancellazioneNegataException Se l'aula ha prenotazioni in corso o future.
     */
    public void verificaEliminazione(String codice, LocalDateTime adesso) throws ElementoNonTrovatoException, CancellazioneNegataException {

        //da implementare

    }
    
    /**
     * @brief Elimina un'aula dall'archivio.
     *
     * L'eliminazione è logica: l'aula rimane nell'archivio per conservare
     * lo storico delle prenotazioni concluse, ma non può più essere prenotata.
     * L'operazione è possibile solo se non ci sono prenotazioni
     * che devono ancora concludersi.
     *
     * @param[in] codice Codice dell'aula da eliminare.
     * @param[in] adesso Data e ora attuali, usate per controllare lo stato delle prenotazioni.
     *
     * @pre Deve esistere un'aula non eliminata con il codice specificato.
     * @pre L'aula non deve avere prenotazioni non ancora concluse.
     * @pre adesso non è null.
     * @post L'aula viene segnata come eliminata.
     * @post L'aula rimane nell'archivio per conservare lo storico.
     * @post Le modifiche vengono salvate su file.
     * @post Se il salvataggio su file non va a buon fine, i dati in memoria tornano allo stato precedente l'operazione.
     *
     * @throws ElementoNonTrovatoException Se l'aula con il codice specificato non esiste o è eliminata.
     * @throws CancellazioneNegataException Se l'aula ha prenotazioni in corso o future.
     * @throws ArchivioException Se il salvataggio su file non va a buon fine; l'operazione viene annullata.
     */
    public void eliminaAula(String codice, LocalDateTime adesso) throws ElementoNonTrovatoException, CancellazioneNegataException, ArchivioException {

        //da implementare

    }
    
    /**
     * @brief Cerca le aule il cui nome contiene il testo indicato.
     *
     * La ricerca è parziale e non distingue tra lettere maiuscole e minuscole.
     * Le aule eliminate non vengono restituite.
     *
     * @param[in] testo Testo da cercare; se è vuoto vengono restituite tutte le aule non eliminate.
     * @return La lista delle aule trovate, ordinata per codice; vuota se nessuna aula corrisponde.
     *
     * @pre testo non è null.
     */
    public List<Aula> ricercaPerNome(String testo) {
        //da implementare
    }
    
    /**
     * @brief Cerca le aule il cui codice contiene il testo indicato.
     *
     * La ricerca è parziale e non distingue tra lettere maiuscole e minuscole.
     * Le aule eliminate non vengono restituite.
     *
     * @param[in] testo Testo da cercare; se è vuoto vengono restituite tutte le aule non eliminate.
     * @return La lista delle aule trovate, ordinata per codice; vuota se nessuna aula corrisponde.
     *
     * @pre testo non è null.
     */
    public List<Aula> ricercaPerCodice(String testo) {
        //da implementare
    }

    /**
     * @brief Cerca le aule con capienza maggiore o uguale al valore indicato.
     *
     * Le aule eliminate non vengono restituite.
     *
     * @param[in] capienzaMinima Capienza minima richiesta.
     * @return La lista delle aule trovate, ordinata per codice; vuota se nessuna aula corrisponde.
     *
     * @throws DatiNonValidiException Se capienzaMinima non è maggiore di 0.
     */
    public List<Aula> ricercaPerCapienzaMinima(int capienzaMinima) throws DatiNonValidiException {
        //da implementare
    }

    /**
     * @brief Cerca le aule disponibili in una determinata fascia oraria.
     *
     * Un'aula è disponibile se non ha prenotazioni che si sovrappongono alla fascia richiesta. 
     * Le aule eliminate non possono essere prenotate.
     *
     * @param[in] data Giorno in cui cercare le aule.
     * @param[in] oraInizio Ora di inizio della fascia.
     * @param[in] oraFine Ora di fine della fascia.
     *
     * @pre data, oraInizio e oraFine non sono null.
     * @pre oraFine deve essere successiva a oraInizio.
     * @return La lista delle aule disponibili nella fascia indicata, ordinata per codice.
     *
     * @throws DatiNonValidiException Se un campo obbligatorio è mancante o l'orario di fine non è successivo a quello di inizio.
     */
    public List<Aula> ricercaAuleDisponibili(LocalDate data, LocalTime oraInizio, LocalTime oraFine) throws DatiNonValidiException {

        //da implementare

    }

    /**
     * @brief Restituisce tutte le aule non eliminate.
     * 
     * Le aule eliminate logicamente restano nell'archivio ma non vengono restituite.
     *
     * @return La lista delle aule non eliminate, ordinata per codice.
     */
    public List<Aula> getAuleTotali() {

        //da implementare

    }

    /**
     * @brief Restituisce le aule che non hanno prenotazioni in un determinato giorno.
     *
     * Le aule eliminate non vengono considerate disponibili.
     *
     * @param[in] data Giorno da controllare.
     *
     * @pre data non è null.
     * @return La lista delle aule libere per tutta la giornata, ordinata per codice.
     */
    public List<Aula> getAuleLibereGiornata(LocalDate data) {

        //da implementare

    }

}