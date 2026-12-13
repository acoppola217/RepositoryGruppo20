/**
 * @file GestorePrenotazioneTest.java
 * @brief Unit test della classe GestorePrenotazione.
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
 * @brief Casi di test UTC3.x per GestorePrenotazione (FI4.1–FI4.9, ED1.3–ED1.5, ED1.12, NF3).
 *
 * Tutti i test usano un istante "adesso" fisso, lunedì 14/12/2026 alle 8:00,
 * e prenotazioni a partire da martedì 15/12/2026.
 */
public class GestorePrenotazioneTest {

    private static final LocalDateTime ADESSO = LocalDateTime.of(2026, 12, 14, 8, 0);
    private static final LocalDate DATA = LocalDate.of(2026, 12, 15);
    private static final LocalTime ORE_9 = LocalTime.of(9, 0);
    private static final LocalTime ORE_10 = LocalTime.of(10, 0);
    private static final LocalTime ORE_11 = LocalTime.of(11, 0);
    private static final LocalTime ORE_12 = LocalTime.of(12, 0);
    private static final LocalTime ORE_13 = LocalTime.of(13, 0);
    private static final LocalTime ORE_14 = LocalTime.of(14, 0);
    private static final LocalTime ORE_16 = LocalTime.of(16, 0);

    private static final String ROSSI = "m.rossi@unisa.it";
    private static final String BIANCHI = "l.bianchi@unisa.it";

    private GestoreDatiStub dati;
    private GestorePrenotazione gestore;
    private Map<Integer, Prenotazione> prenotazioni;

    @BeforeEach
    public void setUp() {
        dati = new GestoreDatiStub();
        dati.getArchivio().getAule().put("AL01", new Aula("AL01", "Aula 1", "E1", 0, 50));
        dati.getArchivio().getAule().put("AL02", new Aula("AL02", "Aula 2", "E1", 1, 80));
        dati.getArchivio().getDocenti().put(ROSSI, new Docente(ROSSI, "Mario", "Rossi"));
        dati.getArchivio().getDocenti().put(BIANCHI, new Docente(BIANCHI, "Luca", "Bianchi"));
        gestore = new GestorePrenotazione(dati);
        prenotazioni = dati.getArchivio().getPrenotazioni();
    }

    /** Inserisce una prenotazione singola di Rossi in AL01 il giorno DATA dalle 9 alle 11. */
    private void inserisciBase() throws Exception {
        gestore.inserisciPrenotazione("AL01", ROSSI, TipoAttivita.LEZIONE, "Analisi", DATA, ORE_9, ORE_11, ADESSO);
    }

    /** Inserisce una serie settimanale di 4 occorrenze (15/12, 22/12, 29/12, 05/01) di Rossi in AL01 dalle 9 alle 11. */
    private void inserisciSerie() throws Exception {
        gestore.inserisciPrenotazione("AL01", ROSSI, TipoAttivita.LEZIONE, "Analisi", DATA, DATA.plusWeeks(3), ORE_9, ORE_11, ADESSO);
    }

    // ---------------------------------------------------------------- inserimento singolo

    @Test
    @DisplayName("UTC3.1 – Inserimento di una prenotazione singola valida (FI4.1)")
    public void testInserimentoValido() throws Exception {
        gestore.inserisciPrenotazione("al01", "M.Rossi@unisa.it", TipoAttivita.LEZIONE, " Analisi ", DATA, ORE_9, ORE_11, ADESSO);
        assertEquals(1, prenotazioni.size());
        Prenotazione p = gestore.getPrenotazioniTotali().get(0);
        assertEquals("AL01", p.getAula().getId());
        assertEquals(ROSSI, p.getDocente().getEmail());
        assertEquals("Analisi", p.getNome());
        assertFalse(p.isRicorrente());
    }

