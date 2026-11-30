# Gestione Concorrente di un Conto Corrente (Monitor in Java)

**Package:** `tpsit.syncronized.contoCorrente` <br>
**Versione:** 2.0.1 <br>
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

---

## Esecuzione dell'applicazione

All'avvio del `Main`, i due thread (`Mario Rossi` e `Rossi Mario`) eseguono 5 operazioni casuali ciascuno sul conto condiviso. Grazie al monitor, ogni transazione viene completata interamente prima che l'altro thread possa leggere o modificare il saldo.

### Output di esempio

```text
Correntista Rossi Mario
Esecuzione di 5 operazioni random...
Correntista Mario Rossi
Esecuzione di 5 operazioni random...
Operazione effettuata con successo.
Importo depositato: €174.7
Saldo attuale: €2174.7
Movimenti effettuati:
2026-11-29 Deposito: €174.7
Saldo attuale: €2174.7
Operazione effettuata con successo.
Importo prelevato: €445.5
Saldo attuale: €1729.1999999999998
Operazione effettuata con successo.
Importo prelevato: €358.52
Saldo attuale: €1370.6799999999998
Movimenti effettuati:
2026-11-29 Deposito: €174.7
2026-11-29 Prelievo: €445.5
2026-11-29 Prelievo: €358.52
Saldo attuale: €1370.6799999999998
Movimenti effettuati:
2026-11-29 Deposito: €174.7
2026-11-29 Prelievo: €445.5
2026-11-29 Prelievo: €358.52
Saldo attuale: €1370.6799999999998
Operazione effettuata con successo.
Importo prelevato: €367.15
Saldo attuale: €1003.5299999999999
Operazione effettuata con successo.
Importo depositato: €2.86
Saldo attuale: €1006.3899999999999
Movimenti effettuati:
2026-11-29 Deposito: €174.7
2026-11-29 Prelievo: €445.5
2026-11-29 Prelievo: €358.52
2026-11-29 Prelievo: €367.15
2026-11-29 Deposito: €2.86
Saldo attuale: €1006.3899999999999
Movimenti effettuati:
2026-11-29 Deposito: €174.7
2026-11-29 Prelievo: €445.5
2026-11-29 Prelievo: €358.52
2026-11-29 Prelievo: €367.15
2026-11-29 Deposito: €2.86
Saldo attuale: €1006.3899999999999
```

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

---

## ToDo
- Classe Monitor per il salvataggio su file dello storico dei movimenti in un file al momento della richiesta stampaMovimenti();