# Gestione Concorrente di un Conto Corrente (Monitor in Java)

**Package:** `tpsit.syncronized.contoCorrente`
**Versione:** 2.0.0 <br>
**Corso:** TPSIT <br>
**Argomento:** Programmazione concorrente, Thread e sincronizzazione tramite Monitor (`synchronized`)

---

## Obiettivo del progetto

L'obiettivo dell'applicazione è verficare l'utilizzo della **classe Monitor** in **`Java`** per gestire l'accesso concorrente a una risorsa condivisa.<br>
Due `Thread` operano contemporaneamente sullo stesso conto corrente eseguendo operazioni casuali di prelievo, deposito e cotrollo del saldo.<br>
L'uso della parola `synchronized` sui metodi della classe `ContoCorrente` garantisce la **mutua esclusione**, evitando *race condition* e incongruenze nel saldo finale. 

---

## Struttura del progetto

Il progetto è situato nel package `tpsit.syncronized.contoCorrente` ed è composto da 3 classi principali:

* **[`ContoCorrente.java`](/src/main/java/tpsit/syncronized/contoCorrente/ContoCorrente.java) (Classe Monitor):** Rappresenta la risorsa condivisa. Contiene il `saldo`, lo storico dei movimenti e i metodi `synchronized` che regolano l'accesso esclusivo ai dati da parte di un singolo `Thread` alla volta
* **[`Correntista.java`](src/main/java/tpsit/syncronized/contoCorrente/Correntista.java) (Thread / Runnable):** Implementa l'interfaccia `Runnable` e simula un utente che esegue una sequenza di 5 operazioni casuali sul conto corrente condiviso
* **[`Main.java`](/src/main/java/tpsit/syncronized/contoCorrente/Main.java):** Punto di ingresso del programma, instanzia un oggetto unico `ContoCorrente`con saldoiniziale a €2000, crea 2 oggetti `Correntsta` associati allo stesso conto corrente e avvia i rispettivi `Thread`

