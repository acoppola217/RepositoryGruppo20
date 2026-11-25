/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unibook.app.entita;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.io.Serializable;

/**
 *
 * @author acer
 */
public class Prenotazione implements Serializable, Comparable<Prenotazione> {
  private final String id;
  private String idSerie;
  private Aula aula;
  private Docente docente;
  private TipoAttivita tipo;
  private String nome;
  private LocalDate dataInizio;
  private LocalDate dataFine;
  private LocalDateTime oraInizio;
  private LocalDateTime oraFine;
  
  
  public Prenotazione(String id, String idSerie, Aula aula, Docente docente, TipoAttivita tipo, String nome, LocalDate dataInizio,LocalDate dataFine, LocalDateTime oraInizio, LocalDateTime oraFine){}
  
  public String getId(){}
  
  public String getIdSerie(){}
  
  public Aula getAula(){}
  
  public Docente getDocente(){}
  
  public TipoAttivita getTipo(){}
  
  public String getNome(){}
  
  public LocalDate getDataInizio(){}
  
  public LocalDate getDataFine(){}
  
  public LocalDateTime getOraInizio(){}
  
  public LocalDateTime getOraFine(){}
  
  public void setAula(Aula aula){}
  
  public void setDocente(Docente docente){}
  
  public void setTipo(TipoAttivita tipo){}
  
  public void setNome(String nome){}
  
  public void setDataInizio(LocalDate dataInizio){}
  
  public void setDataFine(LocalDate dataFine)(){}
  
  public void setOraInizio(LocalDateTime oraInizio){}
  
  public void setOraFine(LocalDateTime oraFine){}
  
  @Override
  public boolean equals(Object obj){}
   
   @Override
   public int hashCode(){}
   
   @Override
   public String toString(){}
   
   @Override
   public int compareTo(Prenotazione p){} 
   
   public boolean appartieneSerie(Prenotazione altra){}
   
   public void staccaDallaSerie(){}
   
   public boolean siSovrappone(Prenotazione altra){}
   
   public boolean isIniziata(LocalDateTime adesso){}
   
   public boolean isConclusa(LocalDateTime adesso){}
   

}
