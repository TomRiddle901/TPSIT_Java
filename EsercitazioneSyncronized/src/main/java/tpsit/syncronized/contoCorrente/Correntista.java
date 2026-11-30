package tpsit.syncronized.contoCorrente;

/**
 * Classe del correntista
 * @author TomRiddle901
 * @version 1.0.1
 */
public class Correntista implements Runnable{
    private String nome;
    private String cognome;
    private ContoCorrente contoCorrente;

    /**
     * Cotruttore della classe Correntista
     * @param nome Nome del corrensista
     * @param cognome Cognome del correntista
     * @param contoCorrente Puntatore al conto corrente condiviso
     */
    public Correntista(String nome, String cognome, ContoCorrente contoCorrente){
        this.nome = nome;
        this.cognome = cognome;
        this.contoCorrente = contoCorrente;
    }

    /**
     * Metodo richiamato per eseguire la classe
     */
    @Override
    public void run() {
        System.out.println("Correntista " + nome + " " + cognome);
        System.out.println("Esecuzione di 5 operazioni random...");
        for (int i = 0; i < 5; i++) {
            contoCorrente.operazioneRandom(nome + " " + cognome);
        }

        System.out.println(contoCorrente.getMovimenti());
    }
}
