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
import it.unibook.app.entita.Prenotazione;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * @brief Gestore dei docenti.
 *
 * Si occupa di inserire, modificare, eliminare e cercare i docenti.
 * Le e-mail vengono confrontate senza distinzione tra maiuscole e minuscole.
 * Controlla che i dati siano corretti e che le operazioni rispettino le regole del sistema.
 * Dopo ogni modifica salva i dati nell'archivio.
 */
public class GestoreDocente {

    private GestoreDati gestoreDati;  ///< Gestore usato per accedere all'archivio.

    /**
     * @brief Crea il gestore dei docenti.
     * @param[in] gestoreDati Gestore utilizzato per accedere all'archivio.
     * @pre gestoreDati non è null.
     */
    public GestoreDocente(GestoreDati gestoreDati) {
        
        this.gestoreDati = gestoreDati;

    }
    
    
    /**
     * @brief Verifica i dati di un nuovo docente senza modificare l'archivio.
     *
     * Va chiamato dal controller prima di chiedere la conferma all'operatore.
     * Esegue gli stessi controlli di inserisciDocente.
     *
     * @param[in] email E-mail del docente.
     * @param[in] nome Nome del docente.
     * @param[in] cognome Cognome del docente.
     *
     * @post L'archivio non viene modificato.
     *
     * @throws DatiNonValidiException Se un campo obbligatorio è vuoto o l'e-mail non ha un formato valido.
     * @throws ElementoDuplicatoException Se esiste già un docente con la stessa e-mail, anche se eliminato.
     */
    public void verificaInserimento(String email, String nome, String cognome) throws DatiNonValidiException, ElementoDuplicatoException {
        
        if (email == null || email.trim().isEmpty())
            
            throw new DatiNonValidiException("L'e-mail è obbligatoria");
        
        if (nome == null || nome.trim().isEmpty())
            
            throw new DatiNonValidiException("Il nome è obbligatorio");
        
        if (cognome == null || cognome.trim().isEmpty())
            
            throw new DatiNonValidiException("Il cognome è obbligatorio");
        
        if (!email.trim().matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+")) {
            throw new DatiNonValidiException("L'e-mail non ha un formato valido");
        }
        
        if (this.gestoreDati.getArchivio().getDocenti().containsKey(email.trim().toLowerCase())) {
            throw new ElementoDuplicatoException("Esiste già un docente con questa e-mail");
        }
    }

