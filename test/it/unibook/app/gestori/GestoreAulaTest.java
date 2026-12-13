/**
 * @file GestoreAulaTest.java
 * @brief Unit test della classe GestoreAula.
 *
 * @author gruppo20
 * @date 11 Dicembre 2026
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
 * @brief Casi di test UTC4.x per GestoreAula (FI1.1–FI1.6, NF3).
 */
public class GestoreAulaTest {

    private static final LocalDate DATA = LocalDate.of(2026, 12, 15);
    private static final LocalTime INIZIO = LocalTime.of(9, 0);
    private static final LocalTime FINE = LocalTime.of(11, 0);
    private static final LocalDateTime ADESSO = LocalDateTime.of(2026, 12, 14, 8, 0);

    private GestoreDatiStub dati;
    private GestoreAula gestore;
    private Map<String, Aula> aule;

    @BeforeEach
    public void setUp() {
        dati = new GestoreDatiStub();
        gestore = new GestoreAula(dati);
        aule = dati.getArchivio().getAule();
    }

    /** Aggiunge direttamente all'archivio una prenotazione dell'aula indicata il giorno DATA dalle 9 alle 11. */
    private void aggiungiPrenotazione(String codice) {
        Docente docente = new Docente("m.rossi@unisa.it", "Mario", "Rossi");
        Prenotazione p = new Prenotazione(1, 0, aule.get(codice), docente, TipoAttivita.LEZIONE, "Analisi", DATA, INIZIO, FINE, null);
        dati.getArchivio().getPrenotazioni().put(1, p);
    }

    @Test
    @DisplayName("UTC4.1 – Inserimento valido: codice in maiuscolo, nome ed edificio senza spazi")
    public void testInserimentoValido() throws Exception {
        gestore.inserisciAula(" al01 ", " Aula 1 ", " E1 ", 2, 50);
        Aula a = aule.get("AL01");
        assertNotNull(a);
        assertEquals("AL01", a.getId());
        assertEquals("Aula 1", a.getNome());
        assertEquals("E1", a.getEdificio());
        assertEquals(2, a.getPiano());
        assertEquals(50, a.getCapienza());
        assertFalse(a.isEliminato());
    }

    @Test
    @DisplayName("UTC4.2 – Campo obbligatorio vuoto: inserimento rifiutato")
    public void testCampoVuoto() {
        assertThrows(DatiNonValidiException.class, () -> gestore.inserisciAula("", "Aula 1", "E1", 0, 50));
        assertThrows(DatiNonValidiException.class, () -> gestore.inserisciAula("AL01", "  ", "E1", 0, 50));
        assertThrows(DatiNonValidiException.class, () -> gestore.inserisciAula("AL01", "Aula 1", "", 0, 50));
        assertTrue(aule.isEmpty());
    }

    @Test
    @DisplayName("UTC4.3 – Codice senza il formato AL seguito da cifre: inserimento rifiutato")
    public void testCodiceNonValido() {
        assertThrows(DatiNonValidiException.class, () -> gestore.inserisciAula("A01", "Aula 1", "E1", 0, 50));
        assertThrows(DatiNonValidiException.class, () -> gestore.inserisciAula("AL", "Aula 1", "E1", 0, 50));
        assertThrows(DatiNonValidiException.class, () -> gestore.inserisciAula("ALX1", "Aula 1", "E1", 0, 50));
        assertTrue(aule.isEmpty());
    }

    @Test
    @DisplayName("UTC4.4 – Piano: -1 rifiutato, 0 accettato (valore limite)")
    public void testPianoLimite() throws Exception {
        assertThrows(DatiNonValidiException.class, () -> gestore.inserisciAula("AL01", "Aula 1", "E1", -1, 50));
        gestore.inserisciAula("AL01", "Aula 1", "E1", 0, 50);
        assertEquals(0, aule.get("AL01").getPiano());
    }

    @Test
    @DisplayName("UTC4.5 – Capienza: 0 rifiutata, 1 accettata (valore limite)")
    public void testCapienzaLimite() throws Exception {
        assertThrows(DatiNonValidiException.class, () -> gestore.inserisciAula("AL01", "Aula 1", "E1", 0, 0));
        gestore.inserisciAula("AL01", "Aula 1", "E1", 0, 1);
        assertEquals(1, aule.get("AL01").getCapienza());
    }

    @Test
    @DisplayName("UTC4.6 – Codice già presente, anche con maiuscole diverse o di un'aula eliminata: duplicato")
    public void testDuplicato() throws Exception {
        gestore.inserisciAula("AL01", "Aula 1", "E1", 0, 50);
        assertThrows(ElementoDuplicatoException.class, () -> gestore.inserisciAula("al01", "Altra", "E2", 1, 30));
        gestore.eliminaAula("AL01", ADESSO);
        assertThrows(ElementoDuplicatoException.class, () -> gestore.inserisciAula("AL01", "Altra", "E2", 1, 30));
        assertEquals(1, aule.size());
    }

