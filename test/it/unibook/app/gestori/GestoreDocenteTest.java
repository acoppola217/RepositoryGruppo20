/**
 * @file GestoreDocenteTest.java
 * @brief Unit test della classe GestoreDocente.
 *
 * @author gruppo20
 * @date 10 Dicembre 2026
 * @version 1.0
 */
package it.unibook.app.gestori;

import static org.junit.jupiter.api.Assertions.*;

import it.unibook.app.eccezioni.*;
import it.unibook.app.entita.*;
import it.unibook.app.archivio.GestoreDatiStub;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * @brief Casi di test UTC2.x per GestoreDocente (FI2.1–FI2.5, ED1.1, ED1.6, ED1.9, NF3).
 */
public class GestoreDocenteTest {

    private static final LocalDate DATA = LocalDate.of(2026, 12, 15);
    private static final LocalTime INIZIO = LocalTime.of(9, 0);
    private static final LocalTime FINE = LocalTime.of(11, 0);

    private GestoreDatiStub dati;
    private GestoreDocente gestore;
    private Map<String, Docente> docenti;

    @BeforeEach
    public void setUp() {
        dati = new GestoreDatiStub();
        gestore = new GestoreDocente(dati);
        docenti = dati.getArchivio().getDocenti();
    }

    /** Aggiunge direttamente all'archivio una prenotazione del docente indicato il giorno DATA dalle 9 alle 11. */
    private void aggiungiPrenotazione(String email) {
        Aula aula = new Aula("AL01", "Aula 1", "E1", 0, 50);
        Prenotazione p = new Prenotazione(1, 0, aula, docenti.get(email), TipoAttivita.LEZIONE, "Analisi", DATA, INIZIO, FINE, null);
        dati.getArchivio().getPrenotazioni().put(1, p);
    }

    @Test
    @DisplayName("UTC2.1 – Inserimento valido: e-mail salvata in minuscolo, nome e cognome senza spazi")
    public void testInserimentoValido() throws Exception {
        gestore.inserisciDocente("M.Rossi@Unisa.it", " Mario ", "Rossi");
        Docente d = docenti.get("m.rossi@unisa.it");
        assertNotNull(d);
        assertEquals("Mario", d.getNome());
        assertEquals("Rossi", d.getCognome());
        assertFalse(d.isEliminato());
    }

    @Test
    @DisplayName("UTC2.2 – Campo obbligatorio vuoto: inserimento rifiutato")
    public void testCampoVuoto() {
        assertThrows(DatiNonValidiException.class, () -> gestore.inserisciDocente("m.rossi@unisa.it", "", "Rossi"));
        assertThrows(DatiNonValidiException.class, () -> gestore.inserisciDocente("m.rossi@unisa.it", "Mario", "   "));
        assertTrue(docenti.isEmpty());
    }

    @Test
    @DisplayName("UTC2.3 – E-mail con formato non valido: inserimento rifiutato")
    public void testEmailNonValida() {
        assertThrows(DatiNonValidiException.class, () -> gestore.inserisciDocente("mariorossi", "Mario", "Rossi"));
        assertThrows(DatiNonValidiException.class, () -> gestore.inserisciDocente("mario@unisa", "Mario", "Rossi"));
        assertThrows(DatiNonValidiException.class, () -> gestore.inserisciDocente("mario rossi@unisa.it", "Mario", "Rossi"));
        assertTrue(docenti.isEmpty());
    }

    @Test
    @DisplayName("UTC2.4 – L'e-mail di esempio del form è accettata (regressione)")
    public void testEmailEsempioForm() throws Exception {
        gestore.inserisciDocente("mariorossi1@docenti.it", "Mario", "Rossi");
        assertNotNull(docenti.get("mariorossi1@docenti.it"));
    }

    @Test
    @DisplayName("UTC2.5 – E-mail già registrata, anche con maiuscole diverse: duplicato")
    public void testDuplicato() throws Exception {
        gestore.inserisciDocente("m.rossi@unisa.it", "Mario", "Rossi");
        assertThrows(ElementoDuplicatoException.class, () -> gestore.inserisciDocente("M.ROSSI@unisa.it", "Marco", "Rossi"));
        assertEquals(1, docenti.size());
    }

    @Test
    @DisplayName("UTC2.6 – E-mail di un docente eliminato: duplicato (FI2.1)")
    public void testDuplicatoEliminato() throws Exception {
        gestore.inserisciDocente("m.rossi@unisa.it", "Mario", "Rossi");
        gestore.eliminaDocente("m.rossi@unisa.it", LocalDateTime.of(2026, 12, 14, 8, 0));
        assertThrows(ElementoDuplicatoException.class, () -> gestore.inserisciDocente("m.rossi@unisa.it", "Mario", "Rossi"));
    }

    @Test
    @DisplayName("UTC2.7 – Salvataggio fallito durante l'inserimento: il docente non resta in memoria")
    public void testRollbackInserimento() {
        dati.setSalvataggioFallito(true);
        assertThrows(ArchivioException.class, () -> gestore.inserisciDocente("m.rossi@unisa.it", "Mario", "Rossi"));
        assertTrue(docenti.isEmpty());
    }

    @Test
    @DisplayName("UTC2.8 – Modifica valida: nome e cognome aggiornati, e-mail invariata")
    public void testModificaValida() throws Exception {
        gestore.inserisciDocente("m.rossi@unisa.it", "Mario", "Rossi");
        gestore.modificaDocente("M.Rossi@unisa.it", "Marco", "Russo");
        Docente d = docenti.get("m.rossi@unisa.it");
        assertEquals("Marco", d.getNome());
        assertEquals("Russo", d.getCognome());
        assertEquals("m.rossi@unisa.it", d.getEmail());
    }

