/**
 * @file GestoreAutenticazione.java
 *
 * @brief Gestisce l'accesso dell'operatore al sistema.
 *
 * @author gruppo20
 * @date 07 Dicembre 2026
 * @version 1.0
 */
package it.unibook.app.gestori;

import it.unibook.app.eccezioni.AutenticazioneException;
import it.unibook.app.eccezioni.MaxTentativiSuperatiException;
import it.unibook.app.entita.Credenziali;

/**
 * @brief Gestore dell'autenticazione.
 *
 * Controlla se le credenziali inserite sono corrette e tiene il conto dei tentativi di accesso non riusciti.
 *
 * @invariant Il numero di tentativi errati è compreso tra 0 e MAX_TENTATIVI.
 */
public class GestoreAutenticazione {

    private static final int MAX_TENTATIVI = 3;  ///< Numero massimo di tentativi errati consentiti.

    private final Credenziali credenziali;  ///< Credenziali corrette dell'operatore.
    private int tentativiErrati;            ///< Numero di tentativi di accesso errati.
    private boolean autenticato;            ///< true se l'operatore ha effettuato l'accesso.

    /**
     * @brief Crea il gestore dell'autenticazione.
     *
     * @param[in] c Le credenziali dell'operatore.
     *
     * @pre c non è null.
     * @post L'operatore non è autenticato.
     * @post Il numero di tentativi errati è inizializzato a 0.
     */
    public GestoreAutenticazione(Credenziali c) {
        
        this.tentativiErrati = 0;
        this.autenticato = false;
        this.credenziali = c;
    }

    /**
     * @brief Controlla le credenziali inserite dall'operatore.
     *
     * @param[in] email E-mail inserita.
     * @param[in] password Password inserita.
     *
     * @pre Non deve essere stato raggiunto il numero massimo di tentativi.
     * @post Se le credenziali sono corrette, l'operatore viene autenticato e il contatore dei tentativi errati torna a 0.
     * @post Se le credenziali sono errate, il contatore aumenta di 1.
     * @post Al terzo tentativo errato viene raggiunto il limite massimo e viene impedito l'accesso.
     *
     * @throws AutenticazioneException Se l'e-mail o la password non sono corrette e l'operatore ha ancora tentativi a disposizione.
     * @throws MaxTentativiSuperatiException Se viene raggiunto il terzo tentativo di accesso errato consecutivo.
     */
    public void autentica(String email, String password) throws AutenticazioneException, MaxTentativiSuperatiException {
        
        if (this.credenziali.getEmail().equalsIgnoreCase(email) && this.credenziali.getPassword().equals(password)) {
            this.autenticato = true;
            this.tentativiErrati = 0;
            return;
        }
        
        this.tentativiErrati++;
        if (this.tentativiErrati >= MAX_TENTATIVI) {
            throw new MaxTentativiSuperatiException("Numero massimo di tentativi raggiunto: l'applicazione verrà chiusa.");
        }
        throw new AutenticazioneException("E-mail o password non corrette. Tentativi rimasti: " + getTentativiResidui());

    }

    /**
     * @brief Termina la sessione dell'operatore.
     * @post L'operatore non risulta più autenticato. 
     * @post Il numero di tentativi errati torna a 0.
     */
    public void logout() {
        
        this.autenticato = false;
        this.tentativiErrati = 0;
    }

    /**
     * @brief Controlla se l'operatore ha effettuato l'accesso.
     * @return true se l'operatore è autenticato, false altrimenti.
     */
    public boolean isAutenticato() {
        
        return this.autenticato;
    }

    /**
     * @brief Restituisce quanti tentativi di accesso rimangono.
     * @return Il numero di tentativi ancora disponibili.
     */
    public int getTentativiResidui() {
        
        return MAX_TENTATIVI - this.tentativiErrati;
    }

}