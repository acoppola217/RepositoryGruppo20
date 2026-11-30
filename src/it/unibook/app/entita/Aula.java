/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unibook.app.entita;

import java.io.Serializable;

public class Aula implements Serializable {
    
    private final String id;
    private String nome;
    private String edificio;
    private int piano;
    private int capienza;
    private boolean eliminato;

    public Aula(String id, String nome, String edificio, int piano, int capienza){}

    public String getId(){}

    public String getNome(){}

    public String getEdificio(){}

    public int getPiano(){}

    public int getCapienza(){}
    
    public boolean isEliminato(){}

    public void setNome(String nome){}

    public void setEdificio(String edificio){}

    public void setPiano(int piano){}

    public void setCapienza(int capienza){}
    
    public void setEliminato(boolean eliminato){}

    @Override
    public boolean equals(Object obj){}

    @Override
    public int hashCode(){}

    @Override
    public String toString(){}
}