    @Test
    @DisplayName("UTC2.9 – Modifica di un docente inesistente o eliminato: non trovato")
    public void testModificaNonTrovato() throws Exception {
        assertThrows(ElementoNonTrovatoException.class, () -> gestore.modificaDocente("x@unisa.it", "A", "B"));
        gestore.inserisciDocente("m.rossi@unisa.it", "Mario", "Rossi");
        gestore.eliminaDocente("m.rossi@unisa.it", LocalDateTime.of(2026, 12, 14, 8, 0));
        assertThrows(ElementoNonTrovatoException.class, () -> gestore.modificaDocente("m.rossi@unisa.it", "A", "B"));
    }

    @Test
    @DisplayName("UTC2.10 – Salvataggio fallito durante la modifica: tornano i dati precedenti")
    public void testRollbackModifica() throws Exception {
        gestore.inserisciDocente("m.rossi@unisa.it", "Mario", "Rossi");
        dati.setSalvataggioFallito(true);
        assertThrows(ArchivioException.class, () -> gestore.modificaDocente("m.rossi@unisa.it", "Marco", "Russo"));
        Docente d = docenti.get("m.rossi@unisa.it");
        assertEquals("Mario", d.getNome());
        assertEquals("Rossi", d.getCognome());
    }

    @Test
    @DisplayName("UTC2.11 – Docente con prenotazione futura: cancellazione negata (ED1.6)")
    public void testEliminazioneConPrenotazioneFutura() throws Exception {
        gestore.inserisciDocente("m.rossi@unisa.it", "Mario", "Rossi");
        aggiungiPrenotazione("m.rossi@unisa.it");
        assertThrows(CancellazioneNegataException.class,
                () -> gestore.eliminaDocente("m.rossi@unisa.it", LocalDateTime.of(DATA, LocalTime.of(8, 59))));
        assertFalse(docenti.get("m.rossi@unisa.it").isEliminato());
    }

    @Test
    @DisplayName("UTC2.12 – Docente con prenotazione appena iniziata: cancellazione negata (valore limite)")
    public void testEliminazioneConPrenotazioneInCorso() throws Exception {
        gestore.inserisciDocente("m.rossi@unisa.it", "Mario", "Rossi");
        aggiungiPrenotazione("m.rossi@unisa.it");
        assertThrows(CancellazioneNegataException.class,
                () -> gestore.verificaEliminazione("m.rossi@unisa.it", LocalDateTime.of(DATA, INIZIO)));
    }

    @Test
    @DisplayName("UTC2.13 – Docente con sola prenotazione appena conclusa: eliminazione logica (ED1.9, valore limite)")
    public void testEliminazioneConPrenotazioneConclusa() throws Exception {
        gestore.inserisciDocente("m.rossi@unisa.it", "Mario", "Rossi");
        aggiungiPrenotazione("m.rossi@unisa.it");
        gestore.eliminaDocente("m.rossi@unisa.it", LocalDateTime.of(DATA, FINE));
        assertTrue(docenti.get("m.rossi@unisa.it").isEliminato());
        assertTrue(gestore.getDocentiTotali().isEmpty());
        assertEquals(1, dati.getArchivio().getPrenotazioni().size());
    }

    @Test
    @DisplayName("UTC2.14 – Salvataggio fallito durante l'eliminazione: il docente non risulta eliminato")
    public void testRollbackEliminazione() throws Exception {
        gestore.inserisciDocente("m.rossi@unisa.it", "Mario", "Rossi");
        dati.setSalvataggioFallito(true);
        assertThrows(ArchivioException.class,
                () -> gestore.eliminaDocente("m.rossi@unisa.it", LocalDateTime.of(2026, 12, 14, 8, 0)));
        assertFalse(docenti.get("m.rossi@unisa.it").isEliminato());
    }

    @Test
    @DisplayName("UTC2.15 – Elenco ordinato per cognome e nome senza distinzione di maiuscole (FI2.4)")
    public void testElencoOrdinato() throws Exception {
        gestore.inserisciDocente("l.verdi@unisa.it", "Luca", "Verdi");
        gestore.inserisciDocente("a.bianchi@unisa.it", "anna", "bianchi");
        gestore.inserisciDocente("m.rossi@unisa.it", "Mario", "Rossi");
        gestore.inserisciDocente("b.rossi@unisa.it", "Bruno", "Rossi");
        List<Docente> elenco = gestore.getDocentiTotali();
        assertEquals("a.bianchi@unisa.it", elenco.get(0).getEmail());
        assertEquals("b.rossi@unisa.it", elenco.get(1).getEmail());
        assertEquals("m.rossi@unisa.it", elenco.get(2).getEmail());
        assertEquals("l.verdi@unisa.it", elenco.get(3).getEmail());
    }

    @Test
    @DisplayName("UTC2.16 – Ricerca parziale su cognome ed e-mail, senza distinzione di maiuscole (FI2.5)")
    public void testRicerca() throws Exception {
        gestore.inserisciDocente("m.rossi@unisa.it", "Mario", "Rossi");
        gestore.inserisciDocente("l.verdi@docenti.it", "Luca", "Verdi");
        assertEquals(1, gestore.ricercaDocente("ROSS").size());
        assertEquals(1, gestore.ricercaDocente("docenti").size());
        assertEquals(2, gestore.ricercaDocente("").size());
        assertTrue(gestore.ricercaDocente("zzz").isEmpty());
    }
}
