/**
 * @file GestoreDatiStub.java
 * @brief Test stub di GestoreDati usato negli unit test dei gestori.
 *
 * @author gruppo20
 * @date 10 Dicembre 2026
 * @version 1.0
 */
package it.unibook.app.archivio;

import it.unibook.app.eccezioni.ArchivioException;
import it.unibook.app.entita.Credenziali;
import java.io.File;

/**
 * @brief Sostituisce GestoreDati durante i test, senza leggere né scrivere file.
 *
 * Tiene un Archivio in memoria e simula il salvataggio. Con setSalvataggioFallito(true)
 * il salvataggio lancia ArchivioException, così si può verificare il ripristino
 * dei dati nei gestori (NF3).
 */
public class GestoreDatiStub extends GestoreDati {

    private final Archivio archivio = new Archivio();   ///< Archivio in memoria usato dai test.
    private boolean salvataggioFallito = false;          ///< true se i salvataggi devono fallire.

    /**
     * @brief Crea lo stub con un archivio vuoto; i file indicati non vengono mai usati.
     */
    public GestoreDatiStub() {
        super(new File("stub-archivio.dat"), new File("stub-credenziali.txt"));
    }

    /**
     * @brief Restituisce l'archivio in memoria dello stub.
     * @return L'archivio usato dai test.
     */
    @Override
    public Archivio getArchivio() {
        return archivio;
    }

    /**
     * @brief Simula il salvataggio su file.
     * @throws ArchivioException Se è stato richiesto di simulare un errore di salvataggio.
     */
    @Override
    public void salvaArchivio() throws ArchivioException {
        if (salvataggioFallito) {
            throw new ArchivioException("Salvataggio simulato non riuscito");
        }
    }

    /**
     * @brief Restituisce credenziali fisse, senza leggere il file.
     * @return Le credenziali di prova.
     */
    @Override
    public Credenziali leggiCredenziali() {
        return new Credenziali("operatore@unisa.it", "password");
    }

    /**
     * @brief Imposta se i salvataggi successivi devono fallire.
     * @param[in] fallito true per simulare un errore di salvataggio.
     */
    public void setSalvataggioFallito(boolean fallito) {
        this.salvataggioFallito = fallito;
    }
}