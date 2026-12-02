package tpsit.syncronized.contoCorrente.semaforoSynchronized;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Classe per salvare i movimenti effettuati dai correntisti
 * @see #salvaMovimenti(ContoCorrente) salvaMovimenti() per vedere come si salvano i movimenti
 * @author TomRiddle901
 * @version 0.3.8
 */
public class GestoreFile {
    private boolean semaforo;

    /**
     * Costruttore della classe per salvare i movimenti
     */
    public GestoreFile(){
        this.semaforo = true;
    }

    /**
     * Salva i movimenti su un file <br>
     * Nome del file: <code>Operazioni per il conto + numeroConto + .txt</code>
     * @param contoCorrente Puntatore alla classe ContoCorrente data dal Correntista
     * @see Correntista Correntista per info sul correntista
     */
    public synchronized void salvaMovimenti(ContoCorrente contoCorrente){
        while (!semaforo){
            try{
                wait();
            }catch (InterruptedException interruptedEx){
                System.err.println("Errore: impossibile mettere in attesa i thread");
                interruptedEx.printStackTrace();
            }
        }

        semaforo = false;

        BufferedWriter bufferedWriter;
        String nomeFile = "Operazioni per il conto " + contoCorrente.getNumeroConto() + ".txt";

        File file = new File("EsercitazioneSyncronized/" + nomeFile);

        try{
            bufferedWriter = new BufferedWriter(new FileWriter(file, true));

            bufferedWriter.write(contoCorrente.getMovimenti());
            bufferedWriter.flush();
        }catch (IOException ioException){
            System.err.println("Errore di comunicazione della RAM con il disco");
            ioException.printStackTrace();
        }

        semaforo = true;
        notifyAll();
    }
}