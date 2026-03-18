package abibannunziatagitafile;

import java.util.ArrayList;
import java.util.Objects;

/**
 * Rappresenta una gita scolastica con le sue informazioni principali
 * e l'elenco degli studenti partecipanti.
 * <p>
 * Ogni gita è caratterizzata da un nome, una destinazione,
 * un costo e una lista di studenti associati.
 * </p>
 */
public class Gita {
    
    /** Nome della gita. */
    private String nome;
    
    /** Destinazione della gita. */
    private String destinazione;
    
    /** Costo della gita. */
    private double costo;
    
    /** Lista degli studenti partecipanti alla gita. */
    private ArrayList<Studente> studentiPartecipanti;

    /**
     * Costruisce un oggetto {@code Gita} inizializzando
     * nome, destinazione, costo e lista dei partecipanti vuota.
     *
     * @param nome il nome della gita
     * @param destinazione la destinazione della gita
     * @param costo il costo della gita
     */
    public Gita(String nome, String destinazione, double costo) {
        this.nome = nome;
        this.destinazione = destinazione;
        this.costo = costo;
        this.studentiPartecipanti = new ArrayList<>();
    }

    /**
     * Restituisce il nome della gita.
     *
     * @return il nome della gita
     */
    public String getNome() {
        return nome; 
    }

    /**
     * Restituisce la destinazione della gita.
     *
     * @return la destinazione della gita
     */
    public String getDestinazione() {
        return destinazione; 
    }

    /**
     * Restituisce il costo della gita.
     *
     * @return il costo della gita
     */
    public double getCosto() {
        return costo; 
    }

    /**
     * Confronta questa gita con un altro oggetto per verificarne l'uguaglianza.
     * <p>
     * Due gite sono considerate uguali se hanno lo stesso nome,
     * la stessa destinazione, lo stesso costo e la stessa lista
     * di studenti partecipanti.
     * </p>
     *
     * @param obj l'oggetto da confrontare
     * @return {@code true} se i due oggetti sono uguali,
     *         {@code false} altrimenti
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Gita other = (Gita) obj;
        if (Double.doubleToLongBits(this.costo) != Double.doubleToLongBits(other.costo)) {
            return false;
        }
        if (!Objects.equals(this.nome, other.nome)) {
            return false;
        }
        if (!Objects.equals(this.destinazione, other.destinazione)) {
            return false;
        }
        return Objects.equals(this.studentiPartecipanti, other.studentiPartecipanti);
    }

    /**
     * Restituisce la lista completa degli studenti partecipanti alla gita.
     *
     * @return la lista degli studenti partecipanti
     */
    public ArrayList<Studente> getStudentiPartecipanti() {
        return studentiPartecipanti; 
    }

    /**
     * Aggiunge uno studente alla lista dei partecipanti.
     *
     * @param s lo studente da aggiungere
     */
    public void aggiungiStudente(Studente s) {
        studentiPartecipanti.add(s);
    }

    /**
     * Restituisce solo gli studenti iscritti alla gita.
     * <p>
     * Viene creata e restituita una nuova lista contenente
     * esclusivamente gli studenti con stato di iscrizione attivo.
     * </p>
     *
     * @return la lista degli studenti iscritti
     */
    public ArrayList<Studente> getStudentiIscritti() {
        ArrayList<Studente> iscritti = new ArrayList<>();
        for (Studente s : studentiPartecipanti) {
            if (s.isIscritto()) iscritti.add(s);
        }
        return iscritti;
    }

    /**
     * Restituisce una rappresentazione testuale della gita.
     *
     * @return una stringa contenente nome, destinazione e costo della gita
     */
    @Override
    public String toString() {
        return "Gita: " + nome + " | Destinazione: " + destinazione + " | Costo: " + costo + "€";
    }
}