package vallegrande.edu.pe.gestion_de_estudiantes.View;
// Diseño mejorado del menu principal

import javax.swing.*;
import java.awt.*;

public class FrmMenu extends JFrame {

    public FrmMenu() {
        setTitle("Menú Principal");
        setSize(450, 360);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(245, 248, 252));

        JPanel header = new JPanel(new GridBagLayout());
        header.setBackground(new Color(33, 97, 140));
        header.setPreferredSize(new Dimension(0, 70));
        JLabel lbl = new JLabel("📋  MENÚ PRINCIPAL");
        lbl.setFont(new Font("Arial", Font.BOLD, 20));
        lbl.setForeground(Color.WHITE);
        header.add(lbl);
        panel.add(header, BorderLayout.NORTH);

        JPanel centro = new JPanel(new GridBagLayout());
        centro.setBackground(new Color(245, 248, 252));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 60, 10, 60);

        JButton btnEst = btn("👨‍🎓   Gestionar Estudiantes", new Color(52, 152, 219));
        btnEst.addActionListener(e -> { new FrmEstudiantes(); dispose(); });
        gbc.gridy = 0; centro.add(btnEst, gbc);

        JButton btnSalir = btn("✖   Salir", new Color(192, 57, 43));
        btnSalir.addActionListener(e -> {
            int r = JOptionPane.showConfirmDialog(this, "¿Desea salir?", "Salir", JOptionPane.YES_NO_OPTION);
            if (r == JOptionPane.YES_OPTION) System.exit(0);
        });
        gbc.gridy = 1; centro.add(btnSalir, gbc);

        panel.add(centro, BorderLayout.CENTER);
        add(panel);
        setVisible(true);
    }

    private JButton btn(String texto, Color color) {
        JButton b = new JButton(texto);
        b.setFont(new Font("Arial", Font.BOLD, 13));
        b.setBackground(color);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.setPreferredSize(new Dimension(280, 46));
        return b;
    }
}