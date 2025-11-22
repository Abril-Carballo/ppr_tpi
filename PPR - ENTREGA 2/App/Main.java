package App;

import javax.swing.*;
import java.awt.*;
import Controlador.ControladorIngresoEgreso;
import Controlador.ControladorCuenta;
import Controlador.ControladorEstacionamiento;
import Controlador.GestorEstacionamiento;
import Controlador.GestorIngresoEgreso;
import Controlador.GestorCuenta;
import Modelo.IEstacionamiento;
import Vista.VistaPrincipal;

public class Main {

    private static final Color COLOR_PRIMARY = new Color(41, 128, 185);
    private static final Color COLOR_BG = new Color(245, 247, 250);
    private static final Color COLOR_CARD = Color.WHITE;
    private static final Color COLOR_TEXT = new Color(44, 62, 80);
    private static final Color COLOR_BORDER = new Color(220, 223, 230);

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            // Configurar Look and Feel
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }

            GestorEstacionamiento gestorEst = new GestorEstacionamiento();

            int cantGenerales = 20;    
            int cantAccesibles = 5;

            // Crear panel de configuración personalizado
            JPanel panel = new JPanel();
            panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
            panel.setBackground(COLOR_CARD);
            panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

            // Título
            JLabel lblTitulo = new JLabel("Configuración del Estacionamiento");
            lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
            lblTitulo.setForeground(COLOR_PRIMARY);
            lblTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

            // Subtítulo
            JLabel lblSubtitulo = new JLabel("Defina la capacidad inicial del sistema");
            lblSubtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            lblSubtitulo.setForeground(new Color(127, 140, 141));
            lblSubtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

            // Separador
            JSeparator separator = new JSeparator();
            separator.setMaximumSize(new Dimension(400, 10));

            // Panel para lugares generales
            JPanel panelGenerales = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
            panelGenerales.setBackground(COLOR_CARD);
            panelGenerales.setMaximumSize(new Dimension(400, 40));
            
            JLabel lblGenerales = new JLabel("Lugares GENERALES:");
            lblGenerales.setFont(new Font("Segoe UI", Font.BOLD, 13));
            lblGenerales.setForeground(COLOR_TEXT);
            lblGenerales.setPreferredSize(new Dimension(180, 25));
            
            JTextField txtGenerales = new JTextField(10);
            txtGenerales.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            txtGenerales.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_BORDER, 1),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)
            ));
            
            panelGenerales.add(lblGenerales);
            panelGenerales.add(txtGenerales);

            // Panel para lugares accesibles
            JPanel panelAccesibles = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
            panelAccesibles.setBackground(COLOR_CARD);
            panelAccesibles.setMaximumSize(new Dimension(400, 40));
            
            JLabel lblAccesibles = new JLabel("Lugares ACCESIBLES:");
            lblAccesibles.setFont(new Font("Segoe UI", Font.BOLD, 13));
            lblAccesibles.setForeground(COLOR_TEXT);
            lblAccesibles.setPreferredSize(new Dimension(180, 25));
            
            JTextField txtAccesibles = new JTextField(10);
            txtAccesibles.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            txtAccesibles.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_BORDER, 1),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)
            ));
            
            panelAccesibles.add(lblAccesibles);
            panelAccesibles.add(txtAccesibles);

            // Nota informativa
            JLabel lblNota = new JLabel("<html><center>💡 Si no ingresa valores, se usarán<br>los predeterminados (20 generales, 5 accesibles)</center></html>");
            lblNota.setFont(new Font("Segoe UI", Font.ITALIC, 11));
            lblNota.setForeground(new Color(127, 140, 141));
            lblNota.setAlignmentX(Component.CENTER_ALIGNMENT);

            // Agregar componentes al panel principal
            panel.add(lblTitulo);
            panel.add(Box.createVerticalStrut(5));
            panel.add(lblSubtitulo);
            panel.add(Box.createVerticalStrut(15));
            panel.add(separator);
            panel.add(Box.createVerticalStrut(20));
            panel.add(panelGenerales);
            panel.add(Box.createVerticalStrut(10));
            panel.add(panelAccesibles);
            panel.add(Box.createVerticalStrut(20));
            panel.add(lblNota);

            // Mostrar diálogo
            int result = JOptionPane.showConfirmDialog(
                null,
                panel,
                "Sistema de Gestión de Estacionamiento",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
            );

            // Procesar respuesta
            if (result == JOptionPane.OK_OPTION) {
                try {
                    String genStr = txtGenerales.getText().trim();
                    String accStr = txtAccesibles.getText().trim();

                    if (!genStr.isEmpty() && !accStr.isEmpty()) {
                        cantGenerales = Integer.parseInt(genStr);
                        cantAccesibles = Integer.parseInt(accStr);
                    }
                } catch (NumberFormatException e) {
                    // Si hay error, usa valores por defecto
                }
            }

            // Crear estacionamiento según cantidades ingresadas
            IEstacionamiento est = gestorEst.crearEstacionamiento(cantGenerales, cantAccesibles);

            // Gestores
            GestorIngresoEgreso gestorIE = new GestorIngresoEgreso();
            GestorCuenta gestorCuenta = new GestorCuenta();

            // Controladores
            ControladorEstacionamiento estController = new ControladorEstacionamiento(est);
            ControladorIngresoEgreso ingresoEgresoController = new ControladorIngresoEgreso(gestorIE);
            ControladorCuenta cuentaController = new ControladorCuenta(gestorCuenta);

            // Vista principal
            VistaPrincipal vista = new VistaPrincipal(estController, ingresoEgresoController, cuentaController);
            vista.setVisible(true);

        });
    }
}