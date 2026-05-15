package vallegrande.edu.pe.gestion_de_estudiantes.View;

import vallegrande.edu.pe.gestion_de_estudiantes.Controller.EstudianteController;
import vallegrande.edu.pe.gestion_de_estudiantes.model.Estudiante;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class FrmEstudiantes extends JFrame {

    private EstudianteController controller = new EstudianteController();
    private DefaultTableModel modeloTabla;
    private JTable tabla;
    private JTextField txtNombre, txtApellido, txtDni, txtCorreo, txtEdad, txtCarrera;
    private JLabel lblId;

    public FrmEstudiantes() {
        setTitle("Gestion de Estudiantes");
        setSize(950, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(0, 0));

        // ── HEADER ──
        JPanel header = new JPanel(new GridBagLayout());
        header.setBackground(new Color(33, 97, 140));
        header.setPreferredSize(new Dimension(0, 55));
        JLabel titulo = new JLabel("GESTION DE ESTUDIANTES");
        titulo.setFont(new Font("Arial", Font.BOLD, 22));
        titulo.setForeground(Color.WHITE);
        header.add(titulo);

        // ── PANEL NORTE (header + formulario + botones) ──
        JPanel panelNorte = new JPanel(new BorderLayout());
        panelNorte.add(header, BorderLayout.NORTH);

        // Formulario - fila de campos
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(new Color(245, 248, 252));
        form.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(200, 200, 200)),
                BorderFactory.createEmptyBorder(10, 15, 10, 15)));

        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(5, 8, 5, 8);
        g.anchor = GridBagConstraints.WEST;
        g.fill = GridBagConstraints.HORIZONTAL;

        lblId = new JLabel("0");

        // Fila 1: Nombre | Apellido | DNI
        g.gridy = 0;
        g.gridx = 0; g.weightx = 0; form.add(new JLabel("Nombre *:"), g);
        g.gridx = 1; g.weightx = 1; txtNombre = new JTextField(14); form.add(txtNombre, g);
        g.gridx = 2; g.weightx = 0; form.add(new JLabel("Apellido *:"), g);
        g.gridx = 3; g.weightx = 1; txtApellido = new JTextField(14); form.add(txtApellido, g);
        g.gridx = 4; g.weightx = 0; form.add(new JLabel("DNI *:"), g);
        g.gridx = 5; g.weightx = 1; txtDni = new JTextField(10); form.add(txtDni, g);

        // Fila 2: Correo | Edad | Carrera
        g.gridy = 1;
        g.gridx = 0; g.weightx = 0; form.add(new JLabel("Correo *:"), g);
        g.gridx = 1; g.weightx = 1; txtCorreo = new JTextField(14); form.add(txtCorreo, g);
        g.gridx = 2; g.weightx = 0; form.add(new JLabel("Edad *:"), g);
        g.gridx = 3; g.weightx = 1; txtEdad = new JTextField(14); form.add(txtEdad, g);
        g.gridx = 4; g.weightx = 0; form.add(new JLabel("Carrera *:"), g);
        g.gridx = 5; g.weightx = 1; txtCarrera = new JTextField(10); form.add(txtCarrera, g);

        panelNorte.add(form, BorderLayout.CENTER);

        // Fila 3: Botones
        JPanel pBtns = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 10));
        pBtns.setBackground(new Color(235, 240, 245));
        pBtns.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(200, 200, 200)));

        JButton bReg = btn("Registrar", new Color(39, 174, 96));
        JButton bEdi = btn("Editar",    new Color(52, 152, 219));
        JButton bEli = btn("Eliminar",  new Color(192, 57, 43));
        JButton bLim = btn("Limpiar",   new Color(127, 140, 141));
        JButton bVol = btn("Volver",    new Color(44, 62, 80));

        pBtns.add(bReg); pBtns.add(bEdi); pBtns.add(bEli);
        pBtns.add(bLim); pBtns.add(bVol);
        panelNorte.add(pBtns, BorderLayout.SOUTH);

        add(panelNorte, BorderLayout.NORTH);

        // ── TABLA (abajo) ──
        modeloTabla = new DefaultTableModel(
                new String[]{"ID","Nombre","Apellido","DNI","Correo","Edad","Carrera"}, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        tabla = new JTable(modeloTabla);
        tabla.setRowHeight(24);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.getTableHeader().setBackground(new Color(33, 97, 140));
        tabla.getTableHeader().setForeground(Color.WHITE);
        tabla.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        tabla.setFont(new Font("Arial", Font.PLAIN, 12));
        tabla.getColumnModel().getColumn(0).setMaxWidth(35);

        tabla.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) { cargarFila(); }
        });

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(8, 10, 10, 10),
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(new Color(180, 180, 180)),
                        "Lista de Estudiantes")));

        add(scroll, BorderLayout.CENTER);

        // ── EVENTOS ──
        bReg.addActionListener(e -> registrar());
        bEdi.addActionListener(e -> editar());
        bEli.addActionListener(e -> eliminar());
        bLim.addActionListener(e -> limpiar());
        bVol.addActionListener(e -> { new FrmMenu(); dispose(); });

        cargarTabla();
        setVisible(true);
    }

    private JButton btn(String txt, Color c) {
        JButton b = new JButton(txt);
        b.setFont(new Font("Arial", Font.BOLD, 13));
        b.setBackground(c);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.setPreferredSize(new Dimension(120, 36));
        return b;
    }

    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        for (Estudiante e : controller.listarEstudiantes())
            modeloTabla.addRow(new Object[]{
                    e.getId(), e.getNombre(), e.getApellido(),
                    e.getDni(), e.getCorreo(), e.getEdad(), e.getCarrera()});
    }

    private void cargarFila() {
        int f = tabla.getSelectedRow();
        if (f < 0) return;
        lblId.setText(modeloTabla.getValueAt(f, 0).toString());
        txtNombre.setText(modeloTabla.getValueAt(f, 1).toString());
        txtApellido.setText(modeloTabla.getValueAt(f, 2).toString());
        txtDni.setText(modeloTabla.getValueAt(f, 3).toString());
        txtCorreo.setText(modeloTabla.getValueAt(f, 4).toString());
        txtEdad.setText(modeloTabla.getValueAt(f, 5).toString());
        txtCarrera.setText(modeloTabla.getValueAt(f, 6).toString());
    }

    private void limpiar() {
        txtNombre.setText(""); txtApellido.setText(""); txtDni.setText("");
        txtCorreo.setText(""); txtEdad.setText(""); txtCarrera.setText("");
        lblId.setText("0"); tabla.clearSelection();
    }

    private void registrar() {
        String err = controller.registrarEstudiante(
                txtNombre.getText().trim(), txtApellido.getText().trim(),
                txtDni.getText().trim(), txtCorreo.getText().trim(),
                txtEdad.getText().trim(), txtCarrera.getText().trim());
        if (err != null)
            JOptionPane.showMessageDialog(this, err, "Error", JOptionPane.WARNING_MESSAGE);
        else {
            JOptionPane.showMessageDialog(this, "Registrado correctamente.");
            cargarTabla(); limpiar();
        }
    }

    private void editar() {
        int id = Integer.parseInt(lblId.getText());
        if (id == 0) {
            JOptionPane.showMessageDialog(this, "Seleccione un estudiante de la tabla.");
            return;
        }
        String err = controller.actualizarEstudiante(id,
                txtNombre.getText().trim(), txtApellido.getText().trim(),
                txtDni.getText().trim(), txtCorreo.getText().trim(),
                txtEdad.getText().trim(), txtCarrera.getText().trim());
        if (err != null)
            JOptionPane.showMessageDialog(this, err, "Error", JOptionPane.WARNING_MESSAGE);
        else {
            JOptionPane.showMessageDialog(this, "Actualizado correctamente.");
            cargarTabla(); limpiar();
        }
    }

    private void eliminar() {
        int f = tabla.getSelectedRow();
        if (f < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione un estudiante de la tabla.");
            return;
        }
        int id = (int) modeloTabla.getValueAt(f, 0);
        int op = JOptionPane.showConfirmDialog(this,
                "Desea eliminar al estudiante seleccionado?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (op == JOptionPane.YES_OPTION) {
            controller.eliminarEstudiante(id);
            JOptionPane.showMessageDialog(this, "Eliminado correctamente.");
            cargarTabla(); limpiar();
        }
    }
}