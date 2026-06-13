import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * Klasa FunditPaneli - ekrani i fundit i lojës.
 * Shfaqet kur fëmija i ka parë të gjithë karakteret dhe mesazhet.
 * Ofron mundësinë të luajë përsëri.
 *
 * @author Xheki
 * @version 1.0
 */
public class FunditPaneli extends JPanel {

    /**
     * Konstruktori.
     *
     * @param onRinico ActionListener që ekzekutohet kur klikohet "Luaj Përsëri"
     */
    public FunditPaneli(ActionListener onRinico) {
        nderto(onRinico);
    }

    // ── Ndërtimi i ndërfaqes ──────────────────────────────────────────────────

    private void nderto(ActionListener onRinico) {
        setLayout(new GridBagLayout());
        setBackground(new Color(255, 250, 205)); // lemon chiffon

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets  = new Insets(12, 20, 12, 20);
        gbc.anchor  = GridBagConstraints.CENTER;

        // ── Rreshti 0: trofe ───────────────────────────────────────────────────
        JLabel trofeu = new JLabel("🏆");
        trofeu.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 88));
        gbc.gridy = 0;
        add(trofeu, gbc);

        // ── Rreshti 1: "Bravo!" ────────────────────────────────────────────────
        JLabel bravo = new JLabel("Bravo!  🎉");
        bravo.setFont(new Font("Comic Sans MS", Font.BOLD, 44));
        bravo.setForeground(new Color(255, 140, 0));
        gbc.gridy = 1;
        add(bravo, gbc);

        // ── Rreshti 2: mesazhi ─────────────────────────────────────────────────
        JLabel mesazhi = new JLabel("Ke mësuar të gjitha mesazhet e përrallave!");
        mesazhi.setFont(new Font("Comic Sans MS", Font.BOLD, 18));
        mesazhi.setForeground(new Color(50, 130, 50));
        gbc.gridy = 2;
        add(mesazhi, gbc);

        // ── Rreshti 3: yjet ────────────────────────────────────────────────────
        JLabel yllet = new JLabel("⭐   ⭐   ⭐");
        yllet.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 50));
        gbc.gridy = 3;
        add(yllet, gbc);

        // ── Rreshti 4: butoni "Luaj Përsëri" ──────────────────────────────────
        JButton btnRinico = new JButton("🔄   Luaj Përsëri");
        btnRinico.setFont(new Font("Comic Sans MS", Font.BOLD, 20));
        btnRinico.setBackground(new Color(50, 205, 50));
        btnRinico.setForeground(Color.WHITE);
        btnRinico.setFocusPainted(false);
        btnRinico.setBorderPainted(false);
        btnRinico.setPreferredSize(new Dimension(250, 58));
        btnRinico.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnRinico.addActionListener(onRinico);
        btnRinico.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                btnRinico.setBackground(new Color(34, 139, 34));
            }
            public void mouseExited(MouseEvent e) {
                btnRinico.setBackground(new Color(50, 205, 50));
            }
        });
        gbc.gridy = 4;
        add(btnRinico, gbc);
    }
}
