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
public class CancellazioneNegataException extends UniBookException{

    /**
     * Creates a new instance of <code>CancellazioneNegataException</code>
     * without detail message.
     */
    public CancellazioneNegataException() {
    }

    /**
     * Constructs an instance of <code>CancellazioneNegataException</code> with
     * the specified detail message.
     *
     * @param msg the detail message.
     */
    public CancellazioneNegataException(String msg) {
        super(msg);
    }
}
