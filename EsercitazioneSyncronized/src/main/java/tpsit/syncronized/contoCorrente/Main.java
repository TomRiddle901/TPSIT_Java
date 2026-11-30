package tpsit.syncronized.contoCorrente;

/**
 * Classe di avvio del progetto <br>
 * @see <a href="/Giocanumeri/Readme.md">Readme.md</a> per la documentazione del progetto
 * @author TomRiddle901
 * @version 2.0.1
 */
public class Main {
    static void main(){
        ContoCorrente contoCorrente = new ContoCorrente(2000);
        Correntista correntista1 = new Correntista("Mario", "Rossi", contoCorrente);
        Correntista correntista2 = new Correntista("Rossi", "Mario", contoCorrente);

        Thread corr1 = new Thread(correntista1);
        Thread corr2 = new Thread(correntista2);

        corr1.start();
        corr2.start();
    }
}
