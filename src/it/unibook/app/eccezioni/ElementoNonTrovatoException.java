/**
 * @file ElementoNonTrovatoException.java
 *
 * @brief Eccezione per un elemento non presente nell'archivio.
 *
 * @author gruppo20
 * @date 07 Dicembre 2026
 * @version 1.0
 */
package it.unibook.app.eccezioni;

/**
 * @brief Segnala che il docente, l'aula o la prenotazione indicati non esistono.
 *
 * Un docente o un'aula eliminati vengono trattati come non trovati.
 */
public class ElementoNonTrovatoException extends UniBookException{

    /**
     * @brief Crea l'eccezione senza messaggio.
     */
    public ElementoNonTrovatoException() {
    }
    
    /**
     * @brief Crea l'eccezione con un messaggio che descrive l'errore.
     *
     * @param[in] msg Il messaggio da mostrare all'operatore.
     */
    public ElementoNonTrovatoException(String msg) {
        super(msg);
    }
}
