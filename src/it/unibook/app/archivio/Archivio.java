

/**
 * @file Archivio.java
 * 
 * @brief Classe che contiene tutti i dati dell'applicazione.
 * 
 * @author gruppo20
 * @date 07 Dicembre 2026
 * @version 1.0
 */

package it.unibook.app.archivio;

import it.unibook.app.entita.Aula;
import it.unibook.app.entita.Docente;
import it.unibook.app.entita.Prenotazione;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

/**
 * @brief Raccoglie docenti, aule e prenotazioni gestiti dall'applicazione.
 * 
 * L'archivio viene salvato e caricato da file come un unico oggetto tramite GestoreDati.
 * Contiene anche i docenti e le aule eliminati logicamente e le prenotazioni concluse,
 * che devono restare memorizzati per conservare lo storico.
 * Tiene inoltre traccia degli ultimi identificativi assegnati, così che gli ID
 * di prenotazione e serie restino univoci anche dopo il riavvio dell'applicazione.
 * 
 * @invariant docenti, aule e prenotazioni non sono null.
 * @invariant In docenti ogni docente è associato alla propria e-mail.
 * @invariant In aule ogni aula è associata al proprio codice.
 * @invariant In prenotazioni ogni prenotazione è associata al proprio ID. 
 * @invariant ultimoID >=0 e nessuna prenotazione dell'archivio ha ID maggiore di ultimoID.
 * @invariant ultimoSerie>=0 e nessuna prenotazione dell'archivio ha idSerie maggiore di ultimoSerie.
 * 
 * @see GestoreDati
*/


public class Archivio implements Serializable {
    
    private int ultimoID;       ///< Ultimo ID assegnato a una prenotazione; 0 se non ne è stato ancora assegnato nessuno.
    private int ultimoSerie;    ///< Ultimo ID assegnato a una serie; 0 se non ne è stato ancora assegnato nessuno.
    
    private Map<String, Docente> docenti;   ///< Docenti, indicizzati per e-mail.
    private TreeMap<String, Aula> aule;         ///< Aule, indicizzate e ordinate per codice.
    private Map<Integer, Prenotazione> prenotazioni;        ///< Prenotazioni, indicizzate per ID.
    
    
    /**
     * @brief Crea un archivio vuoto.
     * 
     * Viene usato quando all'avvio il file di archivio non esiste ancora.
     * 
     * @post docenti, aule e prenotazioni sono vuoti.
     * @post ultimoID e ultimoSerie valgono 0.
     */
    public Archivio(){
        this.ultimoID = 0;
        this.ultimoSerie = 0;
        this.docenti = new HashMap<>();
        this.aule = new TreeMap<>();
        this.prenotazioni = new HashMap<>();
    }
    
    
    /**
     * @brief Restituisce i docenti dell'archivio, compresi quelli eliminati.
     * 
     * La mappa restituita è quella interna all'archivio e non una copia, 
     * quindi le modifiche fatte su di essa si riflettono sull'archivio.
     * 
     * @return La mappa dei docenti, con l'email come chiave. 
     */
    public Map<String, Docente> getDocenti(){
        return this.docenti;
    }
    
    /**
     * @brief Restituisce le aule dell'archivio, comprese quelle eliminate.
     *
     * Le aule sono ordinate per codice.
     * La mappa restituita è quella interna all'archivio e non una copia,
     * quindi le modifiche fatte su di essa si riflettono sull'archivio.
     *
     * @return La mappa delle aule, con il codice come chiave.
     */
    public TreeMap<String, Aula> getAule(){
        return this.aule;
    }
    
    /**
     * @brief Restituisce le prenotazioni dell'archivio, comprese quelle concluse.
     *
     * La mappa restituita è quella interna all'archivio e non una copia,
     * quindi le modifiche fatte su di essa si riflettono sull'archivio.
     *
     * @return La mappa delle prenotazioni, con l'ID come chiave.
     */
    public Map<Integer, Prenotazione> getPrenotazioni(){
        return this.prenotazioni;
    }
    
    /**
     * @brief Genera un nuovo ID per una prenotazione.
     *
     * Gli ID non vengono mai riutilizzati, nemmeno quelli di prenotazioni cancellate.
     *
     * @post ultimoID viene incrementato di 1.
     * @return Il nuovo ID, maggiore di 0 e diverso da tutti quelli assegnati in precedenza.
     */
    public int nuovoIDPrenotazione(){
        return ++ultimoID;
    }
    
    /**
     * @brief Genera un nuovo ID per una serie di prenotazioni settimanali.
     *
     * Il valore 0 non viene mai restituito, perché indica una prenotazione singola.
     *
     * @post ultimoSerie viene incrementato di 1.
     * @return Il nuovo ID della serie, maggiore di 0 e diverso da tutti quelli assegnati in precedenza.
     *
     * @see Prenotazione#getIdSerie()
     */
    public int nuovoIDSerie(){
        return ++ultimoSerie;
    }
}
