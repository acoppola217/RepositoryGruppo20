/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unibook.app.entita;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.time.LocalTime;

/**
 *
 * @author acer
 */
public class Prenotazione implements Serializable, Comparable<Prenotazione> {
  private final int id;
  private int idSerie;
  private Aula aula;
  private Docente docente;
  private TipoAttivita tipo;
  private String nome;
  private LocalDate data;
  private LocalDate dataTermineSerie;
  private LocalTime oraInizio;
  private LocalTime oraFine;
  
  
  public Prenotazione(int id, int idSerie, Aula aula, Docente docente, TipoAttivita tipo, String nome, LocalDate data, LocalTime oraInizio, LocalTime oraFine, LocalDate dataTermineSerie){}
  
  public int getId(){}
  
  public int getIdSerie(){}
  
  public Aula getAula(){}
  
  public Docente getDocente(){}
  
  public TipoAttivita getTipo(){}
  
  public String getNome(){}
  
  public LocalDate getData(){}
  
  public LocalDate getDataTermineSerie(){}
  
  public LocalTime getOraInizio(){}
  
  public LocalTime getOraFine(){}
  
  public void setAula(Aula aula){}
  
  public void setDocente(Docente docente){}
  
  public void setTipo(TipoAttivita tipo){}
  
  public void setNome(String nome){}
  
  public void setData(LocalDate data){}
  
  public void setOraInizio(LocalTime oraInizio){}
  
  public void setOraFine(LocalTime oraFine){}
  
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
