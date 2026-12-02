/**
 * @file SovrapposizionePrenotazioneException.java
 *
 * @brief Eccezione per una prenotazione che si sovrappone a un'altra.
 *
 * @author gruppo20
 * @date 07 Dicembre 2026
 * @version 1.0
 */
package it.unibook.app.eccezioni;

/**
 * @brief Segnala che l'operazione creerebbe due prenotazioni sovrapposte.
 *
 * Due prenotazioni si sovrappongono se riguardano la stessa aula o lo stesso docente
 * e i loro orari si intersecano.
 * Quando viene lanciata, l'operazione viene rifiutata per intero e l'archivio resta invariato.
 */
public class SovrapposizionePrenotazioneException extends UniBookException{
    
    /**
     * @brief Crea l'eccezione senza messaggio.
     */
    public SovrapposizionePrenotazioneException() {
    }
    
    /**
     * @brief Crea l'eccezione con un messaggio che descrive l'errore.
     *
     * @param[in] msg Il messaggio da mostrare all'operatore.
     */
    public SovrapposizionePrenotazioneException(String msg) {
        super(msg);
    }
}
