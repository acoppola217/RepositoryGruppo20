/**
 * @file DatiNonValidiException.java
 *
 * @brief Eccezione per dati inseriti non validi.
 *
 * @author gruppo20
 * @date 07 Dicembre 2026
 * @version 1.0
 */
package it.unibook.app.eccezioni;

/**
 * @brief Segnala che uno dei dati inseriti dall'operatore non rispetta le regole previste.
 *
 * Ad esempio un campo obbligatorio vuoto, un'e-mail con formato non valido,
 * una capienza non positiva, un orario di fine non successivo a quello di inizio
 * o una prenotazione nel passato.
 * Il messaggio indica quale campo non è valido.
 */
public class DatiNonValidiException extends UniBookException{

    /**
     * @brief Crea l'eccezione senza messaggio.
     */
    public DatiNonValidiException() {
    }
    
    /**
     * @brief Crea l'eccezione con un messaggio che descrive l'errore.
     *
     * @param[in] msg Il messaggio da mostrare all'operatore.
     */
    public DatiNonValidiException(String msg) {
        super(msg);
    }
}