    @Test
    @DisplayName("UTC3.2 – Campo obbligatorio mancante: inserimento rifiutato (ED1.3)")
    public void testCampoMancante() {
        assertThrows(DatiNonValidiException.class,
                () -> gestore.inserisciPrenotazione("AL01", ROSSI, TipoAttivita.LEZIONE, "", DATA, ORE_9, ORE_11, ADESSO));
        assertThrows(DatiNonValidiException.class,
                () -> gestore.inserisciPrenotazione("AL01", ROSSI, null, "Analisi", DATA, ORE_9, ORE_11, ADESSO));
        assertThrows(DatiNonValidiException.class,
                () -> gestore.inserisciPrenotazione("AL01", ROSSI, TipoAttivita.LEZIONE, "Analisi", null, ORE_9, ORE_11, ADESSO));
        assertTrue(prenotazioni.isEmpty());
    }

    @Test
    @DisplayName("UTC3.3 – Ora di fine uguale all'ora di inizio: rifiutata (valore limite)")
    public void testFineUgualeInizio() {
        assertThrows(DatiNonValidiException.class,
                () -> gestore.inserisciPrenotazione("AL01", ROSSI, TipoAttivita.LEZIONE, "Analisi", DATA, ORE_9, ORE_9, ADESSO));
    }

    @Test
    @DisplayName("UTC3.4 – Inizio nel passato rifiutato, inizio esattamente adesso accettato (valore limite)")
    public void testPrenotazioneNelPassato() throws Exception {
        LocalDate oggi = ADESSO.toLocalDate();
        assertThrows(DatiNonValidiException.class,
                () -> gestore.inserisciPrenotazione("AL01", ROSSI, TipoAttivita.LEZIONE, "Analisi", oggi, LocalTime.of(7, 59), ORE_9, ADESSO));
        gestore.inserisciPrenotazione("AL01", ROSSI, TipoAttivita.LEZIONE, "Analisi", oggi, LocalTime.of(8, 0), ORE_9, ADESSO);
        assertEquals(1, prenotazioni.size());
    }

    @Test
    @DisplayName("UTC3.5 – Aula o docente inesistenti o eliminati: non trovati (ED1.9)")
    public void testElementiNonTrovati() {
        assertThrows(ElementoNonTrovatoException.class,
                () -> gestore.inserisciPrenotazione("AL99", ROSSI, TipoAttivita.LEZIONE, "Analisi", DATA, ORE_9, ORE_11, ADESSO));
        assertThrows(ElementoNonTrovatoException.class,
                () -> gestore.inserisciPrenotazione("AL01", "x@unisa.it", TipoAttivita.LEZIONE, "Analisi", DATA, ORE_9, ORE_11, ADESSO));
        dati.getArchivio().getAule().get("AL02").setEliminato(true);
        assertThrows(ElementoNonTrovatoException.class,
                () -> gestore.inserisciPrenotazione("AL02", ROSSI, TipoAttivita.LEZIONE, "Analisi", DATA, ORE_9, ORE_11, ADESSO));
        assertTrue(prenotazioni.isEmpty());
    }

    // ---------------------------------------------------------------- sovrapposizioni

    @Test
    @DisplayName("UTC3.6 – Stessa aula, orari sovrapposti: sovrapposizione (ED1.5)")
    public void testSovrapposizioneAula() throws Exception {
        inserisciBase();
        SovrapposizionePrenotazioneException ex = assertThrows(SovrapposizionePrenotazioneException.class,
                () -> gestore.inserisciPrenotazione("AL01", BIANCHI, TipoAttivita.ESAME, "Fisica", DATA, ORE_10, ORE_12, ADESSO));
        assertTrue(ex.getMessage().contains("Analisi"));
        assertEquals(1, prenotazioni.size());
    }

    @Test
    @DisplayName("UTC3.7 – Stesso docente in un'altra aula, orari sovrapposti: sovrapposizione (ED1.5)")
    public void testSovrapposizioneDocente() throws Exception {
        inserisciBase();
        assertThrows(SovrapposizionePrenotazioneException.class,
                () -> gestore.inserisciPrenotazione("AL02", ROSSI, TipoAttivita.ESAME, "Fisica", DATA, ORE_10, ORE_12, ADESSO));
        assertEquals(1, prenotazioni.size());
    }

    @Test
    @DisplayName("UTC3.8 – Intervalli adiacenti [9,11) e [11,13): nessuna sovrapposizione (valore limite)")
    public void testIntervalliAdiacenti() throws Exception {
        inserisciBase();
        gestore.inserisciPrenotazione("AL01", ROSSI, TipoAttivita.ESAME, "Fisica", DATA, ORE_11, ORE_13, ADESSO);
        assertEquals(2, prenotazioni.size());
    }

