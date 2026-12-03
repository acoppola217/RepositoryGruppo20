/**
 * @file AutenticazioneException.java
 *
 * @brief Eccezione per un tentativo di accesso con credenziali errate.
 *
 * @author gruppo20
 * @date 07 Dicembre 2026
 * @version 1.0
 */

package it.unibook.app.eccezioni;

/**
 * @brief Segnala che l'e-mail o la password inserite non sono corrette.
 *
 * Viene lanciata quando l'operatore ha ancora tentativi a disposizione.
 * Il messaggio non deve mai contenere la password inserita.
 */
public class AutenticazioneException extends UniBookException{

    
    /**
     * @brief Crea l'eccezione senza messaggio.
     */
    public AutenticazioneException() {
    }

    /**
     * @brief Crea l'eccezione con un messaggio che descrive l'errore.
     *
     * @param[in] msg Il messaggio da mostrare all'operatore.
     */
    public AutenticazioneException(String msg) {
        super(msg);
    }
}
