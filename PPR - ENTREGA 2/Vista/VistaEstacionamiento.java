package Vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.List;
import Controlador.ControladorEstacionamiento;
import Modelo.Lugar;

public class VistaEstacionamiento extends JPanel {

    private final ControladorEstacionamiento estController;
    private JTable tablaLugares;
    private DefaultTableModel modeloTabla;
    private JLabel lblEstadoEstacionamiento;
    private JTextField txtBuscarId;

    // Paleta de colores moderna
    private static final Color COLOR_PRIMARY = new Color(41, 128, 185);
    private static final Color COLOR_SUCCESS = new Color(39, 174, 96);
    private static final Color COLOR_WARNING = new Color(230, 126, 34);
    private static final Color COLOR_DANGER = new Color(231, 76, 60);
    private static final Color COLOR_BG = new Color(245, 247, 250);
    private static final Color COLOR_CARD = Color.WHITE;
    private static final Color COLOR_TEXT = new Color(44, 62, 80);
    private static final Color COLOR_BORDER = new Color(220, 223, 230);

    public VistaEstacionamiento(ControladorEstacionamiento estController) {
        this.estController = estController;
        inicializarComponentes();
        cargarTodosLosLugares();
    }

    private void inicializarComponentes() {
        setLayout(new BorderLayout(10, 10));
        setBackground(COLOR_BG);
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        modeloTabla = new DefaultTableModel(
                new Object[]{"ID", "Tipo", "Estado", "Fecha/hora"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tablaLugares = new JTable(modeloTabla);
        personalizarTabla();

        JScrollPane scroll = new JScrollPane(tablaLugares);
        scroll.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(COLOR_BORDER, 1),
            BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        scroll.setBackground(COLOR_CARD);

        JPanel arriba = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        arriba.setBackground(COLOR_CARD);
        arriba.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(COLOR_BORDER, 1),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        JButton btnTodos = crearBoton("Todos", COLOR_PRIMARY);
        JButton btnDisponibles = crearBoton("Disponibles", COLOR_SUCCESS);
        JButton btnGenDisp = crearBoton("Generales disponibles", COLOR_PRIMARY);
        JButton btnAccDisp = crearBoton("Accesibles disponibles", COLOR_WARNING);

        btnTodos.addActionListener(e -> cargarTodosLosLugares());
        btnDisponibles.addActionListener(e -> cargarLugaresDisponibles());
        btnGenDisp.addActionListener(e -> cargarLugaresGeneralesDisponibles());
        btnAccDisp.addActionListener(e -> cargarLugaresAccesiblesDisponibles());

        txtBuscarId = new JTextField(8);
        personalizarTextField(txtBuscarId);
        
        JButton btnBuscar = crearBoton("Buscar", COLOR_PRIMARY);
        btnBuscar.addActionListener(e -> buscarLugarPorId());

        JLabel lblId = new JLabel("ID:");
        lblId.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblId.setForeground(COLOR_TEXT);

        arriba.add(btnTodos);
        arriba.add(btnDisponibles);
        arriba.add(btnGenDisp);
        arriba.add(btnAccDisp);
        arriba.add(Box.createHorizontalStrut(20));
        arriba.add(lblId);
        arriba.add(txtBuscarId);
        arriba.add(btnBuscar);

        lblEstadoEstacionamiento = new JLabel(" ");
        lblEstadoEstacionamiento.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblEstadoEstacionamiento.setForeground(COLOR_DANGER);
        lblEstadoEstacionamiento.setHorizontalAlignment(SwingConstants.CENTER);
        lblEstadoEstacionamiento.setOpaque(true);
        lblEstadoEstacionamiento.setBackground(COLOR_CARD);
        lblEstadoEstacionamiento.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(COLOR_BORDER, 1),
            BorderFactory.createEmptyBorder(12, 10, 12, 10)
        ));

        add(arriba, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(lblEstadoEstacionamiento, BorderLayout.SOUTH);
    }

    private JButton crearBoton(String texto, Color color) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setForeground(Color.WHITE);
        btn.setBackground(color);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(color.darker());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(color);
            }
        });
        
        return btn;
    }

    private void personalizarTextField(JTextField field) {
        field.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(COLOR_BORDER, 1),
            BorderFactory.createEmptyBorder(5, 8, 5, 8)
        ));
    }

    private void personalizarTabla() {
        tablaLugares.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tablaLugares.setRowHeight(35);
        tablaLugares.setGridColor(COLOR_BORDER);
        tablaLugares.setSelectionBackground(new Color(52, 152, 219, 50));
        tablaLugares.setSelectionForeground(COLOR_TEXT);
        tablaLugares.setShowVerticalLines(true);
        tablaLugares.setShowHorizontalLines(true);
        tablaLugares.setBackground(Color.WHITE);

        JTableHeader header = tablaLugares.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));
        header.setBackground(Color.WHITE);
        header.setForeground(Color.BLACK);
        header.setBorder(BorderFactory.createLineBorder(COLOR_BORDER));
        header.setPreferredSize(new Dimension(header.getWidth(), 40));
        ((DefaultTableCellRenderer)header.getDefaultRenderer()).setOpaque(true);

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        centerRenderer.setBackground(Color.WHITE);
        centerRenderer.setForeground(Color.BLACK);
        
        for (int i = 0; i < tablaLugares.getColumnCount(); i++) {
            tablaLugares.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
    }

    private void cargarEnTabla(List<Lugar> lugares) {
        modeloTabla.setRowCount(0);
        for (Lugar l : lugares) {
            modeloTabla.addRow(new Object[]{
                    l.getId(),
                    l.getTipo(),
                    l.getEstado(),
                    l.getFechaHora()
            });
        }

        boolean lleno = estController.obtenerLugaresDisponibles().isEmpty();
        if (lleno) {
            lblEstadoEstacionamiento.setText("⚠️ ESTACIONAMIENTO LLENO - NO SE PERMITEN MÁS INGRESOS");
            lblEstadoEstacionamiento.setBackground(new Color(255, 243, 243));
        } else {
            lblEstadoEstacionamiento.setText(" ");
            lblEstadoEstacionamiento.setBackground(COLOR_CARD);
        }
    }

    private void cargarTodosLosLugares() {
        cargarEnTabla(estController.obtenerTodosLosLugares());
    }

    private void cargarLugaresDisponibles() {
        cargarEnTabla(estController.obtenerLugaresDisponibles());
    }

    private void cargarLugaresGeneralesDisponibles() {
        cargarEnTabla(estController.obtenerLugaresGeneralesDisponibles());
    }

    private void cargarLugaresAccesiblesDisponibles() {
        cargarEnTabla(estController.obtenerLugaresAccesiblesDisponibles());
    }

    private void buscarLugarPorId() {
        String id = txtBuscarId.getText().trim();
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Ingrese un ID para buscar.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }
        List<Lugar> todos = estController.obtenerTodosLosLugares();
        for (Lugar l : todos) {
            if (l.getId().equalsIgnoreCase(id)) {
                modeloTabla.setRowCount(0);
                modeloTabla.addRow(new Object[]{
                        l.getId(),
                        l.getTipo(),
                        l.getEstado(),
                        l.getFechaHora()
                });
                return;
            }
        }
        JOptionPane.showMessageDialog(this,
                "No se encontró un lugar con ese ID.",
                "Sin resultados",
                JOptionPane.INFORMATION_MESSAGE);
    }

    public void refrescar() {
        cargarTodosLosLugares();
    }
}