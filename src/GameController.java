import java.util.ArrayList;

/**
 * Klasa GameController - menaxhon logjikën e lojës.
 * Mban gjurmë të cilës përrallë dhe cilit karakter po shihet aktualisht,
 * dhe ofron metoda navigimi (para/prapa/tjetri).
 *
 * @author Xheki
 * @version 1.0
 */
public class GameController {

    private ArrayList<Perralla> perrallat;
    private int perrallIndeksi;
    private int karakterIndeksi;

    /**
     * Konstruktori - inicializon kontrollerin dhe ngarkon të dhënat e lojës.
     */
    public GameController() {
        perrallat       = new ArrayList<>();
        perrallIndeksi  = 0;
        karakterIndeksi = 0;
        ngarkoPerrallat();
    }

    // ── Ngarkimi i të dhënave ──────────────────────────────────────────────────

    /**
     * Ngarkon të 3 përrallat me karakteret dhe mesazhet e tyre morale.
     */
    private void ngarkoPerrallat() {

        // ── Perralla 1: Tri Derrkucat ──────────────────────────────────────────
        Perralla p1 = new Perralla("Tri Derrkucat");
        p1.shtoKarakter(new Karakteri(
            "Derrkuci i Vogël",
            "Mos u nxito! Bëj gjërat me kujdes.",
            "🐷", "#FFB6C1"));
        p1.shtoKarakter(new Karakteri(
            "Derrkuci i Mesëm",
            "Puna e mirë kurrë nuk humbet!",
            "🐗", "#FFA07A"));
        p1.shtoKarakter(new Karakteri(
            "Ujku i Keq",
            "Kurrë mos u beso të huajve!",
            "🐺", "#C0C0C0"));
        perrallat.add(p1);

        // ── Perralla 2: Këpucëza e Kuqe ───────────────────────────────────────
        Perralla p2 = new Perralla("Këpucëza e Kuqe");
        p2.shtoKarakter(new Karakteri(
            "Këpucëza",
            "Dëgjo prindërit - ata dinë më mirë!",
            "👧", "#FF9999"));
        p2.shtoKarakter(new Karakteri(
            "Gjyshja",
            "Dashuria e familjes është e çmuar!",
            "👵", "#DEB887"));
        p2.shtoKarakter(new Karakteri(
            "Ujku",
            "Kurrë mos gënj për të fituar!",
            "🐺", "#A9A9A9"));
        perrallat.add(p2);

        // ── Perralla 3: Borëbardha ────────────────────────────────────────────
        Perralla p3 = new Perralla("Borëbardha");
        p3.shtoKarakter(new Karakteri(
            "Borëbardha",
            "Mirësia dhe dashuria fitojnë gjithmonë!",
            "👸", "#FFFACD"));
        p3.shtoKarakter(new Karakteri(
            "Shtatë Xhuxhat",
            "Bashkëpunimi bën punën të lehtë!",
            "🧙", "#90EE90"));
        p3.shtoKarakter(new Karakteri(
            "Princi",
            "Kurrë mos humb shpresën!",
            "🤴", "#87CEEB"));
        perrallat.add(p3);
    }

    // ── Navigimi ───────────────────────────────────────────────────────────────

    /**
     * Kalon tek karakteri i ardhshëm brenda së njëjtës përrallë.
     */
    public void tjetriKarakter() {
        if (kaKarakterTjeter()) karakterIndeksi++;
    }

    /**
     * Kthehet tek karakteri i mëparshëm brenda së njëjtës përrallë.
     */
    public void paraKarakter() {
        if (kaKarakterPara()) karakterIndeksi--;
    }

    /**
     * Kalon në përrallën e ardhshme dhe rinis indeksin e karakterit.
     */
    public void tjetriPerralle() {
        if (kaPerralleTjeter()) {
            perrallIndeksi++;
            karakterIndeksi = 0;
        }
    }

    /**
     * Riniczializon lojën nga fillimi.
     */
    public void reset() {
        perrallIndeksi  = 0;
        karakterIndeksi = 0;
    }

    // ── Kontrollet e mundësisë ─────────────────────────────────────────────────

    public boolean kaKarakterTjeter() {
        return karakterIndeksi < getPerrallaAktuale().getSasia() - 1;
    }

    public boolean kaKarakterPara() {
        return karakterIndeksi > 0;
    }

    public boolean kaPerralleTjeter() {
        return perrallIndeksi < perrallat.size() - 1;
    }

    // ── Getters ────────────────────────────────────────────────────────────────

    public Perralla  getPerrallaAktuale() { return perrallat.get(perrallIndeksi); }
    public Karakteri getKarakterAktual()  { return getPerrallaAktuale().getKarakter(karakterIndeksi); }
    public int       getKarakterIndeksi() { return karakterIndeksi; }
    public int       getPerrallIndeksi()  { return perrallIndeksi; }
    public int       getTotalPerrallat()  { return perrallat.size(); }
}
