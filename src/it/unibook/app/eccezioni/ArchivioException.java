/**
 * @file ArchivioException.java
 *
 * @brief Eccezione per gli errori di lettura o scrittura del file di archivio.
 *
 * @author gruppo20
 * @date 07 Dicembre 2026
 * @version 1.0
 */
package it.unibook.app.eccezioni;

/**
 * @brief Segnala che il file di archivio non può essere letto o salvato.
 *
 * Viene lanciata all'avvio, se il file di archivio esiste ma non è leggibile,
 * oppure dopo una modifica dei dati, se il salvataggio su file non va a buon fine.
 * In questo secondo caso l'operazione viene annullata e l'applicazione continua a funzionare.
 */
public class ArchivioException extends UniBookException{
    
    /**
     * @brief Crea l'eccezione senza messaggio.
     */
    public ArchivioException() { 
    }

    /**
     * @brief Crea l'eccezione con un messaggio che descrive l'errore.
     *
     * @param[in] msg Il messaggio da mostrare all'operatore.
     */
    public ArchivioException(String msg) {
        super(msg);
    }
}
