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
public class SovrapposizionePrenotazioneException extends UniBookException{

    /**
     * Creates a new instance of
     * <code>SovrapposizionePrenotazioneException</code> without detail message.
     */
    public SovrapposizionePrenotazioneException() {
    }

    /**
     * Constructs an instance of
     * <code>SovrapposizionePrenotazioneException</code> with the specified
     * detail message.
     *
     * @param msg the detail message.
     */
    public SovrapposizionePrenotazioneException(String msg) {
        super(msg);
    }
}
