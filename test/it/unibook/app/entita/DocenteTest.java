/**
 * @file DocenteTest.java
 * @brief Unit test della classe Docente.
 *
 * @author gruppo20
 * @date 11 Dicembre 2026
 * @version 1.0
 */
package it.unibook.app.entita;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

/**
 * @brief Casi di test UTC6.x per Docente.
 */
public class DocenteTest {
    
    private Docente docente;
    
    @BeforeEach
    public void setUp() {
        docente = new Docente("m.rossi@unisa.it", "Mario", "Rossi");
    }
    
    @Test
    @DisplayName("UTC6.1 – Costruttore: dati memorizzati e docente non eliminato")
    public void testCostruttore() {
        assertEquals("m.rossi@unisa.it", docente.getEmail());
        assertEquals("Mario", docente.getNome());
        assertEquals("Rossi", docente.getCognome());
        assertFalse(docente.isEliminato());
    }

    @Test
    @DisplayName("UTC6.2 – Setter: nome e cognome aggiornati, e-mail invariata")
    public void testSetter() {
        docente.setNome("Marco");
        docente.setCognome("Russo");
        assertEquals("Marco", docente.getNome());
        assertEquals("Russo", docente.getCognome());
        assertEquals("m.rossi@unisa.it", docente.getEmail());
    }

    @Test
    @DisplayName("UTC6.3 – Eliminazione logica: lo stato si imposta e si ripristina")
    public void testSetEliminato() {
        docente.setEliminato(true);
        assertTrue(docente.isEliminato());
        docente.setEliminato(false);
        assertFalse(docente.isEliminato());
    }

    @Test
    @DisplayName("UTC6.4 – equals: uguali solo i docenti con la stessa e-mail")
    public void testEquals() {
        Docente stessaEmail = new Docente("m.rossi@unisa.it", "Marco", "Russo");
        Docente altraEmail = new Docente("l.bianchi@unisa.it", "Mario", "Rossi");
        assertEquals(docente, docente);
        assertEquals(docente, stessaEmail);
        assertEquals(stessaEmail, docente);
        assertNotEquals(docente, altraEmail);
        assertNotEquals(docente, null);
        assertNotEquals(docente, "m.rossi@unisa.it");
    }

    @Test
    @DisplayName("UTC6.5 – hashCode: uguale per docenti uguali")
    public void testHashCode() {
        Docente stessaEmail = new Docente("m.rossi@unisa.it", "Marco", "Russo");
        assertEquals(docente.hashCode(), stessaEmail.hashCode());
    }

    @Test
    @DisplayName("UTC6.6 – compareTo: ordine per cognome senza distinzione di maiuscole")
    public void testCompareToCognome() {
        Docente bianchi = new Docente("a.bianchi@unisa.it", "Zeno", "bianchi");
        assertTrue(bianchi.compareTo(docente) < 0);
        assertTrue(docente.compareTo(bianchi) > 0);
        Docente rossiMinuscolo = new Docente("x@unisa.it", "Mario", "rossi");
        assertTrue(docente.compareTo(rossiMinuscolo) < 0);
    }

    @Test
    @DisplayName("UTC6.7 – compareTo: a parità di cognome conta il nome")
    public void testCompareToNome() {
        Docente anna = new Docente("z.rossi@unisa.it", "anna", "Rossi");
        assertTrue(anna.compareTo(docente) < 0);
        assertTrue(docente.compareTo(anna) > 0);
    }

    @Test
    @DisplayName("UTC6.8 – compareTo: a parità di cognome e nome conta l'e-mail; 0 per lo stesso docente")
    public void testCompareToEmail() {
        Docente omonimo = new Docente("mario.rossi@unisa.it", "Mario", "Rossi");
        assertTrue(docente.compareTo(omonimo) < 0);
        assertTrue(omonimo.compareTo(docente) > 0);
        assertEquals(0, docente.compareTo(new Docente("m.rossi@unisa.it", "Mario", "Rossi")));
    }

    @Test
    @DisplayName("UTC6.9 – toString: contiene cognome, nome ed e-mail con le etichette")
    public void testToString() {
        assertEquals("Cognome: Rossi | Nome: Mario | Email: m.rossi@unisa.it", docente.toString());
    }
}
