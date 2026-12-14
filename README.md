# UniBook

Applicazione desktop per la prenotazione delle aule universitarie.
Progetto del corso di Ingegneria del Software, C.d.L. Ingegneria Informatica, A.A. 2026/27, 
Università degli Studi di Salerno (gruppo 20).

## Funzionalità

- Accesso dell'operatore con credenziali (massimo 3 tentativi)
- Gestione di docenti e aule: inserimento, modifica, eliminazione, ricerca
- Prenotazioni singole e in serie settimanale, con controllo delle sovrapposizioni
- Modifica ed eliminazione di una singola prenotazione o di tutte le occorrenze future di una serie
- Ricerca delle aule libere in una data e fascia oraria
- Salvataggio dei dati su file
- Riepilogo delle attività nella homepage

## Tecnologie

- Java 8 e JavaFX (interfaccia in FXML)
- Maven
- JUnit per i test
- Doxygen per la documentazione del codice

## Avvio e test

Serve un JDK 8 con JavaFX incluso (ad esempio Oracle JDK 1.8) e Maven 3.

- Test: `mvn test`
- Avvio: `mvn compile exec:java` 
- Credenziali di prova: `operatore@unibook.it` / `password123` (file `credenziali.txt`)

## Architettura

Il sistema adotta un'architettura a livelli con interfaccia grafica 
basata sul pattern MVC (Model-View-Controller).

Il codice è organizzato in package, tutti contenuti all'interno di it.unibook.app, 
che separano le responsabilità dell'interfaccia utente, della logica applicativa, 
delle entità e della gestione dei dati.

## Autori

Gruppo 20: Bossone Agata, Coppola Andrea, Cucciniello Chiara.
