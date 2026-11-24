/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unibook.app.eccezioni;

/**
 *
 * @author chicc
 */
public class AutenticazioneException extends UniBookException{

    /**
     * Creates a new instance of <code>AutenticazioneException</code> without
     * detail message.
     */
    public AutenticazioneException() {
    }

    /**
     * Constructs an instance of <code>AutenticazioneException</code> with the
     * specified detail message.
     *
     * @param msg the detail message.
     */
    public AutenticazioneException(String msg) {
        super(msg);
    }
}
