package abibannunziatagitafile;

import java.io.*;
import java.util.ArrayList;

/**
 * Classe che gestisce il salvataggio, la lettura e la modifica
 * dei dati relativi agli studenti e alle gite scolastiche
 * tramite un file binario ad accesso casuale.
 * <p>
 * Ogni record del file contiene:
 * nome studente, cognome, classe, nome gita, destinazione,
 * costo della gita e stato di iscrizione dello studente.
 * </p>
 *
 * @author
 */
public class GestioneStudenti {

    /** Lunghezza massima del campo nome studente. */
    private static final int LEN_NOME        = 20;

    /** Lunghezza massima del campo cognome studente. */
    private static final int LEN_COGNOME     = 20;

    /** Lunghezza massima del campo classe. */
    private static final int LEN_CLASSE      = 5;

    /** Lunghezza massima del campo nome gita. */
    private static final int LEN_NOME_GITA   = 30;

    /** Lunghezza massima del campo destinazione. */
    private static final int LEN_DESTINAZIONE= 30;

    /**
     * Dimensione totale di un record nel file binario.
     * <p>
     * Le stringhe vengono salvate come sequenze di char
     * (2 byte per carattere), più un double (8 byte)
     * e un boolean (1 byte).
     * </p>
     */
    private static final int DIM_RECORD =
        (LEN_NOME + LEN_COGNOME + LEN_CLASSE + LEN_NOME_GITA + LEN_DESTINAZIONE) * 2 + 8 + 1;

    /** Nome del file binario contenente i dati delle gite. */
    private static final String FILE_NAME = "gite.dat";

    /**
     * Salva in coda al file un nuovo record contenente
     * i dati di uno studente associato a una gita.
     *
     * @param studente lo studente da salvare
     * @param gita la gita associata allo studente
     * @throws IOException se si verifica un errore durante la scrittura del file
     */
    public void salvaRecord(Studente studente, Gita gita) throws IOException {
        try (RandomAccessFile raf = new RandomAccessFile(FILE_NAME, "rw")) {
            raf.seek(raf.length());
            scriviRecord(raf, studente, gita);
        }
    }

    /**
     * Legge tutti i record presenti nel file e ricostruisce
     * la lista delle gite con i relativi studenti partecipanti.
     * <p>
     * Se il file non esiste, viene creato vuoto e viene restituita
     * una lista vuota.
     * </p>
     *
     * @return una lista di oggetti {@code Gita} contenenti gli studenti associati
     * @throws IOException se si verifica un errore durante la lettura del file
     */
    public ArrayList<Gita> leggiTutti() throws IOException {
        ArrayList<Gita> gite = new ArrayList<>();

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            file.createNewFile();
            return gite;
        }

        try (RandomAccessFile raf = new RandomAccessFile(file, "r")) {
            long nRecord = raf.length() / DIM_RECORD;

            for (long i = 0; i < nRecord; i++) {
                raf.seek(i * DIM_RECORD);

                String nome = readString(raf, LEN_NOME);
                String cognome = readString(raf, LEN_COGNOME);
                String classe = readString(raf, LEN_CLASSE);
                String nomeGita = readString(raf, LEN_NOME_GITA);
                String destinazione = readString(raf, LEN_DESTINAZIONE);
                double costo = raf.readDouble();
                boolean iscritto = raf.readBoolean();

                Gita gita = trovaNomeGita(gite, nomeGita);
                if (gita == null) {
                    gita = new Gita(nomeGita, destinazione, costo);
                    gite.add(gita);
                }

                gita.aggiungiStudente(new Studente(nome, cognome, classe, iscritto));
            }
        }

