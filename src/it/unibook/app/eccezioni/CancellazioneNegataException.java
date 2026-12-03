/**
 * @file CancellazioneNegataException.java
 *
 * @brief Eccezione per una cancellazione non consentita.
 *
 * @author gruppo20
 * @date 07 Dicembre 2026
 * @version 1.0
 */
package it.unibook.app.eccezioni;

/**
 * @brief Segnala che l'elemento selezionato non può essere cancellato.
 *
 * Viene lanciata se si prova a cancellare un docente o un'aula con prenotazioni
 * in corso o future, oppure una prenotazione in corso o conclusa.
 */
public class CancellazioneNegataException extends UniBookException{

    /**
     * @brief Crea l'eccezione senza messaggio.
     */
    public CancellazioneNegataException() {
    }
    
     /**
     * @brief Crea l'eccezione con un messaggio che descrive l'errore.
     *
     * @param[in] msg Il messaggio da mostrare all'operatore.
     */
    public CancellazioneNegataException(String msg) {
        super(msg);
    }
}