    // ---------------------------------------------------------------- serie

    @Test
    @DisplayName("UTC3.9 – Serie settimanale: un'occorrenza per settimana, stessa serie (FI4.2, ED1.4)")
    public void testInserimentoSerie() throws Exception {
        inserisciSerie();
        List<Prenotazione> elenco = gestore.getPrenotazioniTotali();
        assertEquals(4, elenco.size());
        int idSerie = elenco.get(0).getIdSerie();
        assertTrue(idSerie != 0);
        for (int i = 0; i < 4; i++) {
            Prenotazione p = elenco.get(i);
            assertEquals(DATA.plusWeeks(i), p.getData());
            assertEquals(idSerie, p.getIdSerie());
            assertEquals(DATA.plusWeeks(3), p.getDataTermineSerie());
        }
    }

    @Test
    @DisplayName("UTC3.10 – Data di termine a un anno accettata, oltre un anno rifiutata (valore limite)")
    public void testDurataSerie() throws Exception {
        assertThrows(DatiNonValidiException.class,
                () -> gestore.verificaInserimento("AL01", ROSSI, TipoAttivita.LEZIONE, "Analisi", DATA, DATA.plusYears(1).plusDays(1), ORE_9, ORE_11, ADESSO));
        assertDoesNotThrow(
                () -> gestore.verificaInserimento("AL01", ROSSI, TipoAttivita.LEZIONE, "Analisi", DATA, DATA.plusYears(1), ORE_9, ORE_11, ADESSO));
    }

    @Test
    @DisplayName("UTC3.11 – Data di termine precedente alla prima occorrenza: rifiutata")
    public void testTermineSerieAntecedente() {
        assertThrows(DatiNonValidiException.class,
                () -> gestore.inserisciPrenotazione("AL01", ROSSI, TipoAttivita.LEZIONE, "Analisi", DATA, DATA.minusDays(1), ORE_9, ORE_11, ADESSO));
        assertTrue(prenotazioni.isEmpty());
    }

    @Test
    @DisplayName("UTC3.12 – Data di termine mancante: DatiNonValidiException (regressione)")
    public void testTermineSerieMancante() {
        assertThrows(DatiNonValidiException.class,
                () -> gestore.inserisciPrenotazione("AL01", ROSSI, TipoAttivita.LEZIONE, "Analisi", DATA, null, ORE_9, ORE_11, ADESSO));
    }

    @Test
    @DisplayName("UTC3.13 – Una sola occorrenza in conflitto: l'intera serie è rifiutata (FI4.2)")
    public void testSerieConConflitto() throws Exception {
        gestore.inserisciPrenotazione("AL01", BIANCHI, TipoAttivita.ESAME, "Fisica", DATA.plusWeeks(2), ORE_10, ORE_11, ADESSO);
        assertThrows(SovrapposizionePrenotazioneException.class, this::inserisciSerie);
        assertEquals(1, prenotazioni.size());
    }

    // ---------------------------------------------------------------- modifica

    @Test
    @DisplayName("UTC3.14 – Modifica dell'orario spostando la prenotazione più tardi (FI4.7)")
    public void testModificaOrario() throws Exception {
        inserisciBase();
        int id = gestore.getPrenotazioniTotali().get(0).getId();
        gestore.modificaPrenotazione(id, "AL02", BIANCHI, TipoAttivita.SEMINARIO, "Seminario", DATA, ORE_14, ORE_16, ADESSO);
        Prenotazione p = prenotazioni.get(id);
        assertEquals("AL02", p.getAula().getId());
        assertEquals(BIANCHI, p.getDocente().getEmail());
        assertEquals(ORE_14, p.getOraInizio());
        assertEquals(ORE_16, p.getOraFine());
    }

    @Test
    @DisplayName("UTC3.15 – La prenotazione modificata non va in conflitto con la sua vecchia versione (FI4.9)")
    public void testModificaSenzaConflittoConSeStessa() throws Exception {
        inserisciBase();
        int id = gestore.getPrenotazioniTotali().get(0).getId();
        gestore.modificaPrenotazione(id, "AL01", ROSSI, TipoAttivita.LEZIONE, "Analisi", DATA, ORE_10, ORE_12, ADESSO);
        assertEquals(ORE_10, prenotazioni.get(id).getOraInizio());
    }