    @Test
    @DisplayName("UTC4.7 – Salvataggio fallito durante l'inserimento: l'aula non resta in memoria")
    public void testRollbackInserimento() {
        dati.setSalvataggioFallito(true);
        assertThrows(ArchivioException.class, () -> gestore.inserisciAula("AL01", "Aula 1", "E1", 0, 50));
        assertTrue(aule.isEmpty());
    }

    @Test
    @DisplayName("UTC4.8 – Modifica valida: dati aggiornati, codice invariato")
    public void testModificaValida() throws Exception {
        gestore.inserisciAula("AL01", "Aula 1", "E1", 0, 50);
        gestore.modificaAula("al01", " Aula Magna ", " E2 ", 1, 120);
        Aula a = aule.get("AL01");
        assertEquals("Aula Magna", a.getNome());
        assertEquals("E2", a.getEdificio());
        assertEquals(1, a.getPiano());
        assertEquals(120, a.getCapienza());
    }

    @Test
    @DisplayName("UTC4.9 – Modifica con piano negativo o capienza nulla: rifiutata, dati invariati")
    public void testModificaDatiNonValidi() throws Exception {
        gestore.inserisciAula("AL01", "Aula 1", "E1", 0, 50);
        assertThrows(DatiNonValidiException.class, () -> gestore.modificaAula("AL01", "Aula 1", "E1", -1, 50));
        assertThrows(DatiNonValidiException.class, () -> gestore.modificaAula("AL01", "Aula 1", "E1", 0, 0));
        assertThrows(DatiNonValidiException.class, () -> gestore.modificaAula("AL01", "", "E1", 0, 50));
        Aula a = aule.get("AL01");
        assertEquals(0, a.getPiano());
        assertEquals(50, a.getCapienza());
        assertEquals("Aula 1", a.getNome());
    }

    @Test
    @DisplayName("UTC4.10 – Modifica di un'aula inesistente o eliminata: non trovata")
    public void testModificaNonTrovata() throws Exception {
        assertThrows(ElementoNonTrovatoException.class, () -> gestore.modificaAula("AL99", "Aula", "E1", 0, 50));
        gestore.inserisciAula("AL01", "Aula 1", "E1", 0, 50);
        gestore.eliminaAula("AL01", ADESSO);
        assertThrows(ElementoNonTrovatoException.class, () -> gestore.modificaAula("AL01", "Aula", "E1", 0, 50));
    }

    @Test
    @DisplayName("UTC4.11 – Salvataggio fallito durante la modifica: tornano i dati precedenti")
    public void testRollbackModifica() throws Exception {
        gestore.inserisciAula("AL01", "Aula 1", "E1", 0, 50);
        dati.setSalvataggioFallito(true);
        assertThrows(ArchivioException.class, () -> gestore.modificaAula("AL01", "Aula Magna", "E2", 1, 120));
        Aula a = aule.get("AL01");
        assertEquals("Aula 1", a.getNome());
        assertEquals("E1", a.getEdificio());
        assertEquals(0, a.getPiano());
        assertEquals(50, a.getCapienza());
    }

    @Test
    @DisplayName("UTC4.12 – Aula con prenotazione futura: cancellazione negata")
    public void testEliminazioneConPrenotazioneFutura() throws Exception {
        gestore.inserisciAula("AL01", "Aula 1", "E1", 0, 50);
        aggiungiPrenotazione("AL01");
        assertThrows(CancellazioneNegataException.class,
                () -> gestore.eliminaAula("AL01", LocalDateTime.of(DATA, LocalTime.of(8, 59))));
        assertFalse(aule.get("AL01").isEliminato());
    }

    @Test
    @DisplayName("UTC4.13 – Aula con prenotazione appena iniziata: cancellazione negata (valore limite)")
    public void testEliminazioneConPrenotazioneInCorso() throws Exception {
        gestore.inserisciAula("AL01", "Aula 1", "E1", 0, 50);
        aggiungiPrenotazione("AL01");
        assertThrows(CancellazioneNegataException.class,
                () -> gestore.verificaEliminazione("AL01", LocalDateTime.of(DATA, INIZIO)));
    }

    @Test
    @DisplayName("UTC4.14 – Aula con sola prenotazione appena conclusa: eliminazione logica (valore limite)")
    public void testEliminazioneConPrenotazioneConclusa() throws Exception {
        gestore.inserisciAula("AL01", "Aula 1", "E1", 0, 50);
        aggiungiPrenotazione("AL01");
        gestore.eliminaAula("AL01", LocalDateTime.of(DATA, FINE));
        assertTrue(aule.get("AL01").isEliminato());
        assertTrue(gestore.getAuleTotali().isEmpty());
        assertEquals(1, dati.getArchivio().getPrenotazioni().size());
    }

