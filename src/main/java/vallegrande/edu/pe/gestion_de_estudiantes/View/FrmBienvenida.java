package vallegrande.edu.pe.gestion_de_estudiantes.View;

import javax.swing.*;
import java.awt.*;

public class FrmBienvenida extends JFrame {

    public FrmBienvenida() {
        setTitle("Bienvenida");
        setSize(500, 380);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new GridBagLayout()) {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setPaint(new GradientPaint(0, 0, new Color(33, 97, 140), 0, getHeight(), new Color(52, 152, 219)));
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        }; 
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 20, 12, 20);
        gbc.gridx = 0;

        JLabel ico = new JLabel("🎓");
        ico.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 60));
        gbc.gridy = 0; panel.add(ico, gbc);

        JLabel titulo = new JLabel("Sistema de Gestión");
        titulo.setFont(new Font("Arial", Font.BOLD, 26));
        titulo.setForeground(Color.WHITE);
        gbc.gridy = 1; panel.add(titulo, gbc);

        JLabel sub = new JLabel("Módulo de Estudiantes");
        sub.setFont(new Font("Arial", Font.PLAIN, 15));
        sub.setForeground(new Color(200, 230, 255));
        gbc.gridy = 2; panel.add(sub, gbc);

        JButton btn = new JButton("  INGRESAR  ");
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        btn.setBackground(new Color(39, 174, 96));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(200, 45));
        btn.addActionListener(e -> { new FrmMenu(); dispose(); });
        gbc.gridy = 3; gbc.insets = new Insets(20, 20, 10, 20);
        panel.add(btn, gbc);

        add(panel);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(FrmBienvenida::new);
    }
}