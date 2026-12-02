/**
 * @file ElementoDuplicatoException.java
 *
 * @brief Eccezione per l'inserimento di un elemento già presente.
 *
 * @author gruppo20
 * @date 07 Dicembre 2026
 * @version 1.0
 */
package it.unibook.app.eccezioni;

/**
 * @brief Segnala che esiste già un docente con la stessa e-mail o un'aula con lo stesso codice.
 *
 * Viene lanciata anche se l'elemento già presente è stato eliminato,
 * perché i docenti e le aule eliminati restano nell'archivio.
 */
public class ElementoDuplicatoException extends UniBookException {

    /**
     * @brief Crea l'eccezione senza messaggio.
     */
    public ElementoDuplicatoException() {
    }
    
    /**
     * @brief Crea l'eccezione con un messaggio che descrive l'errore.
     *
     * @param[in] msg Il messaggio da mostrare all'operatore.
     */
    public ElementoDuplicatoException(String msg) {
        super(msg);
    }
}
