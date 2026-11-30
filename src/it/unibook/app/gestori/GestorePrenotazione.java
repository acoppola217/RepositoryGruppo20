/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unibook.app.gestori;

import it.unibook.app.archivio.GestoreDati;
import it.unibook.app.eccezioni.*;
import it.unibook.app.entita.Prenotazione;
import it.unibook.app.entita.TipoAttivita;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

/**
 *
 * @author chicc
 */
public class GestorePrenotazione {
    
    private GestoreDati gestoreDati;

    public GestorePrenotazione(GestoreDati gestoreDati) {

        //da implementare

    }

    public void inserisciPrenotazione(String codiceAula, String emailDocente, TipoAttivita tipo, String nome, LocalDate data, LocalTime oraInizio, LocalTime oraFine, LocalDateTime adesso) throws DatiNonValidiException, ElementoNonTrovatoException, SovrapposizionePrenotazioneException, ArchivioException {
        //da implementare

    }

    public void inserisciPrenotazione(String codiceAula, String emailDocente, TipoAttivita tipo, String nome, LocalDate data, LocalDate dataTermineSerie, LocalTime oraInizio, LocalTime oraFine, LocalDateTime adesso) throws DatiNonValidiException, ElementoNonTrovatoException, SovrapposizionePrenotazioneException, ArchivioException {

        //da implementare

    }

    public void modificaPrenotazione(int id, String codiceAula, String emailDocente, TipoAttivita tipo, String nome, LocalDate data, LocalTime oraInizio, LocalTime oraFine, LocalDateTime adesso) throws DatiNonValidiException, ElementoNonTrovatoException, ModificaNegataException,SovrapposizionePrenotazioneException, ArchivioException {
    
        //da implementare

    }
    
    public void modificaSerieFutura(int id, String codiceAula, String emailDocente, TipoAttivita tipo, String nome, LocalTime oraInizio, LocalTime oraFine, LocalDateTime adesso) throws DatiNonValidiException, ElementoNonTrovatoException, ModificaNegataException, SovrapposizionePrenotazioneException, ArchivioException {

    //da implementare

    }

    public void eliminaPrenotazione(int id, LocalDateTime adesso) throws ElementoNonTrovatoException, CancellazioneNegataException, ArchivioException {

        //da implementare

    }
    
    public void eliminaSerieFutura(int id, LocalDateTime adesso) throws ElementoNonTrovatoException, CancellazioneNegataException, ArchivioException {

        //da implementare

    }

    public List<Prenotazione> ricercaPerAula(String codiceAula){
     
        //da implementare
        
    }

public List<Prenotazione> ricercaPerDocente(String emailDocente){
    
    //da implementare
    
}


    public List<Prenotazione> getPrenotazioniTotali() {

        //da implementare

    }
    
    public List<Prenotazione> getPrenotazioniGiornata(LocalDate data) {

        //da implementare

    }
    
    public List<Prenotazione> getPrenotazioniInProgramma(LocalDateTime adesso) {

        //da implementare

    }
    
    private void verificaConflitti(Prenotazione p) throws SovrapposizionePrenotazioneException {

        //da implementare

    }
    
    private void verificaConflittiSerie(List<Prenotazione> occorrenze) throws SovrapposizionePrenotazioneException {
    
        //da implementare
    }
    
    private List<Prenotazione> selezionaFuture(Prenotazione p, LocalDateTime adesso) {

        //da implementare

    }
    private void validaDati(String codiceAula, String emailDocente, TipoAttivita tipo, String nome, LocalDate data, LocalTime oraInizio, LocalTime oraFine, LocalDateTime adesso) throws DatiNonValidiException{
        //da implementare
    }

}
