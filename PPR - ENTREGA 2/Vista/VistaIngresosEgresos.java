package Vista;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.List;

import Controlador.ControladorCuenta;
import Controlador.ControladorEstacionamiento;
import Controlador.ControladorIngresoEgreso;
import Modelo.Cuenta;
import Modelo.IngresoEgreso;
import Modelo.Lugar;

public class VistaIngresosEgresos extends JPanel {

    private final ControladorEstacionamiento estController;
    private final ControladorIngresoEgreso ingresoEgresoController;
    private final ControladorCuenta cuentaController;

    private JComboBox<Cuenta> comboCuentaIngreso;
    private JComboBox<String> comboTipoLugar;
    private JComboBox<Lugar> comboLugarDisponible;
    private JLabel lblPrimerLugarSugerido;
    private JLabel lblMensajeIngreso;

    private JComboBox<Cuenta> comboCuentaEgreso;
    private JLabel lblMensajeEgreso;

    // Paleta de colores moderna
    private static final Color COLOR_PRIMARY = new Color(41, 128, 185);
    private static final Color COLOR_SUCCESS = new Color(39, 174, 96);
    private static final Color COLOR_WARNING = new Color(230, 126, 34);
    private static final Color COLOR_DANGER = new Color(231, 76, 60);
    private static final Color COLOR_INFO = new Color(52, 152, 219);
    private static final Color COLOR_BG = new Color(245, 247, 250);
    private static final Color COLOR_CARD = Color.WHITE;
    private static final Color COLOR_TEXT = new Color(44, 62, 80);
    private static final Color COLOR_TEXT_LIGHT = new Color(127, 140, 141);
    private static final Color COLOR_BORDER = new Color(220, 223, 230);

    public VistaIngresosEgresos(ControladorEstacionamiento estController,
                                ControladorIngresoEgreso ingresoEgresoController,
                                ControladorCuenta cuentaController) {
        this.estController = estController;
        this.ingresoEgresoController = ingresoEgresoController;
        this.cuentaController = cuentaController;
        inicializarComponentes();
        cargarCuentas();
        actualizarLugaresDisponibles();
    }

