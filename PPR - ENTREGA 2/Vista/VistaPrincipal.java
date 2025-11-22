package Vista;

import Controlador.ControladorCuenta;
import Controlador.ControladorEstacionamiento;
import Controlador.ControladorIngresoEgreso;

import javax.swing.*;
import javax.swing.plaf.basic.BasicTabbedPaneUI;
import java.awt.*;

public class VistaPrincipal extends JFrame {

    private VistaUsuariosVehiculos vistaUsuariosVehiculos;
    private VistaCuentas vistaCuentas;
    private VistaEstacionamiento vistaEstacionamiento;
    private VistaIngresosEgresos vistaIngresosEgresos;

    // Paleta de colores moderna
    private static final Color COLOR_PRIMARY = new Color(41, 128, 185);
    private static final Color COLOR_BG = new Color(245, 247, 250);
    private static final Color COLOR_TAB_SELECTED = new Color(52, 152, 219);
    private static final Color COLOR_TAB_HOVER = new Color(189, 195, 199);

    public VistaPrincipal(ControladorEstacionamiento estController,
                          ControladorIngresoEgreso ingresoEgresoController,
                          ControladorCuenta cuentaController) {

        setTitle("Sistema de Gestión de Estacionamiento");
        setSize(1100, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Configurar el Look and Feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Panel principal con fondo
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(COLOR_BG);

        // Crear header
        JPanel header = crearHeader();

        // Crear JTabbedPane personalizado
        JTabbedPane tabs = new JTabbedPane();
        personalizarTabs(tabs);

        // Crear instancias de cada vista
        vistaUsuariosVehiculos = new VistaUsuariosVehiculos(cuentaController);
        vistaCuentas = new VistaCuentas(cuentaController, ingresoEgresoController);
        vistaEstacionamiento = new VistaEstacionamiento(estController);
        vistaIngresosEgresos = new VistaIngresosEgresos(estController, ingresoEgresoController, cuentaController);

        // Agregar pestañas con iconos
        tabs.addTab("Crear cuenta  ", vistaUsuariosVehiculos);
        tabs.addTab("Cuentas y movimientos  ", vistaCuentas);
        tabs.addTab("Estacionamiento  ", vistaEstacionamiento);
        tabs.addTab("Ingresos / Egresos  ", vistaIngresosEgresos);

        // Listener para refrescar vistas
        tabs.addChangeListener(e -> {
            int index = tabs.getSelectedIndex();
            String name = tabs.getTitleAt(index);

            if (name.contains("Cuentas y movimientos")) {
                vistaCuentas.refrescar();
            } 
            else if (name.contains("Estacionamiento")) {
                vistaEstacionamiento.refrescar();
            } 
            else if (name.contains("Ingresos / Egresos")) {
                vistaIngresosEgresos.refrescar();
            }
        });

        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(tabs, BorderLayout.CENTER);

        add(mainPanel);
    }

    private JPanel crearHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(COLOR_PRIMARY);
        header.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JLabel lblTitulo = new JLabel("Sistema de Gestión de Estacionamiento");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitulo.setForeground(Color.WHITE);

        JLabel lblSubtitulo = new JLabel("Administración integral de espacios y cuentas de usuarios de la UTN");
        lblSubtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblSubtitulo.setForeground(new Color(236, 240, 241));

        JPanel textos = new JPanel(new GridLayout(2, 1, 0, 5));
        textos.setOpaque(false);
        textos.add(lblTitulo);
        textos.add(lblSubtitulo);

        header.add(textos, BorderLayout.WEST);

        return header;
    }

    private void personalizarTabs(JTabbedPane tabs) {
        tabs.setFont(new Font("Segoe UI", Font.BOLD, 13));
        tabs.setBackground(COLOR_BG);
        tabs.setForeground(new Color(44, 62, 80));
        
        // Personalizar UI de las pestañas
        tabs.setUI(new BasicTabbedPaneUI() {
            @Override
            protected void installDefaults() {
                super.installDefaults();
                highlight = COLOR_TAB_HOVER;
                lightHighlight = COLOR_TAB_HOVER;
                shadow = new Color(220, 223, 230);
                darkShadow = new Color(189, 195, 199);
                focus = COLOR_TAB_SELECTED;
            }

            @Override
            protected void paintTabBackground(Graphics g, int tabPlacement,
                                            int tabIndex, int x, int y, int w, int h, boolean isSelected) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                if (isSelected) {
                    g2d.setColor(COLOR_TAB_SELECTED);
                } else {
                    g2d.setColor(Color.WHITE);
                }
                
                g2d.fillRoundRect(x, y, w, h, 8, 8);
                
                if (isSelected) {
                    g2d.setColor(COLOR_TAB_SELECTED);
                    g2d.fillRect(x, y + h - 3, w, 3);
                }
            }

            @Override
            protected void paintText(Graphics g, int tabPlacement, Font font,
                                   FontMetrics metrics, int tabIndex, String title,
                                   Rectangle textRect, boolean isSelected) {
                g.setFont(font);
                if (isSelected) {
                    g.setColor(Color.WHITE);
                } else {
                    g.setColor(new Color(44, 62, 80));
                }
                g.drawString(title, textRect.x, textRect.y + metrics.getAscent());
            }

            @Override
            protected int calculateTabHeight(int tabPlacement, int tabIndex, int fontHeight) {
                return 45;
            }

            @Override
            protected int calculateTabWidth(int tabPlacement, int tabIndex, FontMetrics metrics) {
                return super.calculateTabWidth(tabPlacement, tabIndex, metrics) + 20;
            }
        });
    }
}