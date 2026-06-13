package ui;

import data.GestorArchivo;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

/**
 * Diálogo modal que muestra el historial completo de dietas guardadas.
 * Se abre desde VentanaPrincipal al presionar "Ver historial".
 *
 * @author Consu
 * @version 1.0
 */
public class VentanaHistorial extends JDialog {

    // ── Componentes ───────────────────────────────────────────────────────────
    private JTextArea txaHistorial;
    private JButton   btnCerrar;
    private JButton   btnLimpiar;

    // ── Dependencia ───────────────────────────────────────────────────────────
    private GestorArchivo gestor;

    // ── Constructor ───────────────────────────────────────────────────────────

    /**
     * Construye el diálogo del historial.
     *
     * @param owner  ventana padre (VentanaPrincipal)
     * @param gestor instancia de GestorArchivo para leer el historial
     */
    public VentanaHistorial(JFrame owner, GestorArchivo gestor) {
        super(owner, "Historial de registros", true);
        this.gestor = gestor;
        inicializarVentana();
        construirUI();
        cargarHistorial();
    }

    // ── Inicialización ────────────────────────────────────────────────────────

    /**
     * Configura las propiedades básicas del JDialog.
     */
    private void inicializarVentana() {
        setSize(560, 500);
        setLocationRelativeTo(getOwner());
        setResizable(false);
        setLayout(new BorderLayout(0, 0));
        getContentPane().setBackground(new Color(245, 245, 250));
    }

    // ── Construcción de UI ────────────────────────────────────────────────────

    /**
     * Ensambla los componentes del diálogo.
     */
    private void construirUI() {
        add(crearPanelHeader(),  BorderLayout.NORTH);
        add(crearPanelContenido(), BorderLayout.CENTER);
        add(crearPanelBotones(), BorderLayout.SOUTH);
    }

    /**
     * Crea el header del diálogo con el título.
     * @return JPanel con el header
     */
    private JPanel crearPanelHeader() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(153, 60, 29));
        panel.setBorder(new EmptyBorder(12, 20, 12, 20));

        JLabel lbl = new JLabel("📋  Historial de dietas guardadas");
        lbl.setFont(new Font("SansSerif", Font.BOLD, 15));
        lbl.setForeground(Color.WHITE);
        panel.add(lbl, BorderLayout.WEST);

        return panel;
    }

    /**
     * Crea el panel central con el JTextArea dentro de un JScrollPane.
     * @return JPanel con el área de texto
     */
    private JPanel crearPanelContenido() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(new EmptyBorder(12, 12, 4, 12));
        panel.setBackground(new Color(245, 245, 250));

        txaHistorial = new JTextArea();
        txaHistorial.setFont(new Font("Monospaced", Font.PLAIN, 11));
        txaHistorial.setEditable(false);
        txaHistorial.setLineWrap(true);
        txaHistorial.setWrapStyleWord(true);
        txaHistorial.setBackground(Color.WHITE);
        txaHistorial.setBorder(new EmptyBorder(8, 8, 8, 8));

        JScrollPane scroll = new JScrollPane(txaHistorial);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(220, 218, 245), 1));

        panel.add(scroll, BorderLayout.CENTER);
        return panel;
    }

    /**
     * Crea el panel inferior con los botones de acción.
     * @return JPanel con los botones
     */
    private JPanel crearPanelBotones() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 10));
        panel.setBackground(new Color(245, 245, 250));

        btnCerrar  = crearBoton("Cerrar",           new Color(100, 100, 110));
        btnLimpiar = crearBoton("🗑 Limpiar historial", new Color(180, 50, 30));

        btnCerrar.addActionListener(e  -> dispose());
        btnLimpiar.addActionListener(e -> limpiarHistorial());

        panel.add(btnLimpiar);
        panel.add(btnCerrar);

        return panel;
    }

    // ── Acciones ──────────────────────────────────────────────────────────────

    /**
     * Carga el contenido del historial desde el archivo y lo muestra en el JTextArea.
     */
    private void cargarHistorial() {
        txaHistorial.setText(gestor.historialComoTexto());
        txaHistorial.setCaretPosition(0); // scroll al inicio
    }

    /**
     * Pide confirmación al usuario y limpia el historial si acepta.
     * Recarga el área de texto después de limpiar.
     */
    private void limpiarHistorial() {
        int respuesta = JOptionPane.showConfirmDialog(this,
                "¿Estás segura de que quieres borrar todo el historial?\n" +
                        "Esta acción no se puede deshacer.",
                "Confirmar borrado",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

        if (respuesta == JOptionPane.YES_OPTION) {
            // Sobreescribir el archivo con contenido vacío
            try (java.io.BufferedWriter bw = new java.io.BufferedWriter(
                    new java.io.FileWriter(gestor.getRutaArchivo(), false))) {
                bw.write("");
            } catch (java.io.IOException ex) {
                JOptionPane.showMessageDialog(this,
                        "Error al limpiar el historial: " + ex.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            cargarHistorial();
            JOptionPane.showMessageDialog(this,
                    "Historial eliminado correctamente.",
                    "Listo", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    // ── Método auxiliar ───────────────────────────────────────────────────────

    /**
     * Crea un botón con estilo uniforme para el diálogo.
     * @param texto texto del botón
     * @param color color de fondo
     * @return JButton configurado
     */
    private JButton crearBoton(String texto, Color color) {
        JButton btn = new JButton(texto);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("SansSerif", Font.BOLD, 12));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(180, 36));
        return btn;
    }
}
