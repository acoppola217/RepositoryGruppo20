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
  
  
  public Prenotazione(String id, String idSerie, Aula aula, Docente docente, TipoAttivita tipo, String nome, LocalDate dataInizio, LocalDateTime oraInizio, LocalDate dataFine, LocalDateTime oraFine){
      this.id=id;
      this.idSerie=idSerie;
      this.aula=aula;
      this.docente=docente;
      this.tipo=tipo;
      this.nome=nome;
      this.dataInizio=dataInizio;
      this.oraInizio=oraInizio;
      this.dataFine=dataFine;
      this.oraFine=oraFine;
  }
  
  public String getId(){ return null; }
  
  public String getIdSerie(){ return null; }
  
  public Aula getAula(){ return null; }
  
  public Docente getDocente(){ return null; }
  
  public TipoAttivita getTipo(){ return null; }
  
  public String getNome(){ return null; }
  
  public LocalDate getData(){ return null; }
  
  public LocalDateTime getOraInizio(){ return null; }
  
  public LocalDateTime getOraFine(){ return null; }
  
  public void setAula(Aula aula){}
  
  public void setDocente(Docente docente){}
  
  public void setTipo(TipoAttivita tipo){}
  
  public void setNome(String nome){}
  
  public void setData(LocalDate data){}
  
  public void setOraInizio(LocalDateTime oraInizio){}
  
  public void setOraFine(LocalDateTime oraFine){}
  
  @Override
  public boolean equals(Object obj){ return false; }
   
   @Override
   public int hashCode(){ return 0; }
   
   @Override
   public String toString(){ return null; }
   
   @Override
   public int compareTo(Prenotazione p){ return 0; } 
   
   public boolean appartieneSerie(Prenotazione altra){ return false; }
   
   public void staccaDallaSerie(){}
   
   public boolean siSovrappone(Prenotazione altra){ return false; }
   
   public boolean isIniziata(LocalDateTime adesso){ return false; }
   
   public boolean isConclusa(LocalDateTime adesso){ return false; }
   

}
