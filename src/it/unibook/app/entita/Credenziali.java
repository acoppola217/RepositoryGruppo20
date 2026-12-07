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
 * Contiene l'email e la password dell'operatore.
 *
 * @invariant email e password non sono null né vuoti.
 */
public class Credenziali {

    private final String email;       ///< Email dell'operatore.
    private final String password;    ///< Password dell'operatore.

    /**
     * @brief Crea le credenziali dell'operatore.
     *
     * @param[in] email E-mail da utilizzare per l'accesso.
     * @param[in] password Password da utilizzare per l'accesso.
     *
     * @pre email e password non sono null né vuoti.
     */
    public Credenziali(String email, String password) {

        this.email = email;
        this.password = password;

    }

    /**
     * @brief Restituisce l'email.
     * @return L'email.
     */
    public String getEmail() {

        return email;

    }

    /**
     * @brief Restituisce la password.
     * @return La password.
     */
    public String getPassword(){

        return password;

    }
}