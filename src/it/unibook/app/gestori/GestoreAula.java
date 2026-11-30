/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unibook.app.gestori;

import it.unibook.app.archivio.GestoreDati;
import it.unibook.app.entita.Aula;
import it.unibook.app.entita.Prenotazione;
import it.unibook.app.eccezioni.*;
    
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import java.util.List;
import java.util.ArrayList;

/**
 *
 * @author chicc
 */
public class GestoreAula {
    
    private GestoreDati gestoreDati;

    public GestoreAula(GestoreDati gestoreDati) {

        //da implementare

    }

    public void inserisciAula(String codice, String nome, String edificio, int piano, int capienza) throws DatiNonValidiException, ElementoDuplicatoException, ArchivioException {

        //da implementare

    }

    public void modificaAula(String codice, String nome, String edificio, int piano, int capienza) throws DatiNonValidiException, ElementoNonTrovatoException, ArchivioException {

        //da implementare

    }

    public void eliminaAula(String codice, LocalDateTime adesso) throws ElementoNonTrovatoException, CancellazioneNegataException, ArchivioException {

        //da implementare

    }

    public List<Aula> ricercaAula(String testo) {

        //da implementare

    }

    public List<Aula> ricercaAuleDisponibili(LocalDate data, LocalTime oraInizio, LocalTime oraFine)  throws DatiNonValidiException {

        //da implementare

    }

    public List<Aula> getAuleTotali() {

        //da implementare

    }
    
    public List<Aula> getAuleLibereGiornata(LocalDate data){
        
        //da implementare 
        
    }

}
