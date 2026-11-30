/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unibook.app.entita;
import java.io.Serializable;

/**
 *
 * @author acer
 */
public class Docente implements Serializable, Comparable<Docente>{
    private final String email;
    private String  nome;
    private String cognome;
    private boolean eliminato;
    
    public Docente(String email, String nome, String cognome){}
    
    public String getEmail(){}
    
    public String getNome(){}
    
    public String getCognome(){}
    
    public boolean isEliminato(){}
    
    public void setNome(String nome){}
    
    public void setCognome(String cognome){}
    
    public void setEliminato(boolean eliminato){}
    
    @Override
    public boolean equals(Object obj){}
    
    @Override
    public int hashCode(){}
    
    @Override
    public int compareTo(Docente d){}
    
    @Override
    public String toString(){}
    
}
