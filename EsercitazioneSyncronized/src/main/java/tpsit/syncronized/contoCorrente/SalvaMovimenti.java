package tpsit.syncronized.contoCorrente;

/**
 * Classe per salvare i movimenti effettuati dai correntisti
 */
public class SalvaMovimenti {
    private ContoCorrente contoCorrente;

    /**
     * Costruttore della classe per salvare i movimenti
     * @param contoCorrente Puntatore al conto corrente
     */
    public SalvaMovimenti(ContoCorrente contoCorrente){
        this.contoCorrente = contoCorrente;
    }
}