    /**
     * @brief Inserisce un nuovo docente nell'archivio.
     * 
     * L'email viene memorizzata in minuscolo, così due email che differiscono solo per maiuscole e minuscole sono considerate la stessa.
     *
     * @param[in] email E-mail univoca del docente.
     * @param[in] nome Nome del docente.
     * @param[in] cognome Cognome del docente.
     *
     * @post Il nuovo docente viene aggiunto all'archivio con stato di eliminazione false.
     * @post Le modifiche vengono salvate su file.
     * @post Se il salvataggio su file non va a buon fine, i dati in memoria tornano allo stato precedente l'operazione.
     * @post L'e-mail del docente viene memorizzata in minuscolo.
     * 
     * @throws DatiNonValidiException Se un campo obbligatorio è vuoto o l'e-mail non ha un formato valido.
     * @throws ElementoDuplicatoException Se esiste già un docente con la stessa e-mail, anche se eliminato.
     * @throws ArchivioException Se il salvataggio su file non va a buon fine; l'operazione viene annullata.
     */
    public void inserisciDocente(String email, String nome, String cognome) throws DatiNonValidiException, ElementoDuplicatoException, ArchivioException {
        
        verificaInserimento(email, nome, cognome);
        
        String chiave = email.trim().toLowerCase();
        Map<String, Docente> docenti = this.gestoreDati.getArchivio().getDocenti();
        docenti.put(chiave, new Docente(chiave, nome.trim(), cognome.trim()));
        
        try {
            this.gestoreDati.salvaArchivio();
        } catch (ArchivioException ex) {
            docenti.remove(chiave);
            throw ex;
        }
    }
    
    
    /**
     * @brief Verifica i nuovi dati di un docente esistente senza modificare l'archivio.
     *
     * Va chiamato dal controller prima di chiedere la conferma all'operatore.
     * Esegue gli stessi controlli di modificaDocente.
     *
     * @param[in] email E-mail del docente da modificare.
     * @param[in] nome Nuovo nome.
     * @param[in] cognome Nuovo cognome.
     *
     * @post L'archivio non viene modificato.
     *
     * @throws DatiNonValidiException Se un campo obbligatorio è vuoto.
     * @throws ElementoNonTrovatoException Se il docente con l'e-mail specificata non esiste o è eliminato.
     */
    public void verificaModifica(String email, String nome, String cognome) throws DatiNonValidiException, ElementoNonTrovatoException {
        
        if (email == null || email.trim().isEmpty())
            
            throw new DatiNonValidiException("L'e-mail è obbligatoria");
        
        if (nome == null || nome.trim().isEmpty())
            
            throw new DatiNonValidiException("Il nome è obbligatorio");
        
        if (cognome == null || cognome.trim().isEmpty())
            
            throw new DatiNonValidiException("Il cognome è obbligatorio");
        
        Docente d = this.gestoreDati.getArchivio().getDocenti().get(email.trim().toLowerCase());
        
        if (d == null || d.isEliminato()) {
            throw new ElementoNonTrovatoException("Nessun docente trovato con questa e-mail");
        }
        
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
     * @post Il nome e il cognome del docente vengono aggiornati.
     * @post Le modifiche vengono salvate su file.
     * @post Se il salvataggio su file non va a buon fine, i dati in memoria tornano allo stato precedente l'operazione.
     *
     * @throws DatiNonValidiException Se un campo obbligatorio è vuoto.
     * @throws ElementoNonTrovatoException Se il docente con l'e-mail specificata non esiste o è eliminato.
     * @throws ArchivioException Se il salvataggio su file non va a buon fine; l'operazione viene annullata.
     */
    public void modificaDocente(String email, String nome, String cognome) throws DatiNonValidiException, ElementoNonTrovatoException, ArchivioException {
        
        verificaModifica(email, nome, cognome);
        
        Docente d = this.gestoreDati.getArchivio().getDocenti().get(email.trim().toLowerCase());
        String vecchioNome = d.getNome();
        String vecchioCognome = d.getCognome();
        
        d.setNome(nome.trim());
        d.setCognome(cognome.trim());
        
        try {
            this.gestoreDati.salvaArchivio();
        } catch (ArchivioException ex) {
            d.setNome(vecchioNome);
            d.setCognome(vecchioCognome);
            throw ex;
        }
    }

    /**
     * @brief Verifica che un docente possa essere eliminato, senza modificare l'archivio.
     * 
     * Va chiamato dal controller prima di chiedere la conferma all'operatore.
     * Esegue gli stessi controlli di eliminaDocente.
     * 
     * @param[in] email E-mail del docente da eliminare.
     * @param[in] adesso Data e ora attuali, usate per stabilire quali prenotazioni non sono concluse.
     * 
     * @pre email e adesso non sono null.
     * @post L'archivio non viene modificato.
     *
     * @throws ElementoNonTrovatoException Se il docente con l'e-mail specificata non esiste o è eliminato.
     * @throws CancellazioneNegataException Se il docente ha prenotazioni in corso o future.
     */
    public void verificaEliminazione(String email, LocalDateTime adesso) throws ElementoNonTrovatoException, CancellazioneNegataException {
        
        Docente d = this.gestoreDati.getArchivio().getDocenti().get(email.trim().toLowerCase());
        
        if (d == null || d.isEliminato()) {
            throw new ElementoNonTrovatoException("Nessun docente trovato con questa e-mail");
        }
        
        for (Prenotazione p : this.gestoreDati.getArchivio().getPrenotazioni().values()) {
            if (p.getDocente().equals(d) && !p.isConclusa(adesso)) {
                throw new CancellazioneNegataException("Il docente ha prenotazioni in corso o future e non può essere eliminato");
            }
        }
        
    } 
    
    /**
     * @brief Elimina un docente dall'archivio.
     *
     * L'eliminazione è possibile solo se il docente non ha prenotazioni
     * che devono ancora concludersi.
     * 
     * L'eliminazione è logica: il docente resta nell'archivio, contrassegnato come eliminato,
     * per conservare lo storico delle prenotazioni concluse. 
     *
     * @param[in] email E-mail del docente da eliminare.
     * @param[in] adesso Data e ora attuali, usate per controllare lo stato delle prenotazioni.
     *
     * @pre email e adesso non sono null.
     * @post Il docente risulta eliminato.
     * @post Le modifiche vengono salvate su file.
     * @post Se il salvataggio su file non va a buon fine, i dati in memoria tornano allo stato precedente l'operazione.
     *
     * @throws ElementoNonTrovatoException Se il docente con l'e-mail specificata non esiste o è eliminato.
     * @throws CancellazioneNegataException Se il docente ha prenotazioni in corso o future.
     * @throws ArchivioException Se il salvataggio su file non va a buon fine; l'operazione viene annullata.
     */
    public void eliminaDocente(String email, LocalDateTime adesso) throws ElementoNonTrovatoException, CancellazioneNegataException, ArchivioException {
        
        verificaEliminazione(email, adesso);
        
        Docente d = this.gestoreDati.getArchivio().getDocenti().get(email.trim().toLowerCase());
        d.setEliminato(true);
        
        try {
            this.gestoreDati.salvaArchivio();
        } catch (ArchivioException ex) {
            d.setEliminato(false);
            throw ex;
        }
    }
    
    /**
     * @brief Restituisce tutti i docenti non eliminati.
     * @return La lista dei docenti, ordinata per cognome e poi per nome.
     */
    public List<Docente> getDocentiTotali() {
        
        List<Docente> risultato = new ArrayList<>();

        for (Docente d : this.gestoreDati.getArchivio().getDocenti().values()) {
            if (!d.isEliminato()) {
                risultato.add(d);
            }
        }
        Collections.sort(risultato);
        return risultato;

    }

    /**
     * @brief Cerca i docenti in base all'email o al cognome.
     *
     * La ricerca è parziale e viene effettuata anche senza distinguere tra lettere maiuscole e minuscole.
     * I docenti eliminati non vengono restituiti.
     *
     * @param[in] testo Testo da cercare.
     * 
     * @pre testo non è null.
     * @return La lista dei docenti trovati ordinata per cognome e nome; vuota se nessun docente corrisponde alla ricerca; se testo è vuoto, tutti i docenti non eliminati.
     */
    public List<Docente> ricercaDocente(String testo) {
        
        String cercato = testo.trim().toLowerCase();
        List<Docente> risultato = new ArrayList<>();

        for (Docente d : getDocentiTotali()) {
            if (d.getEmail().contains(cercato) || d.getCognome().toLowerCase().contains(cercato)) {
                risultato.add(d);
            }
        }
        return risultato;
    }

}