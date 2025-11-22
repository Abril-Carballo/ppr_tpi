package Vista;

import Controlador.ControladorCuenta;
import Modelo.Cuenta;
import Modelo.Usuario;
import Modelo.Vehiculo;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class VistaUsuariosVehiculos extends JPanel {

    private final ControladorCuenta cuentaController;

    private JTextField txtDniAlta;
    private JTextField txtNombreAlta;
    private JTextField txtApellidoAlta;
    private JTextField txtTelefonoAlta;
    private JTextField txtEmailAlta;

    private JTextField txtPatenteAlta;
    private JTextField txtMarcaAlta;
    private JTextField txtModeloAlta;
    private JTextField txtAseguradoraAlta;

    // Paleta de colores moderna
    private static final Color COLOR_PRIMARY = new Color(41, 128, 185);
    private static final Color COLOR_SUCCESS = new Color(39, 174, 96);
    private static final Color COLOR_INFO = new Color(52, 152, 219);
    private static final Color COLOR_BG = new Color(245, 247, 250);
    private static final Color COLOR_CARD = Color.WHITE;
    private static final Color COLOR_TEXT = new Color(44, 62, 80);
    private static final Color COLOR_BORDER = new Color(220, 223, 230);
    private static final Color COLOR_ACCENT = new Color(155, 89, 182);

    public VistaUsuariosVehiculos(ControladorCuenta cuentaController) {
        this.cuentaController = cuentaController;
        inicializarComponentes();
    }

    private void inicializarComponentes() {
        setLayout(new BorderLayout(15, 15));
        setBackground(COLOR_BG);
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Panel principal con título
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBackground(COLOR_CARD);
        panelPrincipal.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(COLOR_PRIMARY, 2),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        // Título
        JLabel lblTitulo = new JLabel("Crear Nueva Cuenta", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTitulo.setForeground(COLOR_PRIMARY);
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));

        // Panel de formulario
        JPanel formContainer = new JPanel(new GridLayout(1, 2, 20, 0));
        formContainer.setBackground(COLOR_CARD);

        // Panel Usuario
        JPanel panelUsuario = crearPanelSeccion(
            "Datos del Usuario",
            COLOR_INFO
        );

        txtDniAlta = new JTextField(15);
        txtNombreAlta = new JTextField(15);
        txtApellidoAlta = new JTextField(15);
        txtTelefonoAlta = new JTextField(15);
        txtEmailAlta = new JTextField(15);

        personalizarTextField(txtDniAlta);
        personalizarTextField(txtNombreAlta);
        personalizarTextField(txtApellidoAlta);
        personalizarTextField(txtTelefonoAlta);
        personalizarTextField(txtEmailAlta);

        agregarCampo(panelUsuario, "DNI:", txtDniAlta);
        agregarCampo(panelUsuario, "Nombre:", txtNombreAlta);
        agregarCampo(panelUsuario, "Apellido:", txtApellidoAlta);
        agregarCampo(panelUsuario, "Teléfono:", txtTelefonoAlta);
        agregarCampo(panelUsuario, "Email:", txtEmailAlta);

        // Panel Vehículo
        JPanel panelVehiculo = crearPanelSeccion(
            "Datos del Vehículo",
            COLOR_ACCENT
        );

        txtPatenteAlta = new JTextField(15);
        txtMarcaAlta = new JTextField(15);
        txtModeloAlta = new JTextField(15);
        txtAseguradoraAlta = new JTextField(15);

        personalizarTextField(txtPatenteAlta);
        personalizarTextField(txtMarcaAlta);
        personalizarTextField(txtModeloAlta);
        personalizarTextField(txtAseguradoraAlta);

        agregarCampo(panelVehiculo, "Patente:", txtPatenteAlta);
        agregarCampo(panelVehiculo, "Marca:", txtMarcaAlta);
        agregarCampo(panelVehiculo, "Modelo:", txtModeloAlta);
        agregarCampo(panelVehiculo, "Seguro:", txtAseguradoraAlta);

        formContainer.add(panelUsuario);
        formContainer.add(panelVehiculo);

        // Panel inferior con botón
        JPanel abajo = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 15));
        abajo.setBackground(COLOR_CARD);

        JButton btnCrear = crearBoton("Crear Cuenta", COLOR_SUCCESS);
        btnCrear.addActionListener(e -> crearCuenta());
        
        abajo.add(btnCrear);

        // Ensamblar todo
        panelPrincipal.add(lblTitulo, BorderLayout.NORTH);
        panelPrincipal.add(formContainer, BorderLayout.CENTER);
        panelPrincipal.add(abajo, BorderLayout.SOUTH);

        add(panelPrincipal, BorderLayout.CENTER);
    }

    private JPanel crearPanelSeccion(String titulo, Color colorBorde) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(COLOR_CARD);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(colorBorde, 2),
                " " + titulo + " ",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 14),
                colorBorde
            ),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        return panel;
    }

    private void agregarCampo(JPanel panel, String etiqueta, JTextField campo) {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 5, 8, 5);
        gbc.anchor = GridBagConstraints.WEST;

        // Obtener el número de componentes para determinar la fila
        int row = panel.getComponentCount() / 2;

        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0;
        gbc.gridwidth = 1;

        JLabel lbl = new JLabel(etiqueta);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lbl.setForeground(COLOR_TEXT);
        panel.add(lbl, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        panel.add(campo, gbc);
    }

    private JButton crearBoton(String texto, Color color) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setForeground(Color.WHITE);
        btn.setBackground(color);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(12, 30, 12, 30));
        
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
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
    }

    private void crearCuenta() {
        String dniStr = txtDniAlta.getText().trim();
        String nombre = txtNombreAlta.getText().trim();
        String apellido = txtApellidoAlta.getText().trim();
        String telefono = txtTelefonoAlta.getText().trim();
        String email = txtEmailAlta.getText().trim();

        String patente = txtPatenteAlta.getText().trim();
        String marca = txtMarcaAlta.getText().trim();
        String modelo = txtModeloAlta.getText().trim();
        String aseguradora = txtAseguradoraAlta.getText().trim();

        if (dniStr.isEmpty() || nombre.isEmpty() || apellido.isEmpty()
                || telefono.isEmpty() || email.isEmpty()
                || patente.isEmpty() || marca.isEmpty()
                || modelo.isEmpty() || aseguradora.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Todos los campos son obligatorios.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        int dni;
        try {
            dni = Integer.parseInt(dniStr);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "El DNI debe ser numérico.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            Long.parseLong(telefono);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "El teléfono debe ser numérico.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!email.contains("@")) {
            JOptionPane.showMessageDialog(this,
                    "El email debe contener '@'.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            Usuario usuario = new Usuario(dni, nombre, apellido, telefono, email);
            Vehiculo vehiculo = new Vehiculo(aseguradora, modelo, marca, patente);

            Cuenta cuenta = cuentaController.crearCuenta(usuario, vehiculo);

            JOptionPane.showMessageDialog(this,
                    "Cuenta creada Nº " + cuenta.getNumeroCuenta(),
                    "Éxito",
                    JOptionPane.INFORMATION_MESSAGE);

            limpiarCamposAlta();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Error al crear cuenta: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limpiarCamposAlta() {
        txtDniAlta.setText("");
        txtNombreAlta.setText("");
        txtApellidoAlta.setText("");
        txtTelefonoAlta.setText("");
        txtEmailAlta.setText("");
        txtPatenteAlta.setText("");
        txtMarcaAlta.setText("");
        txtModeloAlta.setText("");
        txtAseguradoraAlta.setText("");
    }
}