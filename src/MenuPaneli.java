import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * Klasa MenuPaneli - ekrani i menysë kryesore.
 * Shfaq titullin, karakteret dekorative dhe butonin "Fillo Lojën".
 *
 * @author Xheki
 * @version 1.0
 */
public class MenuPaneli extends JPanel {

    /**
     * Konstruktori.
     *
     * @param onFillo ActionListener që ekzekutohet kur klikohet "Fillo Lojën"
     */
    public MenuPaneli(ActionListener onFillo) {
        nderto(onFillo);
    }

    // ── Ndërtimi i ndërfaqes ──────────────────────────────────────────────────

    private void nderto(ActionListener onFillo) {
        setLayout(new GridBagLayout());
        setBackground(new Color(255, 248, 220)); // krem i butë

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets  = new Insets(10, 20, 10, 20);
        gbc.anchor  = GridBagConstraints.CENTER;
        gbc.fill    = GridBagConstraints.NONE;

        // ── Rreshti 0: yjet dekorativë ─────────────────────────────────────────
        JLabel ylle = krijoLabel("⭐  ✨  ⭐", 30, null);
        gbc.gridy = 0;
        add(ylle, gbc);

        // ── Rreshti 1: titulli kryesor ─────────────────────────────────────────
        JLabel titulli = krijoLabel("Bota e Përrallave", 40, new Color(148, 0, 211));
        titulli.setFont(new Font("Comic Sans MS", Font.BOLD, 40));
        gbc.gridy = 1;
        add(titulli, gbc);

        // ── Rreshti 2: nëntitulli ──────────────────────────────────────────────
        JLabel nentitulli = krijoLabel("Mëso mesazhet nga përrallat!", 18, new Color(70, 130, 180));
        nentitulli.setFont(new Font("Comic Sans MS", Font.ITALIC, 18));
        gbc.gridy = 2;
        add(nentitulli, gbc);

        // ── Rreshti 3: personazhet dekorativë ──────────────────────────────────
        JLabel karakteret = krijoLabel("🐷   🐺   👸   🧙   👧   🤴", 44, null);
        gbc.gridy = 3;
        add(karakteret, gbc);

        // ── Rreshti 4: butoni "Fillo Lojën" ────────────────────────────────────
        JButton btnFillo = krijoButon("✨   Fillo Lojën   ✨",
                new Color(50, 205, 50), new Color(34, 139, 34), 270, 60);
        btnFillo.addActionListener(onFillo);
        gbc.gridy = 4;
        add(btnFillo, gbc);

        // ── Rreshti 5: footer ──────────────────────────────────────────────────
        JLabel footer = krijoLabel("Për fëmijë  3 – 6  vjeç  👶", 13, Color.GRAY);
        footer.setFont(new Font("Comic Sans MS", Font.PLAIN, 13));
        gbc.gridy = 5;
        add(footer, gbc);
    }

    // ── Metodat ndihmëse ──────────────────────────────────────────────────────

    private JLabel krijoLabel(String tekst, int size, Color ngjyra) {
        JLabel lbl = new JLabel(tekst, SwingConstants.CENTER);
        lbl.setFont(new Font("Segoe UI Emoji", Font.PLAIN, size));
        if (ngjyra != null) lbl.setForeground(ngjyra);
        return lbl;
    }

    private JButton krijoButon(String tekst, Color bgNormal, Color bgHover,
                                int gjere, int larte) {
        JButton btn = new JButton(tekst);
        btn.setFont(new Font("Comic Sans MS", Font.BOLD, 20));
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
