/**
 * Klasa Karakteri - paraqet një karakter nga një përrallë.
 * Ruan emrin, mesazhin moral, emoji-n dhe ngjyrën e sfondit.
 *
 * @author Xheki
 * @version 1.0
 */
public class Karakteri {

    private String emri;
    private String mesazhi;
    private String emoji;
    private String ngjyraHex;

    /**
     * Konstruktori i klasës Karakteri.
     *
     * @param emri       Emri i karakterit
     * @param mesazhi    Mesazhi moral i karakterit
     * @param emoji      Emoji që e paraqet karakterin
     * @param ngjyraHex  Ngjyra e sfondit në formatin hex (p.sh. "#FFB6C1")
     */
    public Karakteri(String emri, String mesazhi, String emoji, String ngjyraHex) {
        this.emri      = emri;
        this.mesazhi   = mesazhi;
        this.emoji     = emoji;
        this.ngjyraHex = ngjyraHex;
    }

    // ── Getters ────────────────────────────────────────────────────────────────

    public String getEmri()      { return emri; }
    public String getMesazhi()   { return mesazhi; }
    public String getEmoji()     { return emoji; }
    public String getNgjyraHex() { return ngjyraHex; }
}
