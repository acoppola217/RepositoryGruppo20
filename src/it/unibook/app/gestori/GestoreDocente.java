/**
 * @file GestoreDocente.java
 *
 * @brief Gestisce le operazioni sui docenti.
 *
 * @author gruppo20
 * @date 07 Dicembre 2026
 * @version 1.0
 */
package it.unibook.app.gestori;

import it.unibook.app.archivio.GestoreDati;
import it.unibook.app.entita.Docente;
import it.unibook.app.eccezioni.*;
import java.time.LocalDateTime;

import java.util.List;

/**
 * @brief Gestore dei docenti.
 *
 * Si occupa di inserire, modificare, eliminare e cercare i docenti.
 * Controlla che i dati siano corretti e che le operazioni rispettino le regole del sistema.
 * Dopo ogni modifica salva i dati nell'archivio.
 */
public class GestoreDocente {

    private GestoreDati gestoreDati;  /// Gestore usato per accedere all'archivio.

    /**
     * @brief Crea il gestore dei docenti.
     * @param[in] gestoreDati Gestore utilizzato per accedere all'archivio.
     * @pre gestoreDati non è null.
     */
    public GestoreDocente(GestoreDati gestoreDati) {

        //da implementare

    }

    /**
     * @brief Inserisce un nuovo docente nell'archivio.
     * 
     * L'email viene memorizzata in minuscolo, così due email che differiscono solo per maiuscole e minuscole sono considerate la stessa
     *
     * @param[in] email E-mail univoca del docente.
     * @param[in] nome Nome del docente.
     * @param[in] cognome Cognome del docente.
     *
     * @pre Tutti i dati inseriti sono presenti e validi.
     * @pre Non deve esistere già un docente con la stessa e-mail.
     * @post Il nuovo docente viene aggiunto all'archivio con stato di eliminazione false.
     * @post Le modifiche vengono salvate su file.
     * @post Se il salvataggio su file non va a buon fine, i dati in memoria tornano allo stato precedente l'operazione.
     */
    public void inserisciDocente(String email, String nome, String cognome) throws DatiNonValidiException, ElementoDuplicatoException, ArchivioException {

        //da implementare

    }

    /**
     * @brief Modifica nome e cognome di un docente già presente nell'archivio.
     *
     * L'e-mail del docente non può essere modificata.
     *
     * @param[in] email E-mail del docente da modificare.
     * @param[in] nome Nuovo nome.
     * @param[in] cognome Nuovo cognome.
     *
     * @pre I nuovi dati sono presenti e validi.
     * @pre Deve esistere un docente con l'e-mail specificata.
     * @post Il nome e il cognome del docente vengono aggiornati.
     * @post Le modifiche vengono salvate su file.
     * @post Se il salvataggio su file non va a buon fine, i dati in memoria tornano allo stato precedente l'operazione.
     */
    public void modificaDocente(String email, String nome, String cognome) throws DatiNonValidiException, ElementoNonTrovatoException, ArchivioException {

        //da implementare

    }

    /**
     * @brief Elimina un docente dall'archivio.
     *
     * L'eliminazione è possibile solo se il docente non ha prenotazioni
     * che devono ancora concludersi.
     *
     * @param[in] email E-mail del docente da eliminare.
     * @param[in] adesso Data e ora attuali, usate per controllare lo stato delle prenotazioni.
     *
     * @pre Deve esistere un docente con l'e-mail specificata.
     * @pre Il docente non deve avere prenotazioni non ancora concluse.
     * @post Il docente risulta eliminato.
     * @post Le modifiche vengono salvate su file.
     * @post Se il salvataggio su file non va a buon fine, i dati in memoria tornano allo stato precedente l'operazione.
     */
    public void eliminaDocente(String email, LocalDateTime adesso) throws ElementoNonTrovatoException, CancellazioneNegataException, ArchivioException {

        //da implementare

    }

    /**
     * @brief Cerca i docenti in base all'email o al cognome.
     *
     * La ricerca è parziale e viene effettuata anche senza distinguere tra lettere maiuscole e minuscole.
     * I docenti eliminati non vengono restituiti.
     *
     * @param[in] testo Testo da cercare.
     * @return La lista dei docenti trovati ordinata per cognome e nome; vuota se nessun docente corrisponde alla ricerca; se testo è vuoto, tutti i docenti non eliminati.
     */
    public List<Docente> ricercaDocente(String testo) {

        //da implementare

    }

    /**
     * @brief Restituisce tutti i docenti non eliminati.
     * @return La lista dei docenti, ordinata per cognome e poi per nome.
     */
    public List<Docente> getDocentiTotali() {

        //da implementare

    }

}