        return gite;
    }

    /**
     * Cerca tutti gli studenti iscritti a una determinata gita.
     *
     * @param nomeGita il nome della gita da cercare
     * @return una lista di studenti iscritti alla gita;
     *         se la gita non esiste restituisce una lista vuota
     * @throws IOException se si verifica un errore durante la lettura del file
     */
    public ArrayList<Studente> cercaStudentiPerGita(String nomeGita) throws IOException {
        ArrayList<Gita> gite = leggiTutti();
        Gita trovata = trovaNomeGita(gite, nomeGita.trim());
        if (trovata == null) return new ArrayList<>();
        return trovata.getStudentiIscritti();
    }

    /**
     * Cerca una gita nella lista in base al nome.
     *
     * @param gite la lista delle gite in cui cercare
     * @param nome il nome della gita da trovare
     * @return la gita trovata, oppure {@code null} se non esiste
     */
    private Gita trovaNomeGita(ArrayList<Gita> gite, String nome) {
        for (Gita g : gite) {
            if (g.getNome().equalsIgnoreCase(nome)) return g;
        }
        return null;
    }

    /**
     * Scrive una stringa nel file con lunghezza fissa.
     * <p>
     * Se la stringa supera la lunghezza prevista, viene troncata.
     * Se è più corta, viene completata con spazi.
     * </p>
     *
     * @param raf il file ad accesso casuale su cui scrivere
     * @param s la stringa da scrivere
     * @param lunghezza la lunghezza fissa del campo
     * @throws IOException se si verifica un errore durante la scrittura
     */
    private void writeString(RandomAccessFile raf, String s, int lunghezza) throws IOException {
        if (s.length() > lunghezza) s = s.substring(0, lunghezza);
        StringBuilder sb = new StringBuilder(s);
        while (sb.length() < lunghezza) sb.append(' ');
        raf.writeChars(sb.toString());
    }

    /**
     * Legge una stringa a lunghezza fissa dal file.
     *
     * @param raf il file ad accesso casuale da cui leggere
     * @param lunghezza il numero di caratteri da leggere
     * @return la stringa letta senza spazi finali
     * @throws IOException se si verifica un errore durante la lettura
     */
    private String readString(RandomAccessFile raf, int lunghezza) throws IOException {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < lunghezza; i++) sb.append(raf.readChar());
        return sb.toString().trim();
    }

    /**
     * Verifica se uno studente è già stato inserito in una determinata gita.
     * <p>
     * Il confronto viene effettuato su nome, cognome e classe.
     * </p>
     *
     * @param studente lo studente da controllare
     * @param nomeGita il nome della gita in cui cercare
     * @return {@code true} se lo studente è già presente nella gita,
     *         {@code false} altrimenti
     * @throws IOException se si verifica un errore durante la lettura del file
     */
    public boolean studenteGiaInseritoNellaGita(Studente studente, String nomeGita) throws IOException {
        ArrayList<Gita> gite = leggiTutti();

        for (Gita g : gite) {
            if (g.getNome().equalsIgnoreCase(nomeGita.trim())) {
                for (Studente s : g.getStudentiPartecipanti()) {
                    if (s.getNome().equalsIgnoreCase(studente.getNome().trim()) &&
                        s.getCognome().equalsIgnoreCase(studente.getCognome().trim()) &&
                        s.getClasse().equalsIgnoreCase(studente.getClasse().trim())) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    /**
     * Scrive un record completo nel file binario.
     *
     * @param raf il file ad accesso casuale su cui scrivere
     * @param studente lo studente da salvare
     * @param gita la gita associata allo studente
     * @throws IOException se si verifica un errore durante la scrittura
     */
    private void scriviRecord(RandomAccessFile raf, Studente studente, Gita gita) throws IOException {
        writeString(raf, studente.getNome(), LEN_NOME);
        writeString(raf, studente.getCognome(), LEN_COGNOME);
        writeString(raf, studente.getClasse(), LEN_CLASSE);
        writeString(raf, gita.getNome(), LEN_NOME_GITA);
        writeString(raf, gita.getDestinazione(), LEN_DESTINAZIONE);
        raf.writeDouble(gita.getCosto());
        raf.writeBoolean(studente.isIscritto());
    }

    /**
     * Svuota completamente il contenuto del file binario.
     *
     * @throws IOException se si verifica un errore durante l'accesso al file
     */
    public void svuotaFile() throws IOException {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (RandomAccessFile raf = new RandomAccessFile(file, "rw")) {
            raf.setLength(0);
        }
    }

    /**
     * Elimina una gita dal file, rimuovendo tutti i record
     * associati a essa e riscrivendo le altre gite.
     *
     * @param nomeGita il nome della gita da eliminare
     * @return {@code true} se la gita è stata trovata ed eliminata,
     *         {@code false} se non esisteva
     * @throws IOException se si verifica un errore durante la lettura o scrittura del file
     */
    public boolean eliminaGita(String nomeGita) throws IOException {
        File file = new File(FILE_NAME);
        if (!file.exists()) return false;

        ArrayList<Gita> gite = leggiTutti();
        boolean trovata = false;

        try (RandomAccessFile raf = new RandomAccessFile(file, "rw")) {
            raf.setLength(0);

            for (Gita g : gite) {
                if (g.getNome().equalsIgnoreCase(nomeGita.trim())) {
                    trovata = true;
                    continue;
                }

                for (Studente s : g.getStudentiPartecipanti()) {
                    scriviRecord(raf, s, g);
                }
            }
        }

        return trovata;
    }
}
