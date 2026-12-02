package tpsit.syncronized.contoCorrente.semaforoSynchronized;

/**
 * Classe del correntista
 * @author TomRiddle901
 * @version 1.0.3
 */
public class Correntista implements Runnable{
    private String nome;
    private String cognome;
    private ContoCorrente contoCorrente;
    private GestoreFile gestoreFile;

    /**
     * Cotruttore della classe Correntista
     * @param nome Nome del corrensista
     * @param cognome Cognome del correntista
     * @param contoCorrente Puntatore al conto corrente condiviso
     * @param gestoreFile Puntatore al gestore del file condiviso
     */
    public Correntista(String nome, String cognome, ContoCorrente contoCorrente, GestoreFile gestoreFile){
        this.nome = nome;
        this.cognome = cognome;
        this.contoCorrente = contoCorrente;
        this.gestoreFile = gestoreFile;
    }

    /**
     * Metodo richiamato per eseguire la classe e stampa i movimenti salvandoli su un file di stesto
     * @see ContoCorrente ContoCorrente per vedere le operazioni random
     * @see GestoreFile GestoreFile per vedere il salvataggio dei movimenti
     */
    @Override
    public void run() {
        System.out.println("Correntista " + nome + " " + cognome);
        System.out.println("Esecuzione di 5 operazioni random...");
        for (int i = 0; i < 5; i++) {
            contoCorrente.operazioneRandom(nome + " " + cognome);
        }

        // Salvataggio dei movimenti su file
        gestoreFile.salvaMovimenti(contoCorrente);

        // Stampa dei movimenti effettuati
        System.out.println(contoCorrente.getMovimenti());
    }
}