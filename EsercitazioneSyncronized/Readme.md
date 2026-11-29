# Gestione Concorrente di un Conto Corrente (Monitor in Java)

**Package:** `tpsit.syncronized.contoCorrente`
**Versione:** 2.0.0 <br>
**Corso:** TPSIT <br>
**Argomento:** Programmazione concorrente, Thread e sincronizzazione tramite Monitor (`synchronized`)

---

## Obiettivo del progetto

L'obiettivo dell'applicazione è verficare l'utilizzo della **classe Monitor** in **`Java`** per gestire l'accesso concorrente a una risorsa condivisa.
Due `Thread` operano contemporaneamente sullo stesso conto corrente eseguendo operazioni casuali di prelievo, deposito e cotrollo del saldo.
L'uso della parola `synchronized` sui metodi della classe `ContoCorrente` garantisce la **mutua esclusione**, evitando *race condition* e incongruenze nel saldo finale. 