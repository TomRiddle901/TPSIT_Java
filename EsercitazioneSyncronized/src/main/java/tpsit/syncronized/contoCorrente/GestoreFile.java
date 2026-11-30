package tpsit.syncronized.contoCorrente;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Classe per salvare i movimenti effettuati dai correntisti
 * @author TomRiddle901
 * @version 0.1.0
 */
public class GestoreFile {
    private ContoCorrente contoCorrente;

    /**
     * Costruttore della classe per salvare i movimenti
     * @param contoCorrente Puntatore al conto corrente
     */
    public GestoreFile(ContoCorrente contoCorrente){
        this.contoCorrente = contoCorrente;
    }

    public synchronized void salvaMovimenti(){
        BufferedWriter bufferedWriter = null;
        String nomeFile = "Operazioni per il conto " + contoCorrente.getNumeroConto();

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
                System.err.println("Errore nella chiusura del BufferedWriter");
                System.err.println("L'oggetto potrebbe essere inizializzato a null");
                nullPointerEx.printStackTrace();
            }
        }
    }
}
