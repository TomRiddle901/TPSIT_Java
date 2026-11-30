package tpsit.syncronized.contoCorrente;

import java.util.ArrayList;
import java.util.Random;
import java.time.LocalDate;

/**
 * Classe del ContoCorrente condiviso
 * @author TomRiddle901
 * @version 1.0.2
 */
public class ContoCorrente {
    private int numeroConto;
    private double saldo;
    private String[] operazioni = {"preleva", "deposita", "controlla"};
    ArrayList<String> movimenti = new ArrayList<>();
    LocalDate dataAttuale = LocalDate.now();

    /**
     * Costruttore del ContoCorrente condiviso
     * @param saldo Saldo del conto corrente
     * @param numeroConto Numero del conto corrente
     */
    public ContoCorrente(double saldo, int numeroConto){
        this.saldo = saldo;
        this.numeroConto = numeroConto;
    }

    /**
     * Getter per il numero del conto corrente
     */
    public int getNumeroConto(){
        return numeroConto;
    }

    /**
     * Esegue un operazione random
     */
    public synchronized void operazioneRandom(){
        Random numeroRandom = new Random();
        Random importoOperazioneRandom = new Random();
        int indiceCasuale = numeroRandom.nextInt(operazioni.length);
        double importoRandom = importoOperazioneRandom.nextDouble(0, 500);
        double importoRandomSemplificato = (double) Math.round(importoRandom * 100.0) / 100; // Toglie tutti i decimali e ne lascia 2 es: 0.99

        switch (operazioni[indiceCasuale]){
            case "preleva":
                preleva(importoRandomSemplificato);
                break;
            case "deposita":
                deposita(importoRandomSemplificato);
                break;
            case "controlla":
                controllaSaldo();
                break;
            default:
                System.err.println("Errore: Operazione non valida");
                break;
        }
    }

    /**
     * Preleva un importo dal saldo
     * @param importo Importo da prelevare dal saldo
     */
    public synchronized void preleva(double importo){
        if (saldo <= 0 || importo < 0){
            System.out.println("Impossibile prelevare.");
            System.out.println("Il tuo saldo attuale è: €" + saldo);
        }else {
            saldo -= importo;
            movimenti.add(dataAttuale + " Prelievo: €" + importo);
            System.out.println("Operazione effettuata con successo.");
            System.out.println("Importo prelevato: €" + importo);
            System.out.println("Saldo attuale: €" + saldo);
        }
    }

    /**
     * Deposita l'importo desiderato nel saldo
     * @param importo Importo da versare
     */
    public synchronized void deposita(double importo) {
        if (importo < 0){
            System.err.println("Importo inserito non corretto.");
            System.out.println("L'importo deve essere >0");
        }else{
            saldo += importo;
            movimenti.add(dataAttuale + " Deposito: €" + importo);
            System.out.println("Operazione effettuata con successo.");
            System.out.println("Importo depositato: €" + importo);
            System.out.println("Saldo attuale: €" + saldo);
        }
    }

    /**
     * Controlla il saldo corrente
     */
    public synchronized void controllaSaldo(){
        System.out.println("Saldo attuale: €" + saldo);
    }

    /**
     * Stampa i movimenti effettuati
     */
    public synchronized void visualizzaMovimenti(){
        System.out.println("Movimenti effettuati:");
        for (int i = 0; i < movimenti.size(); i++){
            System.out.println(movimenti.get(i));
        }
    }
}
