package tpsit.syncronized.contoCorrente;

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

    }
}
