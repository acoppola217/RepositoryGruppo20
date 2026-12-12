/**
 * @file GestoreDati.java
 *
 * @brief Classe che gestisce la lettura e la scrittura dei dati su file.
 *
 * @author gruppo20
 * @date 07 Dicembre 2026
 * @version 1.0
 */

package it.unibook.app.archivio;

import it.unibook.app.eccezioni.ArchivioException;
import it.unibook.app.eccezioni.CredenzialiFileException;
import it.unibook.app.entita.Credenziali;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

/**
 * @brief Gestisce la persistenza dei dati dell'applicazione.
 *
 * Carica l'Archivio dal file di archivio all'avvio e lo salva sullo stesso file
 * dopo ogni operazione che lo modifica. 
 * Legge inoltre le credenziali dell'operatore
 * dal file di configurazione predisposto dal personale tecnico.
 *
 * @invariant fileDati e fileCredenziali non sono null.
 * @invariant Dopo un caricamento riuscito, archivio non è null.
 */
public class GestoreDati {
    
    private File fileDati;       ///< File in cui viene salvato l'archivio.
    private File fileCredenziali;        ///< File con l'e-mail e la password dell'operatore.
    private Archivio archivio;           ///< Archivio con i dati in memoria; null finché non viene caricato.
    
    
    /**
     * @brief Crea un gestore dei dati associato ai file indicati.
     *
     * Il costruttore non legge i file: l'archivio va caricato con caricaArchivio().
     *
     * @param[in] fileDati Il file dell'archivio.
     * @param[in] fileCredenziali Il file delle credenziali.
     *
     * @pre fileDati e fileCredenziali non sono null.
     * @post L'archivio non è ancora caricato.
     */
    public GestoreDati(File fileDati, File fileCredenziali){
    
        this.fileDati = fileDati;
        this.fileCredenziali = fileCredenziali;  
        
    }
    
    /**
     * @brief Fornisce l'accesso ai dati caricati in memoria.
     *
     * Non viene creata una copia: chi modifica l'archivio ottenuto
     * modifica direttamente i dati gestiti da questa classe.
     * Le modifiche vengono scritte sul file solo dopo una chiamata a salvaArchivio().
     *
     * @pre caricaArchivio() è stato eseguito con successo.
     * @return L'archivio in memoria.
     */
    public Archivio getArchivio(){
    
        return archivio;
    
    }
    
    /**
     * @brief Carica l'archivio dal file dei dati.
     *
     * Va chiamato una sola volta, all'avvio dell'applicazione.
     *
     * @post Se il file esiste ed è leggibile, l'archivio contiene i dati letti dal file.
     * @post Se il file non esiste, viene creato un archivio vuoto e salvato su un nuovo file.
     * @post Se il file esiste ma non è leggibile, viene segnalato un errore e il file non viene sovrascritto.
     * 
     * @throws ArchivioException Se il file dei dati esiste ma non è leggibile,
     *         oppure se non esiste e non è possibile creare il nuovo file.
     */
    public void caricaArchivio() throws ArchivioException{
    
        if (!fileDati.exists()) {
            
            archivio = new Archivio();
            try {
                
                salvaArchivio();
                return;
                
            } catch (ArchivioException ex) {
                
                archivio = null;
                throw ex;
                
            }
                        
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(new BufferedInputStream(new FileInputStream(fileDati)))) {
            
            archivio = (Archivio) ois.readObject();
            
        } catch (IOException | ClassNotFoundException ex) {
            
            throw new ArchivioException("Impossibile leggere il file dei dati: " + fileDati);
            
        }
    
    }
    
    /**
     * @brief Salva l'archivio sul file dei dati.
     *
     * Va chiamato dai gestori dopo ogni operazione che modifica l'archivio.
     *
     * @pre caricaArchivio() è stato eseguito con successo.
     * @post Se il salvataggio riesce, il file contiene lo stato attuale dell'archivio.
     * @post Se il salvataggio non viene completato, viene segnalato un errore e il file
     *       conserva l'ultimo stato salvato correttamente.
     *
     * @throws ArchivioException Se il salvataggio su file non va a buon fine.
     * 
     * @see GestorePrenotazione, GestoreDocente, GestoreAula
     */
    public void salvaArchivio() throws ArchivioException{
    
        File tmp = new File(fileDati.getPath() + ".tmp");

        try {
            
            try (ObjectOutputStream oos = new ObjectOutputStream(new BufferedOutputStream(new FileOutputStream(tmp)))) {
                
                oos.writeObject(archivio);
                
            }
            
            Files.move(tmp.toPath(), fileDati.toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            
        } catch (IOException ex) {
            
            tmp.delete();
            throw new ArchivioException("Impossibile salvare il file dei dati: " + fileDati);
            
        }
    
    }
    
    /**
     * @brief Legge le credenziali dell'operatore dal file di configurazione.
     *
     * Il file viene predisposto dal personale tecnico; l'applicazione lo legge soltanto
     * e non lo modifica mai.
     * Nel file ogni dato è scritto su una riga nella forma chiave=valore,
     * ad esempio email=operatore@unisa.it e password=...
     *
     * @return Le credenziali (e-mail e password) lette dal file.
     * @post Se il file non esiste, non è leggibile o non contiene credenziali valide, viene segnalato un errore.
     * 
     * @throws CredenzialiFileException Se il file delle credenziali non esiste, non è leggibile, non contiene e-mail e password oppure l'e-mail non ha un formato valido.
     * @see GestoreAutenticazione
     */
    public Credenziali leggiCredenziali() throws CredenzialiFileException{
        
        String email = null;
        String password = null;

        try (BufferedReader reader = new BufferedReader(new FileReader(fileCredenziali))) {
            
            String line;

            while ((line = reader.readLine()) != null) {
                
                String[] campi = line.split("=", 2);   

                if (campi.length == 2) {
                    
                    if (campi[0].trim().equals("email")) {
                        
                        email = campi[1].trim();
                        
                    } else if (campi[0].trim().equals("password")) {
                        
                        password = campi[1].trim();
                        
                    }
                    
                }
                
            }
            
        } catch (IOException ex) {
            
            throw new CredenzialiFileException("Impossibile leggere il file delle credenziali: " + fileCredenziali);
            
        }

        if (email == null || email.isEmpty() || password == null || password.isEmpty()) {
            
            throw new CredenzialiFileException("E-mail o password mancanti nel file: " + fileCredenziali);
        
        }

        if (!email.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+")) {
            throw new CredenzialiFileException("L'e-mail nel file delle credenziali non è valida: " + fileCredenziali);
        }
        
        return new Credenziali(email, password);
        
    }
    
}