import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * Klasa LojaPaneli - ekrani kryesor i lojës.
 * Shfaq karakterin aktual (emoji + emri + mesazhi moral) dhe
 * ofron butonin "Prapa" e "Tjetri / Fundo".
 *
 * @author Xheki
 * @version 1.0
 */
public class LojaPaneli extends JPanel {

    private final GameController controller;
    private final ActionListener onFundit;

    // ── Komponentët e ndërfaqes ───────────────────────────────────────────────
    private JLabel  emojiLabel;
    private JLabel  emriLabel;
    private JLabel  mesazhiLabel;
    private JLabel  perrallaTitulli;
    private JLabel  progresLabel;
    private JButton btnPara;
    private JButton btnTjeter;
    private JPanel  karakteriPanel;

    /**
     * Konstruktori.
     *
     * @param controller  Referenca tek GameController
     * @param onKthehu    Listener për butonin "Menu"
     * @param onFundit    Listener kur mbarojnë të gjithë karakteret
     */
    public LojaPaneli(GameController controller,
                      ActionListener onKthehu,
                      ActionListener onFundit) {
        this.controller = controller;
        this.onFundit   = onFundit;
        nderto(onKthehu);
        perditeso();
    }

    // ── Ndërtimi i ndërfaqes ──────────────────────────────────────────────────

    private void nderto(ActionListener onKthehu) {
        setLayout(new BorderLayout(0, 0));
        setBackground(new Color(255, 250, 240));

        // ── Paneli i sipërm (titulli + progres + butoni menu) ─────────────────
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);
        topPanel.setBorder(BorderFactory.createEmptyBorder(12, 15, 5, 15));

        JButton btnMenu = krijoButon("← Menu",
                new Color(120, 120, 120), new Color(80, 80, 80), 120, 38);
        btnMenu.addActionListener(onKthehu);

        perrallaTitulli = new JLabel("", SwingConstants.CENTER);
        perrallaTitulli.setFont(new Font("Comic Sans MS", Font.BOLD, 22));
        perrallaTitulli.setForeground(new Color(148, 0, 211));

        progresLabel = new JLabel("", SwingConstants.RIGHT);
        progresLabel.setFont(new Font("Comic Sans MS", Font.PLAIN, 14));
        progresLabel.setForeground(new Color(80, 80, 80));
        progresLabel.setPreferredSize(new Dimension(80, 38));

        topPanel.add(btnMenu,         BorderLayout.WEST);
        topPanel.add(perrallaTitulli, BorderLayout.CENTER);
        topPanel.add(progresLabel,    BorderLayout.EAST);

        // ── Paneli qendror (emoji + emri + mesazhi) ───────────────────────────
        karakteriPanel = new JPanel(new GridBagLayout());
        karakteriPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets  = new Insets(10, 10, 10, 10);
        gbc.anchor  = GridBagConstraints.CENTER;

        emojiLabel = new JLabel("", SwingConstants.CENTER);
        emojiLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 100));
        gbc.gridy = 0;
        karakteriPanel.add(emojiLabel, gbc);

        emriLabel = new JLabel("", SwingConstants.CENTER);
        emriLabel.setFont(new Font("Comic Sans MS", Font.BOLD, 26));
        gbc.gridy = 1;
        karakteriPanel.add(emriLabel, gbc);

        mesazhiLabel = new JLabel("", SwingConstants.CENTER);
        mesazhiLabel.setFont(new Font("Comic Sans MS", Font.BOLD, 17));
        mesazhiLabel.setForeground(new Color(0, 100, 0));
        mesazhiLabel.setBackground(new Color(240, 255, 240));
        mesazhiLabel.setOpaque(true);
        mesazhiLabel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(50, 205, 50), 3, true),
            BorderFactory.createEmptyBorder(14, 22, 14, 22)
        ));
        gbc.gridy = 2;
        karakteriPanel.add(mesazhiLabel, gbc);

        // ── Paneli i poshtëm (butonat e navigimit) ────────────────────────────
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 12));
        bottomPanel.setOpaque(false);

        btnPara = krijoButon("◀   Prapa",
                new Color(70, 130, 180), new Color(50, 100, 150), 155, 48);
        btnPara.addActionListener(e -> {
            controller.paraKarakter();
            perditeso();
        });

        btnTjeter = krijoButon("Tjetri   ▶",
                new Color(70, 130, 180), new Color(50, 100, 150), 155, 48);
        btnTjeter.addActionListener(e -> {
            if (controller.kaKarakterTjeter()) {
                controller.tjetriKarakter();
                perditeso();
            } else if (controller.kaPerralleTjeter()) {
                controller.tjetriPerralle();
                perditeso();
            } else {
                onFundit.actionPerformed(e);
            }
        });

        bottomPanel.add(btnPara);
        bottomPanel.add(btnTjeter);

        // ── Vendosja në BorderLayout ──────────────────────────────────────────
        add(topPanel,       BorderLayout.NORTH);
        add(karakteriPanel, BorderLayout.CENTER);
        add(bottomPanel,    BorderLayout.SOUTH);
    }

    // ── Përditësimi i të dhënave ──────────────────────────────────────────────

    /**
     * Rifreskon të gjitha komponentët sipas gjendjes aktuale të GameController.
     * Duhet thirrur sa herë ndryshon karakteri ose përralla.
     */
    public void perditeso() {
        Karakteri k = controller.getKarakterAktual();
        Perralla  p = controller.getPerrallaAktuale();

        emojiLabel.setText(k.getEmoji());
        emriLabel.setText(k.getEmri());
        mesazhiLabel.setText("💬   " + k.getMesazhi());
        perrallaTitulli.setText("📖   " + p.getTitulli());

        // Sfond dinamik sipas ngjyrës së karakterit
        try {
            Color ngjyra = Color.decode(k.getNgjyraHex());
            karakteriPanel.setBackground(ngjyra);
            emriLabel.setForeground(ngjyra.darker().darker());
        } catch (NumberFormatException ex) {
            karakteriPanel.setBackground(new Color(255, 245, 220));
        }

        // Progres: "2 / 3 ⭐"
        int nr    = controller.getKarakterIndeksi() + 1;
        int total = p.getSasia();
        progresLabel.setText(nr + " / " + total + "  ⭐");

        // Aktivizo / çaktivizo butonin "Prapa"
        btnPara.setEnabled(controller.kaKarakterPara());

        // Testo nëse jemi tek karakteri i fundit i lojës
        boolean esteFundi = !controller.kaKarakterTjeter()
                         && !controller.kaPerralleTjeter();
        btnTjeter.setText(esteFundi ? "Fundo   🎉" : "Tjetri   ▶");

        revalidate();
        repaint();
    }

    // ── Metodat ndihmëse ──────────────────────────────────────────────────────

    private JButton krijoButon(String tekst, Color bgNormal, Color bgHover,
                                int gjere, int larte) {
        JButton btn = new JButton(tekst);
        btn.setFont(new Font("Comic Sans MS", Font.BOLD, 15));
        btn.setBackground(bgNormal);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setPreferredSize(new Dimension(gjere, larte));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { btn.setBackground(bgHover); }
            public void mouseExited(MouseEvent e)  { btn.setBackground(bgNormal); }
        });
        return btn;
    }
}
