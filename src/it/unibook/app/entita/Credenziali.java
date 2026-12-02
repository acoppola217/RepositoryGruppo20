/**
 * @file Credenziali.java
 *
 * @brief Classe che contiene le credenziali dell'operatore.
 *
 * @author gruppo20
 * @date 07 Dicembre 2026
 * @version 1.0
 */
package it.unibook.app.entita;

/**
 * @brief Rappresenta le credenziali usate per accedere al sistema.
 *
 * Contiene il nome utente e la password dell'operatore.
 *
 * @invariant nomeUtente e password non sono null né vuoti.
 */
public class Credenziali {

    private final String nomeUtente;  /// Nome utente dell'operatore.
    private final String password;    /// Password dell'operatore.

    /**
     * @brief Crea le credenziali dell'operatore.
     *
     * @param[in] nomeUtente Nome utente da utilizzare per l'accesso.
     * @param[in] password Password da utilizzare per l'accesso.
     *
     * @pre nomeUtente e password non sono null né vuoti.
     */
    public Credenziali(String nomeUtente, String password) {

        //da implementare

    }

    /**
     * @brief Restituisce il nome utente.
     * @return Il nome utente.
     */
    public String getNomeUtente() {

        //da implementare

    }

    /**
     * @brief Restituisce la password.
     * @return La password.
     */
    public String getPassword(){

        //da implementare

    }
}
