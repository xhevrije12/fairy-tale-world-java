import javax.swing.*;
import java.awt.*;

/**
 * Klasa kryesore BotaPerrallave - extends JFrame.
 * Menaxhon kalimin mes ekraneve (Menu → Loja → Fundi) duke
 * përdorur CardLayout. Kjo është pika e hyrjes së programit.
 *
 * Struktura e ekraneve:
 *   MENU  →  LOJA  →  FUNDI  → (reset) → MENU
 *
 * @author Xheki
 * @version 1.0
 */
public class BotaPerrallave extends JFrame {

    // ── Konstantet e emrave të kartave (CardLayout) ───────────────────────────
    private static final String EKRANI_MENU  = "MENU";
    private static final String EKRANI_LOJA  = "LOJA";
    private static final String EKRANI_FUNDI = "FUNDI";

    // ── Fushat kryesore ────────────────────────────────────────────────────────
    private CardLayout     cardLayout;
    private JPanel         mainPanel;
    private GameController controller;
    private LojaPaneli     lojaPaneli;

    // ── Konstruktori ──────────────────────────────────────────────────────────

    public BotaPerrallave() {
        controller = new GameController();
        konfiguroFrame();
        ndertoPanelet();
        setVisible(true);
    }

    // ── Konfigurimi i JFrame ─────────────────────────────────────────────────

    private void konfiguroFrame() {
        setTitle("Bota e Përrallave  \uD83C\uDF1F");  // 🌟
        setSize(700, 560);
        setMinimumSize(new Dimension(600, 480));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);   // qendërzoje në ekran
        setResizable(true);
    }

    // ── Ndërtimi i panelave dhe CardLayout ────────────────────────────────────

    private void ndertoPanelet() {
        cardLayout = new CardLayout();
        mainPanel  = new JPanel(cardLayout);

        // ── 1. Paneli i menysë ─────────────────────────────────────────────────
        MenuPaneli menuPaneli = new MenuPaneli(e -> {
            controller.reset();
            lojaPaneli.perditeso();
            cardLayout.show(mainPanel, EKRANI_LOJA);
        });

        // ── 2. Paneli i lojës ─────────────────────────────────────────────────
        lojaPaneli = new LojaPaneli(
            controller,
            e -> cardLayout.show(mainPanel, EKRANI_MENU),   // buton "Menu"
            e -> cardLayout.show(mainPanel, EKRANI_FUNDI)   // kur mbaron loja
        );

        // ── 3. Paneli i fundit ────────────────────────────────────────────────
        FunditPaneli funditPaneli = new FunditPaneli(e -> {
            controller.reset();
            lojaPaneli.perditeso();
            cardLayout.show(mainPanel, EKRANI_MENU);
        });

        // ── Shto kartat ───────────────────────────────────────────────────────
        mainPanel.add(menuPaneli,   EKRANI_MENU);
        mainPanel.add(lojaPaneli,   EKRANI_LOJA);
        mainPanel.add(funditPaneli, EKRANI_FUNDI);

        add(mainPanel);
        cardLayout.show(mainPanel, EKRANI_MENU);
    }

    // ── Metoda main ───────────────────────────────────────────────────────────

    /**
     * Pika e hyrjes së programit.
     * Fillon lojën brenda thread-it të Event Dispatch (EDT).
     *
     * @param args Argumentet e linjës komanduese (nuk përdoren)
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BotaPerrallave());
    }
}