    @Test
    @DisplayName("UTC4.15 – Eliminazione di un'aula inesistente o già eliminata: non trovata")
    public void testEliminazioneNonTrovata() throws Exception {
        assertThrows(ElementoNonTrovatoException.class, () -> gestore.eliminaAula("AL99", ADESSO));
        gestore.inserisciAula("AL01", "Aula 1", "E1", 0, 50);
        gestore.eliminaAula("AL01", ADESSO);
        assertThrows(ElementoNonTrovatoException.class, () -> gestore.eliminaAula("AL01", ADESSO));
    }

    @Test
    @DisplayName("UTC4.16 – Salvataggio fallito durante l'eliminazione: l'aula non risulta eliminata")
    public void testRollbackEliminazione() throws Exception {
        gestore.inserisciAula("AL01", "Aula 1", "E1", 0, 50);
        dati.setSalvataggioFallito(true);
        assertThrows(ArchivioException.class, () -> gestore.eliminaAula("AL01", ADESSO));
        assertFalse(aule.get("AL01").isEliminato());
    }

    @Test
    @DisplayName("UTC4.17 – Elenco ordinato per codice senza aule eliminate")
    public void testElencoOrdinato() throws Exception {
        gestore.inserisciAula("AL03", "Aula 3", "E1", 0, 50);
        gestore.inserisciAula("AL01", "Aula 1", "E1", 0, 50);
        gestore.inserisciAula("AL02", "Aula 2", "E1", 0, 50);
        gestore.eliminaAula("AL02", ADESSO);
        List<Aula> elenco = gestore.getAuleTotali();
        assertEquals(2, elenco.size());
        assertEquals("AL01", elenco.get(0).getId());
        assertEquals("AL03", elenco.get(1).getId());
    }

    @Test
    @DisplayName("UTC4.18 – Ricerca parziale per nome e per codice, senza distinzione di maiuscole")
    public void testRicercaNomeCodice() throws Exception {
        gestore.inserisciAula("AL01", "Aula Magna", "E1", 0, 200);
        gestore.inserisciAula("AL12", "Laboratorio", "E2", 1, 30);
        assertEquals(1, gestore.ricercaPerNome("MAGN").size());
        assertEquals(2, gestore.ricercaPerNome("").size());
        assertTrue(gestore.ricercaPerNome("zzz").isEmpty());
        assertEquals(1, gestore.ricercaPerCodice("l1").size());
        assertEquals(2, gestore.ricercaPerCodice("al").size());
    }

    @Test
    @DisplayName("UTC4.19 – Ricerca per capienza minima: valore uguale incluso, 0 rifiutato (valori limite)")
    public void testRicercaCapienza() throws Exception {
        gestore.inserisciAula("AL01", "Aula 1", "E1", 0, 50);
        gestore.inserisciAula("AL02", "Aula 2", "E1", 0, 49);
        List<Aula> trovate = gestore.ricercaPerCapienzaMinima(50);
        assertEquals(1, trovate.size());
        assertEquals("AL01", trovate.get(0).getId());
        assertThrows(DatiNonValidiException.class, () -> gestore.ricercaPerCapienzaMinima(0));
    }

    @Test
    @DisplayName("UTC4.20 – Aule disponibili: esclusa l'aula sovrapposta, inclusa quella con orario adiacente")
    public void testAuleDisponibili() throws Exception {
        gestore.inserisciAula("AL01", "Aula 1", "E1", 0, 50);
        gestore.inserisciAula("AL02", "Aula 2", "E1", 0, 50);
        aggiungiPrenotazione("AL01");
        List<Aula> sovrapposte = gestore.ricercaAuleDisponibili(DATA, LocalTime.of(10, 0), LocalTime.of(12, 0));
        assertEquals(1, sovrapposte.size());
        assertEquals("AL02", sovrapposte.get(0).getId());
        assertEquals(2, gestore.ricercaAuleDisponibili(DATA, FINE, LocalTime.of(13, 0)).size());
    }

    @Test
    @DisplayName("UTC4.21 – Aule disponibili con ora di fine non successiva all'inizio: rifiutata")
    public void testAuleDisponibiliOrarioNonValido() {
        assertThrows(DatiNonValidiException.class, () -> gestore.ricercaAuleDisponibili(DATA, INIZIO, INIZIO));
        assertThrows(DatiNonValidiException.class, () -> gestore.ricercaAuleDisponibili(DATA, FINE, INIZIO));
    }

    @Test
    @DisplayName("UTC4.22 – Aule libere per tutta la giornata: esclusa l'aula prenotata quel giorno")
    public void testAuleLibereGiornata() throws Exception {
        gestore.inserisciAula("AL01", "Aula 1", "E1", 0, 50);
        gestore.inserisciAula("AL02", "Aula 2", "E1", 0, 50);
        aggiungiPrenotazione("AL01");
        List<Aula> libere = gestore.getAuleLibereGiornata(DATA);
        assertEquals(1, libere.size());
        assertEquals("AL02", libere.get(0).getId());
        assertEquals(2, gestore.getAuleLibereGiornata(DATA.plusDays(1)).size());
    }
}
