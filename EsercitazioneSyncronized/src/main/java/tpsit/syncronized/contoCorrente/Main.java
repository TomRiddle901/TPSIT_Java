package tpsit.syncronized.contoCorrente;

/**
 * Classe di avvio del progetto <br>
 * @see <a href="/Giocanumeri/Readme.md">Readme.md</a> per la documentazione del progetto
 * @author TomRiddle901
 * @version 2.0.3
 */
public class Main {
    static void main(){
        // Oggetti conto corrente
        ContoCorrente contoCorrente1 = new ContoCorrente(2000, 1);
        ContoCorrente contoCorrente2 = new ContoCorrente(2000, 2);

        // Monitor GestoreFile dei conto corrente
        GestoreFile gestoreFile1 = new GestoreFile(contoCorrente1);
        GestoreFile gestoreFile2 = new GestoreFile(contoCorrente2);

        // Correntisti collegati al conto corrente 1
        Correntista correntista1 = new Correntista("Mario", "Rossi", contoCorrente1, gestoreFile1);
        Correntista correntista2 = new Correntista("Rossi", "Mario", contoCorrente1, gestoreFile1);
        Correntista correntista3 = new Correntista("Prova", "Correntista", contoCorrente1, gestoreFile1);

        // Correntisti associati al conto corrente 2
        Correntista correntista4 = new Correntista("Correntista", "Prova", contoCorrente2, gestoreFile2);
        Correntista correntista5 = new Correntista("Secondo", "Conto", contoCorrente2, gestoreFile2);

        // Thread dei correntisti
        Thread corr1 = new Thread(correntista1);
        Thread corr2 = new Thread(correntista2);
        Thread corr3 = new Thread(correntista3);
        Thread corr4 = new Thread(correntista4);
        Thread corr5 = new Thread(correntista5);

        // Avvia i thread dei correntisti
        corr1.start();
        corr2.start();
        corr3.start();
        corr4.start();
        corr5.start();
    }
}
