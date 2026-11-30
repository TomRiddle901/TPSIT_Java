# Gestione Concorrente di un Conto Corrente (Monitor in Java)

**Package:** `tpsit.syncronized.contoCorrente` <br>
**Versione:** 2.1.0 <br>
**Corso:** TPSIT <br>
**Argomento:** Programmazione concorrente, Thread e sincronizzazione tramite Monitor (`synchronized`)

---

## Obiettivo del progetto

L'obiettivo dell'applicazione è verificare l'utilizzo della classe Monitor in `Java` per gestire l'accesso concorrente a risorse condivise, garantendo la mutua esclusione senza ricorrere ai semafori.

Il programma gestisce due conti correnti cointestati su cui operano contemporaneamente 5 `Thread` (3 correntisti sul primo conto e 2 sul secondo), eseguendo operazioni casuali di prelievo, deposito e controllo del saldo, oltre al salvataggio dello storico dei movimenti su file.

L'uso della parola chiave `synchronized` sui metodi delle classi `ContoCorrente` e `GestoreFile` garantisce la mutua esclusione, evitando race condition, incongruenze nei saldi finali e conflitti durante la scrittura su disco.

---

## Struttura del progetto

Il progetto è situato nel package `tpsit.syncronized.contoCorrente` ed è composto da 4 classi principali:

* **[`ContoCorrente.java`](/src/main/java/tpsit/syncronized/contoCorrente/ContoCorrente.java) (Classe Monitor):** Rappresenta la risorsa condivisa. Contiene il `numeroConto`, il `saldo`, lo storico dei movimenti (`ArrayList<String>`) e i metodi `synchronized` (`operazioneRandom`, `preleva`, `deposita`, `controllaSaldo`, `getMovimenti`) che regolano l'accesso esclusivo ai dati da parte di un singolo Thread alla volta
* **[`GestoreFile.java`](src/main/java/tpsit/syncronized/contoCorrente/GestoreFile.java)(Classe Monitor I/O):** Gestisce la persistenza dei dati su disco tramite `BufferedWriter` e `FileWriter` in modalità *append*. Il metodo `synchronized salvaMovimenti()` garantisce che la scrittura dello storico sul file dedicato (`Operazioni per il conto <numeroConto>.txt`) avvenga in mutua esclusione
* **[`Correntista.java`](src/main/java/tpsit/syncronized/contoCorrente/Correntista.java) (Thread / Runnable):** Implementa l'interfaccia `Runnable` e simula un utente che esegue una sequenza di 5 operazioni casuali sul proprio conto corrente condiviso, richiedendo infine il salvataggio e la stampa dei movimenti
* **[`Main.java`](/src/main/java/tpsit/syncronized/contoCorrente/Main.java):** Punto di ingresso del programma. Istanzia due oggetti `ContoCorrente` (entrambi con saldo iniziale di €2000), crea l'istanza condivisa di `GestoreFile`, associa 3 oggetti `Correntista` al primo conto e 2 al secondo, e avvia i 5 rispettivi `Thread`

---

## Esecuzione dell'applicazione

All'avvio del `Main`, i cinque thread operano in parallelo sui rispettivi conti cointestati:
* **ContoCorrente1:** `Mario Rossi`, `Rossi Mario`, e `Prova Correntista`
* **ContoCorrente2:** `Correntista Prova` e `Secondo Conto`

Ogni correntista esegue 5 operazioni casuali.

Grazie ai monitor, ogni transazione viene completata interamente prima che un altro thread possa leggere o modificare il saldo, e al termine le operazioni effettuate salvate nell'`ArrayList` vengono salvate all'interno dei rispettivi files `Operazioni per il conto <numeroConto>.txt`

### Immagini dell'esecuzione

* **Esecuzione su console:**<br>

![Esecuzione delle operazioni](images/ProgrammaInEsecuzione1.png)<br>

![Esecuzione delle operazioni](images/ProgrammaInEsecuzione2.png)

* **FIles generati:**<br>

![Files Generati](images/FilesGenerati.png)

---

## Riferimenti al corso

* **Materia:** TPSIT - UdA n.2: *Tecniche e tecnologie per la programmazione OOP: la gestione della comunicazione*
* **Concetti applicati:**
  * [Mutua esclusione in Java di MC](https://docs.google.com/document/d/1YjqIZrsJbeBopr_KD0Yu5RdrSf1bjRYdCEHYQuPKzXQ/edit?tab=t.0#heading=h.h9sulx80tfep)
  * [Comunicazione tra processi e thread - sincronizzazione - Hoepli](https://drive.google.com/file/d/1J46L2Sl58L3duq9jmapV7Yfv7gnU6xC2/view)
  * [Condivisione delle risorse tra thread - Hoepli](https://drive.google.com/file/d/1dK-NLF2ibNfgkThPbAeLFbMQI5nz8SEd/view)
  * [La gestione dell'IO di MC](https://docs.google.com/presentation/d/1Bei6c-_Sfm8CGzGrmTwrJM92d4twK1N3GqoWyllPVnQ/edit?slide=id.h60c1f24cc2f6ddfa_0_156#slide=id.h60c1f24cc2f6ddfa_0_156)
  * [La gestione delle eccezioni di MC](https://docs.google.com/presentation/u/1/d/1rjpZaWoUADPZd4KNtpbUztUiLU2FY-mjXQ4He4V7qM4/edit?usp=sharing)

---

## Documentazione esterna al corso

* [Generazione numeri casuali in Java - FreeCodeCamp](https://www.freecodecamp.org/italian/news/generatore-di-numeri-casuali-in-java-come-generare-interi-con-math-random/)
* [Gestione delle date (`LocalDate`) - Oracle Official Java Documentation](https://docs.oracle.com/javase/8/docs/api/java/time/LocalDate.html#now--)
* [Aggiungere delle nuove righe di testo su un file già esistente - StackOverflow](https://stackoverflow.com/questions/4614227/how-to-add-a-new-line-of-text-to-an-existing-file-in-java)
* [Come aggiungere le immagini su un file Readme.md - GitHub](https://github.com/adam-p/markdown-here/wiki/Markdown-Cheatsheet#images)
