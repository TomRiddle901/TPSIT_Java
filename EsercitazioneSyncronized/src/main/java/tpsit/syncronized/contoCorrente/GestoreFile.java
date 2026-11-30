package tpsit.syncronized.contoCorrente;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Classe per salvare i movimenti effettuati dai correntisti
 * @see #salvaMovimenti(ContoCorrente) salvaMovimenti() per vedere come si salvano i movimenti
 * @author TomRiddle901
 * @version 0.3.1
 */
public class GestoreFile {

    /**
     * Costruttore della classe per salvare i movimenti
     */
    public GestoreFile(){}

    /**
     * Salva i movimenti su un file <br>
     * Nome del file: <code>Operazioni per il conto + numeroConto + .txt</code>
     * @param contoCorrente Puntatore alla classe ContoCorrente data dal Correntista
     * @see Correntista Correntista per info sul correntista
     */
    public synchronized void salvaMovimenti(ContoCorrente contoCorrente){
        BufferedWriter bufferedWriter = null;
        String nomeFile = "Operazioni per il conto " + contoCorrente.getNumeroConto() + ".txt";

        File file = new File("/EsercitazioneSyncronized/" + nomeFile);

        try{
            bufferedWriter = new BufferedWriter(new FileWriter(file));

            bufferedWriter.write(contoCorrente.getMovimenti());
        }catch (IOException ioException){
            System.err.println("Errore di comunicazione della RAM con il disco");
            ioException.printStackTrace();
        }finally {
            try{
                bufferedWriter.close();
            }catch (IOException ioException){
                System.err.println("Errore nella chiusura del BufferedWriter");
                ioException.printStackTrace();
            }catch (NullPointerException nullPointerEx){
                System.err.println("Errore: il bufferedWriter non è stato inizializzato o è null");
                nullPointerEx.printStackTrace();
            }
        }
    }
}