    @Test
    @DisplayName("UTC3.16 – Modifica di una sola occorrenza: esce dalla serie, le altre restano (FI4.7)")
    public void testModificaOccorrenza() throws Exception {
        inserisciSerie();
        List<Prenotazione> elenco = gestore.getPrenotazioniTotali();
        int id = elenco.get(1).getId();
        gestore.modificaPrenotazione(id, "AL01", ROSSI, TipoAttivita.LEZIONE, "Analisi", DATA.plusWeeks(1), ORE_14, ORE_16, ADESSO);
        assertFalse(prenotazioni.get(id).isRicorrente());
        assertTrue(elenco.get(0).isRicorrente());
        assertTrue(elenco.get(2).isRicorrente());
    }

    @Test
    @DisplayName("UTC3.17 – Prenotazione già iniziata: modifica negata (valore limite)")
    public void testModificaIniziata() throws Exception {
        inserisciBase();
        int id = gestore.getPrenotazioniTotali().get(0).getId();
        LocalDateTime inizio = LocalDateTime.of(DATA, ORE_9);
        assertThrows(ModificaNegataException.class,
                () -> gestore.modificaPrenotazione(id, "AL01", ROSSI, TipoAttivita.LEZIONE, "Analisi", DATA.plusDays(1), ORE_9, ORE_11, inizio));
    }

    @Test
    @DisplayName("UTC3.18 – Modifica delle occorrenze future: cambiano solo quelle future, date invariate (FI4.8)")
    public void testModificaSerieFutura() throws Exception {
        inserisciSerie();
        List<Prenotazione> elenco = gestore.getPrenotazioniTotali();
        LocalDateTime dopoLaSeconda = LocalDateTime.of(DATA.plusWeeks(1), ORE_12);
        gestore.modificaSerieFutura(elenco.get(2).getId(), "AL01", ROSSI, TipoAttivita.LEZIONE, "Analisi", ORE_14, ORE_16, dopoLaSeconda);
        assertEquals(ORE_9, prenotazioni.get(elenco.get(0).getId()).getOraInizio());
        assertEquals(ORE_9, prenotazioni.get(elenco.get(1).getId()).getOraInizio());
        assertEquals(ORE_14, prenotazioni.get(elenco.get(2).getId()).getOraInizio());
        assertEquals(ORE_14, prenotazioni.get(elenco.get(3).getId()).getOraInizio());
        assertEquals(DATA.plusWeeks(3), prenotazioni.get(elenco.get(3).getId()).getData());
    }

    @Test
    @DisplayName("UTC3.19 – Modifica della serie in conflitto: nessuna occorrenza cambia (FI4.8, FI4.9)")
    public void testModificaSerieConConflitto() throws Exception {
        inserisciSerie();
        gestore.inserisciPrenotazione("AL01", BIANCHI, TipoAttivita.ESAME, "Fisica", DATA.plusWeeks(3), ORE_14, ORE_16, ADESSO);
        int id = gestore.getPrenotazioniTotali().get(0).getId();
        assertThrows(SovrapposizionePrenotazioneException.class,
                () -> gestore.modificaSerieFutura(id, "AL01", ROSSI, TipoAttivita.LEZIONE, "Analisi", ORE_14, ORE_16, ADESSO));
        for (Prenotazione p : gestore.ricercaPerDocente(ROSSI)) {
            assertEquals(ORE_9, p.getOraInizio());
        }
    }

    // ---------------------------------------------------------------- eliminazione

    @Test
    @DisplayName("UTC3.20 – Eliminazione di una prenotazione futura (FI4.5)")
    public void testEliminazioneFutura() throws Exception {
        inserisciBase();
        int id = gestore.getPrenotazioniTotali().get(0).getId();
        gestore.eliminaPrenotazione(id, ADESSO);
        assertTrue(prenotazioni.isEmpty());
    }

