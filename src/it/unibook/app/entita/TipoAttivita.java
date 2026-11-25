/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unibook.app.entita;

/**
 *
 * @author chicc
 */
public enum TipoAttivita {
    LEZIONE("Lezione"),
    ESAME("Esame"),
    SEMINARIO("Seminario"),
    ALTRO("Altro");

    private final String etichetta;

    TipoAttivita(String etichetta) {
        this.etichetta = etichetta;
    }

    @Override
    public String toString() {
        return etichetta;
    }
}