    private void inicializarComponentes() {
        setLayout(new BorderLayout(15, 15));
        setBackground(COLOR_BG);
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Panel de ingreso
        JPanel panelIngreso = new JPanel(new GridBagLayout());
        panelIngreso.setBackground(COLOR_CARD);
        panelIngreso.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(COLOR_SUCCESS, 2),
                " Registrar Ingreso ",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 15),
                COLOR_SUCCESS
            ),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;

        comboCuentaIngreso = new JComboBox<>();
        comboCuentaIngreso.setRenderer(new CuentaComboRenderer());
        personalizarComboBox(comboCuentaIngreso);

        comboTipoLugar = new JComboBox<>(new String[]{"GENERAL", "ACCESIBLE"});
        personalizarComboBox(comboTipoLugar);

        comboLugarDisponible = new JComboBox<>();
        personalizarComboBox(comboLugarDisponible);

        lblPrimerLugarSugerido = new JLabel("-");
        lblPrimerLugarSugerido.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblPrimerLugarSugerido.setForeground(COLOR_SUCCESS);
        lblPrimerLugarSugerido.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(COLOR_BORDER, 1),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        lblPrimerLugarSugerido.setOpaque(true);
        lblPrimerLugarSugerido.setBackground(new Color(236, 253, 245));

        lblMensajeIngreso = new JLabel(" ");
        lblMensajeIngreso.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        lblMensajeIngreso.setForeground(COLOR_DANGER);

        comboTipoLugar.addActionListener(e -> actualizarLugaresDisponibles());

        int row = 0;
        agregarCampoIngreso(panelIngreso, gbc, "Cuenta:", comboCuentaIngreso, row++);
        agregarCampoIngreso(panelIngreso, gbc, "Tipo de lugar:", comboTipoLugar, row++);
        agregarCampoIngreso(panelIngreso, gbc, "Lugar disponible:", comboLugarDisponible, row++);
        agregarCampoIngreso(panelIngreso, gbc, "Lugar sugerido:", lblPrimerLugarSugerido, row++);

        JButton btnRegistrarIngreso = crearBoton("Registrar Ingreso", COLOR_SUCCESS);
        btnRegistrarIngreso.addActionListener(e -> registrarIngreso());

        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(20, 10, 10, 10);
        panelIngreso.add(btnRegistrarIngreso, gbc);

        gbc.gridy = row + 1;
        gbc.insets = new Insets(10, 10, 10, 10);
        panelIngreso.add(lblMensajeIngreso, gbc);

        // Panel de egreso (más compacto)
        JPanel panelEgreso = new JPanel(new GridBagLayout());
        panelEgreso.setBackground(COLOR_CARD);
        panelEgreso.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(COLOR_DANGER, 2),
                " Registrar Egreso ",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 15),
                COLOR_DANGER
            ),
            BorderFactory.createEmptyBorder(15, 20, 15, 20)
        ));

        GridBagConstraints gbcEgreso = new GridBagConstraints();
        gbcEgreso.fill = GridBagConstraints.HORIZONTAL;
        gbcEgreso.insets = new Insets(8, 10, 8, 10);
        gbcEgreso.anchor = GridBagConstraints.WEST;

        comboCuentaEgreso = new JComboBox<>();
        comboCuentaEgreso.setRenderer(new CuentaComboRenderer());
        personalizarComboBox(comboCuentaEgreso);

        lblMensajeEgreso = new JLabel(" ");
        lblMensajeEgreso.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        lblMensajeEgreso.setForeground(COLOR_DANGER);

        int rowEgreso = 0;
        agregarCampoIngreso(panelEgreso, gbcEgreso, "Cuenta:", comboCuentaEgreso, rowEgreso++);

        JButton btnRegistrarEgreso = crearBoton("Registrar Egreso", COLOR_DANGER);
        btnRegistrarEgreso.addActionListener(e -> registrarEgreso());

        gbcEgreso.gridx = 0;
        gbcEgreso.gridy = rowEgreso;
        gbcEgreso.gridwidth = 2;
        gbcEgreso.insets = new Insets(15, 10, 8, 10);
        panelEgreso.add(btnRegistrarEgreso, gbcEgreso);

        gbcEgreso.gridy = rowEgreso + 1;
        gbcEgreso.insets = new Insets(8, 10, 8, 10);
        panelEgreso.add(lblMensajeEgreso, gbcEgreso);

        // Contenedor central con distribución 75%-25%
        JPanel centro = new JPanel(new GridBagLayout());
        centro.setBackground(COLOR_BG);
        
        GridBagConstraints gbcCentro = new GridBagConstraints();
        gbcCentro.fill = GridBagConstraints.BOTH;
        gbcCentro.gridx = 0;
        gbcCentro.weightx = 1.0;
        
        // Panel de ingreso: 75% del espacio
        gbcCentro.gridy = 0;
        gbcCentro.weighty = 0.75;
        gbcCentro.insets = new Insets(0, 0, 10, 0);
        centro.add(panelIngreso, gbcCentro);
        
        // Panel de egreso: 25% del espacio
        gbcCentro.gridy = 1;
        gbcCentro.weighty = 0.25;
        gbcCentro.insets = new Insets(0, 0, 0, 0);
        centro.add(panelEgreso, gbcCentro);

        add(centro, BorderLayout.CENTER);
    }

    private void agregarCampoIngreso(JPanel panel, GridBagConstraints gbc, String etiqueta, Component campo, int row) {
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
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setForeground(Color.WHITE);
        btn.setBackground(color);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(12, 25, 12, 25));
        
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

    private void personalizarComboBox(JComboBox<?> combo) {
        combo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        combo.setBackground(Color.WHITE);
        combo.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(COLOR_BORDER, 1),
            BorderFactory.createEmptyBorder(5, 8, 5, 8)
        ));
        combo.setPreferredSize(new Dimension(250, 35));
    }

    private void cargarCuentas() {
        comboCuentaIngreso.removeAllItems();
        comboCuentaEgreso.removeAllItems();
        List<Cuenta> cuentas = cuentaController.obtenerCuentas();
        for (Cuenta c : cuentas) {
            comboCuentaIngreso.addItem(c);
            comboCuentaEgreso.addItem(c);
        }
    }

    private void actualizarLugaresDisponibles() {
        comboLugarDisponible.removeAllItems();
        
        if (estController.obtenerLugaresDisponibles().isEmpty()) {
            lblPrimerLugarSugerido.setText("No hay lugares disponibles");
            lblPrimerLugarSugerido.setBackground(new Color(255, 243, 243));
            lblPrimerLugarSugerido.setForeground(COLOR_DANGER);
            lblMensajeIngreso.setText("ESTACIONAMIENTO LLENO - No se puede registrar ingreso");
            return;
        }

        List<Lugar> lugares;
        String tipoSeleccionado = (String) comboTipoLugar.getSelectedItem();
        if ("ACCESIBLE".equals(tipoSeleccionado)) {
            lugares = estController.obtenerLugaresAccesiblesDisponibles();
        } else {
            lugares = estController.obtenerLugaresGeneralesDisponibles();
        }

        if (lugares.isEmpty()) {
            lblPrimerLugarSugerido.setText("No hay lugares disponibles para ese tipo");
            lblPrimerLugarSugerido.setBackground(new Color(255, 243, 205));
            lblPrimerLugarSugerido.setForeground(COLOR_WARNING);
        } else {
            Lugar primero = lugares.get(0);
            lblPrimerLugarSugerido.setText(primero.getId());
            lblPrimerLugarSugerido.setBackground(new Color(236, 253, 245));
            lblPrimerLugarSugerido.setForeground(COLOR_SUCCESS);
            for (Lugar l : lugares) {
                comboLugarDisponible.addItem(l);
            }
        }
    }

    private boolean tieneIngresoPendiente(Cuenta cuenta) {
        List<IngresoEgreso> movimientos = ingresoEgresoController.obtenerMovimientosPorCuenta(cuenta);
        int ingresos = 0;
        int egresos = 0;
        for (IngresoEgreso mov : movimientos) {
            if ("Ingreso".equalsIgnoreCase(mov.getTipoMovimiento())) {
                ingresos++;
            } else if ("Egreso".equalsIgnoreCase(mov.getTipoMovimiento())) {
                egresos++;
            }
        }
        return ingresos > egresos;
    }

    private void registrarIngreso() {
        Cuenta cuenta = (Cuenta) comboCuentaIngreso.getSelectedItem();

        if (estController.obtenerLugaresDisponibles().isEmpty()) {
            lblMensajeIngreso.setText("Estacionamiento lleno. No se puede registrar ingreso.");
            JOptionPane.showMessageDialog(
                    this,
                    "No hay más lugares disponibles en el estacionamiento.",
                    "Estacionamiento lleno",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        Lugar lugar = (Lugar) comboLugarDisponible.getSelectedItem();

        if (cuenta == null || lugar == null) {
            lblMensajeIngreso.setText("Seleccione cuenta y lugar.");
            return;
        }

        if (tieneIngresoPendiente(cuenta)) {
            lblMensajeIngreso.setText("La cuenta ya tiene un ingreso, debe egresar para registrar otro.");
            return;
        }

        String mensaje = ingresoEgresoController.registrarIngreso(cuenta, lugar);
        lblMensajeIngreso.setText(mensaje);
        lblMensajeIngreso.setForeground(COLOR_SUCCESS);

        // Mostrar diálogo de confirmación igual que en egreso
        JOptionPane.showMessageDialog(
                this,
                mensaje,
                "Ingreso registrado",
                JOptionPane.INFORMATION_MESSAGE
        );

        actualizarLugaresDisponibles();
    }

    private Lugar obtenerLugarIngresoPendiente(Cuenta cuenta) {
        List<IngresoEgreso> movimientos = ingresoEgresoController.obtenerMovimientosPorCuenta(cuenta);
        for (int i = movimientos.size() - 1; i >= 0; i--) {
            IngresoEgreso mov = movimientos.get(i);
            if ("Ingreso".equalsIgnoreCase(mov.getTipoMovimiento())) {
                return mov.getLugar();
            }
        }
        return null;
    }

    private void registrarEgreso() {
        Cuenta cuenta = (Cuenta) comboCuentaEgreso.getSelectedItem();
        if (cuenta == null) {
            lblMensajeEgreso.setText("Seleccione una cuenta.");
            return;
        }

        if (!tieneIngresoPendiente(cuenta)) {
            lblMensajeEgreso.setText("La cuenta no tiene ingresos pendientes.");
            return;
        }

        Lugar lugar = obtenerLugarIngresoPendiente(cuenta);
        if (lugar == null) {
            lblMensajeEgreso.setText("No se encontró el lugar del ingreso pendiente.");
            return;
        }

        String mensaje = ingresoEgresoController.registrarEgreso(cuenta, lugar);
        lblMensajeEgreso.setText(mensaje);
        lblMensajeEgreso.setForeground(COLOR_SUCCESS);

        actualizarLugaresDisponibles();
    }

    public void refrescar() {
        cargarCuentas();
        actualizarLugaresDisponibles();
    }

    private static class CuentaComboRenderer extends DefaultListCellRenderer {
        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value,
                                                    int index, boolean isSelected,
                                                    boolean cellHasFocus) {

            super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);

            if (value instanceof Cuenta c) {
                setText("Cuenta Nº " + c.getNumeroCuenta());
                setFont(new Font("Segoe UI", Font.PLAIN, 13));
            }
            return this;
        }
    }
}