package tpsit.syncronized.contoCorrente.semaforoSynchronized;

import java.util.ArrayList;
import java.util.Random;
import java.time.LocalDate;

/**
 * Classe del ContoCorrente condiviso
 * @see #operazioneRandom(String) operazioneRandom() per il funzionamento delle operazioni random
 * @see #controllaSaldo() controllaSaldo per il funzionamento del controllo del saldo
 * @see #preleva(double, String) preleva() per vedere come si preleva
 * @see #deposita deposita() per vedere come si deposita
 * @see #getMovimenti() getMovimenti() per vedere i movimenti
 * @author TomRiddle901
 * @version 1.0.5
 */
public class ContoCorrente {
    private int numeroConto;
    private double saldo;
    private boolean semaforo; // true se la risorsa condivisa è libera, false se è occupata
    private String[] operazioni = {"preleva", "deposita", "controlla"};
    private ArrayList<String> movimenti = new ArrayList<>();
    private LocalDate dataAttuale = LocalDate.now();

    /**
     * Costruttore del ContoCorrente condiviso
     * @param saldo Saldo del conto corrente
     * @param numeroConto Numero del conto corrente
     */
    public ContoCorrente(double saldo, int numeroConto){
        this.saldo = saldo;
        this.numeroConto = numeroConto;
        this.semaforo = true;
    }

    /**
     * Getter per il numero del conto corrente
     */
    public synchronized int getNumeroConto(){
        return numeroConto;
    }

    /**
     * Esegue un operazione random
     * @param nomeCorrentista Nome del correntista che effettua le operazioni random
     */
    public synchronized void operazioneRandom(String nomeCorrentista){
        Random numeroRandom = new Random();
        Random importoOperazioneRandom = new Random();
        int indiceCasuale = numeroRandom.nextInt(operazioni.length);
        double importoRandom = importoOperazioneRandom.nextDouble(0, 500);
        double importoRandomSemplificato = (double) Math.round(importoRandom * 100.0) / 100; // Toglie tutti i decimali e ne lascia 2 es: 0.99

        switch (operazioni[indiceCasuale]){
            case "preleva":
                preleva(importoRandomSemplificato, nomeCorrentista);
                break;
            case "deposita":
                deposita(importoRandomSemplificato, nomeCorrentista);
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
     * @param nomeCorrentista Nome del correntista che effettua l'operazione
     */
    public synchronized void preleva(double importo, String nomeCorrentista){
        while (!semaforo){
            try{
                wait();
            }catch (InterruptedException interruptedEx){
                System.err.println("Errore: impossibile mettere in attesa i thread");
                interruptedEx.printStackTrace();
            }
        }

        semaforo = false;

        if (saldo <= 0 || importo < 0){
            System.out.println("Impossibile prelevare.");
            System.out.println("Il tuo saldo attuale è: €" + saldo);
        }else {
            saldo -= importo;
            movimenti.add(dataAttuale + " " + nomeCorrentista + " Prelievo: €" + importo);
            System.out.println("Operazione effettuata con successo.");
            System.out.println("Importo prelevato: €" + importo);
            System.out.println("Saldo attuale: €" + saldo);
        }

        semaforo = true;
        notifyAll();
    }

    /**
     * Deposita l'importo desiderato nel saldo
     * @param importo Importo da versare
     * @param nomeCorrentista Nome del correntista che effettua l'operazione
     */
    public synchronized void deposita(double importo, String nomeCorrentista){
        while (!semaforo){
            try{
                wait();
            }catch (InterruptedException interruptedEx){
                System.err.println("Errore: impossibile mettere in attesa i thread");
                interruptedEx.printStackTrace();
            }
        }

        semaforo = false;

        if (importo < 0){
            System.err.println("Importo inserito non corretto.");
            System.out.println("L'importo deve essere >0");
        }else{
            saldo += importo;
            movimenti.add(dataAttuale + " " + nomeCorrentista + " Deposito: €" + importo);
            System.out.println("Operazione effettuata con successo.");
            System.out.println("Importo depositato: €" + importo);
            System.out.println("Saldo attuale: €" + saldo);
        }

        semaforo = true;
        notifyAll();
    }

    /**
     * Controlla il saldo corrente
     */
    public synchronized void controllaSaldo(){
        while (!semaforo){
            try{
                wait();
            }catch (InterruptedException interruptedEx){
                System.err.println("Errore: impossibile mettere in attesa i thread");
                interruptedEx.printStackTrace();
            }
        }

        semaforo = false;

        System.out.println("Saldo attuale: €" + saldo);

        semaforo = true;
        notifyAll();
    }

    /**
     * Restituisce i movimenti efettuati come lista
     * @return String Elenco dei movimenti
     */
    public synchronized String getMovimenti(){
        while (!semaforo){
            try{
                wait();
            }catch (InterruptedException interruptedEx){
                System.err.println("Errore: impossibile mettere in attesa i thread");
                interruptedEx.printStackTrace();
            }
        }

        semaforo = false;

        String movimentiEffettuati = "";
        for (int i = 0; i < movimenti.size(); i++){
            movimentiEffettuati += movimenti.get(i) + "\n";
        }

        if (movimentiEffettuati.isEmpty()){
            semaforo = true;
            notifyAll();

            return "Nessun movimento effettuato o errore nella lettura dell'ArrayList";
        }else{
            semaforo = true;
            notifyAll();

            return movimentiEffettuati;
        }
    }
}