    @Test
    @DisplayName("UTC3.21 – Prenotazione in corso: eliminazione negata (ED1.12)")
    public void testEliminazioneInCorso() throws Exception {
        inserisciBase();
        int id = gestore.getPrenotazioniTotali().get(0).getId();
        assertThrows(CancellazioneNegataException.class,
                () -> gestore.eliminaPrenotazione(id, LocalDateTime.of(DATA, ORE_10)));
        assertEquals(1, prenotazioni.size());
    }

    @Test
    @DisplayName("UTC3.22 – Eliminazione delle occorrenze future: restano quelle già iniziate (FI4.6)")
    public void testEliminazioneSerieFutura() throws Exception {
        inserisciSerie();
        List<Prenotazione> elenco = gestore.getPrenotazioniTotali();
        LocalDateTime dopoLaSeconda = LocalDateTime.of(DATA.plusWeeks(1), ORE_12);
        gestore.eliminaSerieFutura(elenco.get(2).getId(), dopoLaSeconda);
        assertEquals(2, prenotazioni.size());
        assertNotNull(prenotazioni.get(elenco.get(0).getId()));
        assertNotNull(prenotazioni.get(elenco.get(1).getId()));
    }

    // ---------------------------------------------------------------- salvataggio non riuscito

    @Test
    @DisplayName("UTC3.23 – Salvataggio fallito durante l'inserimento di una serie: nessuna occorrenza resta (NF3)")
    public void testRollbackSerie() {
        dati.setSalvataggioFallito(true);
        assertThrows(ArchivioException.class, this::inserisciSerie);
        assertTrue(prenotazioni.isEmpty());
    }

    @Test
    @DisplayName("UTC3.24 – Salvataggio fallito durante la modifica: torna la prenotazione originale (NF3)")
    public void testRollbackModifica() throws Exception {
        inserisciBase();
        int id = gestore.getPrenotazioniTotali().get(0).getId();
        dati.setSalvataggioFallito(true);
        assertThrows(ArchivioException.class,
                () -> gestore.modificaPrenotazione(id, "AL02", BIANCHI, TipoAttivita.ESAME, "Fisica", DATA, ORE_14, ORE_16, ADESSO));
        Prenotazione p = prenotazioni.get(id);
        assertEquals("AL01", p.getAula().getId());
        assertEquals(ORE_9, p.getOraInizio());
    }

    @Test
    @DisplayName("UTC3.25 – Salvataggio fallito durante l'eliminazione: la prenotazione resta (NF3)")
    public void testRollbackEliminazione() throws Exception {
        inserisciBase();
        int id = gestore.getPrenotazioniTotali().get(0).getId();
        dati.setSalvataggioFallito(true);
        assertThrows(ArchivioException.class, () -> gestore.eliminaPrenotazione(id, ADESSO));
        assertEquals(1, prenotazioni.size());
    }

    // ---------------------------------------------------------------- ricerche e riepilogo

    @Test
    @DisplayName("UTC3.26 – Ricerca parziale per aula e per docente, ordinata per data e ora (FI4.4)")
    public void testRicerche() throws Exception {
        inserisciBase();
        gestore.inserisciPrenotazione("AL02", BIANCHI, TipoAttivita.ESAME, "Fisica", DATA, ORE_9, ORE_10, ADESSO);
        assertEquals(1, gestore.ricercaPerAula("l01").size());
        assertEquals(2, gestore.ricercaPerAula("al0").size());
        assertEquals(1, gestore.ricercaPerDocente("BIANCHI").size());
        assertTrue(gestore.ricercaPerDocente("zzz").isEmpty());
        List<Prenotazione> tutte = gestore.ricercaPerAula("AL");
        assertEquals("AL01", tutte.get(0).getAula().getId());
    }

    @Test
    @DisplayName("UTC3.27 – Riepilogo: in programma esclude le concluse, giornata conta solo quel giorno (FI5.1)")
    public void testRiepilogo() throws Exception {
        inserisciSerie();
        LocalDateTime dopoLaPrima = LocalDateTime.of(DATA, ORE_11);
        assertEquals(3, gestore.getPrenotazioniInProgramma(dopoLaPrima).size());
        assertEquals(1, gestore.getPrenotazioniGiornata(DATA).size());
        assertTrue(gestore.getPrenotazioniGiornata(DATA.plusDays(1)).isEmpty());
    }
}
