import java.util.ArrayList;

/**
 * Klasa Perralla - paraqet një përrallë me titullin dhe listën e karaktereve.
 *
 * @author Xheki
 * @version 1.0
 */
public class Perralla {

    private String             titulli;
    private ArrayList<Karakteri> karakteret;

    /**
     * Konstruktori - krijon një përrallë të zbrazët me titullin e dhënë.
     *
     * @param titulli Titulli i përrallës
     */
    public Perralla(String titulli) {
        this.titulli    = titulli;
        this.karakteret = new ArrayList<>();
    }

    /**
     * Shton një karakter të ri në listën e karaktereve të kësaj përralle.
     *
     * @param k Karakteri që shtohet
     */
    public void shtoKarakter(Karakteri k) {
        karakteret.add(k);
    }

    // ── Getters ────────────────────────────────────────────────────────────────

    public String              getTitulli()    { return titulli; }
    public ArrayList<Karakteri> getKarkteret() { return karakteret; }
    public int                 getSasia()      { return karakteret.size(); }

    /**
     * Kthe karakterin sipas indeksit.
     *
     * @param index Indeksi i karakterit (0-bazuar)
     * @return Karakteri në pozicionin e dhënë
     */
    public Karakteri getKarakter(int index) {
        return karakteret.get(index);
    }
}
