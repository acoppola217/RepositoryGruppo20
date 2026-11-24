/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unibook.app.gestori;

import it.unibook.app.eccezioni.AutenticazioneException;
import it.unibook.app.eccezioni.MaxTentativiSuperatiException;

import it.unibook.app.entita.Credenziali;
/**
 *
 * @author chicc
 */
public class GestoreAutenticazione {
    
    private static final int MAX_TENTATIVI = 3;
    
    private final Credenziali credenziali;
    private int tentativiErrati;
    private boolean autenticato;
    
    public GestoreAutenticazione(Credenziali c) {
        
        //da implementare
        
    }
    
    public void autentica(String nomeUtente, String password) throws AutenticazioneException, MaxTentativiSuperatiException {
        
        //da implementare
        
    }
    
    public void logout() {
        
        //da implementare
        
    }
    
    public boolean isAutenticato() {
        
        //da implementare
        
    }
    
    public int getTentativiResidui() {
        
        //da implementare
        
    }
    
}
