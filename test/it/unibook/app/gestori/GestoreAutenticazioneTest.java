/**
 * @file GestoreAutenticazioneTest.java
 * @brief Unit test della classe GestoreAutenticazione.
 *
 * @author gruppo20
 * @date 10 Dicembre 2026
 * @version 1.0
 */
package it.unibook.app.gestori;

import static org.junit.jupiter.api.Assertions.*;

import it.unibook.app.eccezioni.AutenticazioneException;
import it.unibook.app.eccezioni.MaxTentativiSuperatiException;
import it.unibook.app.entita.Credenziali;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * @brief Casi di test UTC1.x per GestoreAutenticazione (FI1.1, FI1.2, FI1.3, IU2.1).
 */
public class GestoreAutenticazioneTest {

    private static final String EMAIL = "operatore@unisa.it";
    private static final String PASSWORD = "segreta";

    private GestoreAutenticazione gestore;

    @BeforeEach
    public void setUp() {
        gestore = new GestoreAutenticazione(new Credenziali(EMAIL, PASSWORD));
    }

    @Test
    @DisplayName("UTC1.1 – Il costruttore crea un gestore non autenticato con 3 tentativi")
    public void testCostruttore() {
        assertFalse(gestore.isAutenticato());
        assertEquals(3, gestore.getTentativiResidui());
    }

    @Test
    @DisplayName("UTC1.2 – Credenziali corrette: l'operatore viene autenticato")
    public void testCredenzialiCorrette() throws Exception {
        gestore.autentica(EMAIL, PASSWORD);
        assertTrue(gestore.isAutenticato());
        assertEquals(3, gestore.getTentativiResidui());
    }

    @Test
    @DisplayName("UTC1.3 – L'e-mail è confrontata senza distinzione tra maiuscole e minuscole")
    public void testEmailMaiuscole() throws Exception {
        gestore.autentica("Operatore@UNISA.it", PASSWORD);
        assertTrue(gestore.isAutenticato());
    }

    @Test
    @DisplayName("UTC1.4 – Password errata: eccezione e un tentativo in meno")
    public void testPasswordErrata() {
        assertThrows(AutenticazioneException.class, () -> gestore.autentica(EMAIL, "sbagliata"));
        assertFalse(gestore.isAutenticato());
        assertEquals(2, gestore.getTentativiResidui());
    }

    @Test
    @DisplayName("UTC1.5 – La password distingue maiuscole e minuscole")
    public void testPasswordMaiuscole() {
        assertThrows(AutenticazioneException.class, () -> gestore.autentica(EMAIL, "SEGRETA"));
        assertFalse(gestore.isAutenticato());
    }

    @Test
    @DisplayName("UTC1.6 – Al terzo errore consecutivo l'accesso viene bloccato (valore limite)")
    public void testTerzoErrore() {
        assertThrows(AutenticazioneException.class, () -> gestore.autentica(EMAIL, "a"));
        assertThrows(AutenticazioneException.class, () -> gestore.autentica(EMAIL, "b"));
        assertThrows(MaxTentativiSuperatiException.class, () -> gestore.autentica(EMAIL, "c"));
        assertFalse(gestore.isAutenticato());
        assertEquals(0, gestore.getTentativiResidui());
    }

    @Test
    @DisplayName("UTC1.7 – Un accesso riuscito azzera il conteggio degli errori")
    public void testAccessoAzzeraErrori() throws Exception {
        assertThrows(AutenticazioneException.class, () -> gestore.autentica(EMAIL, "a"));
        gestore.autentica(EMAIL, PASSWORD);
        assertEquals(3, gestore.getTentativiResidui());
    }

    @Test
    @DisplayName("UTC1.8 – Il logout chiude la sessione e azzera i tentativi")
    public void testLogout() throws Exception {
        assertThrows(AutenticazioneException.class, () -> gestore.autentica(EMAIL, "a"));
        gestore.autentica(EMAIL, PASSWORD);
        gestore.logout();
        assertFalse(gestore.isAutenticato());
        assertEquals(3, gestore.getTentativiResidui());
    }
}
