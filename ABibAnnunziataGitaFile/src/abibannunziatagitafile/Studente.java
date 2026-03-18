package abibannunziatagitafile;

/**
 * Rappresenta uno studente associato a una gita scolastica.
 * <p>
 * Ogni studente è identificato da nome, cognome, classe
 * e dallo stato di iscrizione alla gita.
 * </p>
 */
public class Studente {
    
    /** Nome dello studente. */
    private String nome;
    
    /** Cognome dello studente. */
    private String cognome;
    
    /** Classe frequentata dallo studente. */
    private String classe;
    
    /** Indica se lo studente è iscritto alla gita. */
    private boolean iscritto;

    /**
     * Costruisce un oggetto {@code Studente} inizializzando
     * tutti i suoi attributi.
     *
     * @param nome il nome dello studente
     * @param cognome il cognome dello studente
     * @param classe la classe dello studente
     * @param iscritto lo stato di iscrizione alla gita
     */
    public Studente(String nome, String cognome, String classe, boolean iscritto) {
        this.nome = nome;
        this.cognome = cognome;
        this.classe = classe;
        this.iscritto = iscritto;
    }

    /**
     * Restituisce il nome dello studente.
     *
     * @return il nome dello studente
     */
    public String getNome() {
        return nome; 
    }

    /**
     * Restituisce il cognome dello studente.
     *
     * @return il cognome dello studente
     */
    public String getCognome() {
        return cognome; 
    }

    /**
     * Restituisce la classe dello studente.
     *
     * @return la classe dello studente
     */
    public String getClasse() {
        return classe; 
    }

    /**
     * Indica se lo studente è iscritto alla gita.
     *
     * @return {@code true} se lo studente è iscritto,
     *         {@code false} altrimenti
     */
    public boolean isIscritto() {
        return iscritto;
    }

    /**
     * Imposta il nome dello studente.
     *
     * @param nome il nuovo nome dello studente
     */
    public void setNome(String nome) { 
        this.nome = nome; 
    }

    /**
     * Imposta il cognome dello studente.
     *
     * @param cognome il nuovo cognome dello studente
     */
    public void setCognome(String cognome) {
        this.cognome = cognome; 
    }

    /**
     * Imposta la classe dello studente.
     *
     * @param classe la nuova classe dello studente
     */
    public void setClasse(String classe) {
        this.classe = classe; 
    }

    /**
     * Imposta lo stato di iscrizione dello studente.
     *
     * @param iscritto il nuovo stato di iscrizione
     */
    public void setIscritto(boolean iscritto) {
        this.iscritto = iscritto;
    }

    /**
     * Restituisce una rappresentazione testuale dello studente.
     *
     * @return una stringa contenente nome, cognome,
     *         classe e stato di iscrizione
     */
    @Override
    public String toString() {
        return nome + " " + cognome + " | Classe: " + classe + " | Iscritto: " + (iscritto ? "Sì" : "No");
    }
}