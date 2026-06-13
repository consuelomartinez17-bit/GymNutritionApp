package ui;

import data.GestorArchivo;
import data.ExportadorExcel;
import logic.CalculadorDieta;
import model.Dieta;
import model.Persona;
import model.RegistroDieta;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.time.LocalDate;

/**
 * Ventana principal de GymNutritionApp.
 * Permite ingresar los datos físicos de la persona, seleccionar nivel de
 * actividad, objetivo y tipo de entrenamiento, y calcular la dieta óptima.
 *
 * @author Consu
 * @version 1.0
 */
public class VentanaPrincipal extends JFrame {

    // ── Colores de la app ─────────────────────────────────────────────────────
    private static final Color COLOR_FONDO       = new Color(245, 245, 250);
    private static final Color COLOR_HEADER      = new Color(63, 55, 160);
    private static final Color COLOR_BOTON_CALC  = new Color(63, 55, 160);
    private static final Color COLOR_BOTON_GUARD = new Color(15, 110, 86);
    private static final Color COLOR_BOTON_HIST  = new Color(153, 60, 29);
    private static final Color COLOR_BOTON_EXCEL = new Color(31, 97, 45);
    private static final Color COLOR_TEXTO_BOTON = Color.WHITE;
    private static final Color COLOR_RESULTADO   = new Color(30, 30, 40);

    // ── Componentes del formulario ────────────────────────────────────────────
    private JTextField txtNombre;
    private JSpinner   spnEdad;
    private JSpinner   spnPeso;
    private JSpinner   spnTalla;
    private JComboBox<String> cmbSexo;
    private JComboBox<String> cmbActividad;
    private JComboBox<String> cmbObjetivo;
    private JComboBox<String> cmbEntrenamiento;

    // ── Área de resultado ─────────────────────────────────────────────────────
    private JTextArea areResultado;

    // ── Botones ───────────────────────────────────────────────────────────────
    private JButton btnCalcular;
    private JButton btnGuardar;
    private JButton btnHistorial;
    private JButton btnExportar;

    // ── Lógica y datos ────────────────────────────────────────────────────────
    private CalculadorDieta calculador;
    private GestorArchivo   gestor;
    private ExportadorExcel exportador;
    private Dieta           ultimaDieta;
    private Persona         ultimaPersona;

    // ── Constructor ───────────────────────────────────────────────────────────

    /**
     * Construye e inicializa la ventana principal de la aplicación.
     */
    public VentanaPrincipal() {
        calculador = new CalculadorDieta();
        gestor     = new GestorArchivo("resources/historial.txt");
        exportador = new ExportadorExcel();
        inicializarVentana();
        construirUI();
        configurarEventos();
    }

    // ── Inicialización de la ventana ──────────────────────────────────────────

    /**
     * Configura las propiedades básicas del JFrame.
     */
    private void inicializarVentana() {
        setTitle("GymNutritionApp — Calculador de Dieta Deportiva");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(COLOR_FONDO);
        setLayout(new BorderLayout(0, 0));
    }

    // ── Construcción de la UI ─────────────────────────────────────────────────

    /**
     * Ensambla todos los paneles y componentes de la interfaz gráfica.
     */
    private void construirUI() {
        add(crearPanelHeader(),    BorderLayout.NORTH);
        add(crearPanelCentral(),   BorderLayout.CENTER);
        add(crearPanelBotones(),   BorderLayout.SOUTH);
    }

    // ── Panel Header ──────────────────────────────────────────────────────────

    /**
     * Crea el panel superior con el título de la aplicación.
     * @return JPanel con el header
     */
    private JPanel crearPanelHeader() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(COLOR_HEADER);
        panel.setBorder(new EmptyBorder(16, 24, 16, 24));

        JLabel lblTitulo = new JLabel("GymNutritionApp");
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 22));
        lblTitulo.setForeground(Color.WHITE);

        JLabel lblSubtitulo = new JLabel("Calculador de dieta deportiva para gym");
        lblSubtitulo.setFont(new Font("SansSerif", Font.PLAIN, 13));
        lblSubtitulo.setForeground(new Color(200, 195, 255));

        JPanel textos = new JPanel(new GridLayout(2, 1));
        textos.setOpaque(false);
        textos.add(lblTitulo);
        textos.add(lblSubtitulo);

        panel.add(textos, BorderLayout.WEST);
        return panel;
    }

    // ── Panel Central ─────────────────────────────────────────────────────────

    /**
     * Crea el panel central dividido en formulario (izquierda) y resultado (derecha).
     * @return JPanel con el contenido principal
     */
    private JPanel crearPanelCentral() {
        JPanel panel = new JPanel(new GridLayout(1, 2, 12, 0));
        panel.setBackground(COLOR_FONDO);
        panel.setBorder(new EmptyBorder(16, 16, 8, 16));

        panel.add(crearPanelFormulario());
        panel.add(crearPanelResultado());

        return panel;
    }

    // ── Panel Formulario ──────────────────────────────────────────────────────

    /**
     * Crea el panel izquierdo con todos los campos de entrada de datos.
     * @return JPanel con el formulario
     */
    private JPanel crearPanelFormulario() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 218, 245), 1),
                new EmptyBorder(16, 16, 16, 16)
        ));

        // ── Datos personales ──────────────────────────────────────────────────
        panel.add(crearSubtitulo("Datos personales"));
        panel.add(Box.createVerticalStrut(8));

        txtNombre = new JTextField();
        panel.add(crearFila("Nombre:", txtNombre));
        panel.add(Box.createVerticalStrut(6));

        spnEdad = new JSpinner(new SpinnerNumberModel(25, 10, 100, 1));
        panel.add(crearFila("Edad (años):", spnEdad));
        panel.add(Box.createVerticalStrut(6));

        spnPeso = new JSpinner(new SpinnerNumberModel(70.0, 30.0, 250.0, 0.5));
        panel.add(crearFila("Peso (kg):", spnPeso));
        panel.add(Box.createVerticalStrut(6));

        spnTalla = new JSpinner(new SpinnerNumberModel(165.0, 100.0, 230.0, 0.5));
        panel.add(crearFila("Talla (cm):", spnTalla));
        panel.add(Box.createVerticalStrut(6));

        cmbSexo = new JComboBox<>(new String[]{"Femenino", "Masculino"});
        panel.add(crearFila("Sexo:", cmbSexo));
        panel.add(Box.createVerticalStrut(16));

        // ── Actividad y objetivo ──────────────────────────────────────────────
        panel.add(crearSubtitulo("Actividad y objetivo"));
        panel.add(Box.createVerticalStrut(8));

        cmbActividad = new JComboBox<>(new String[]{
                "Sedentario", "Ligero", "Moderado", "Intenso", "Muy intenso"
        });
        panel.add(crearFila("Nivel de actividad:", cmbActividad));
        panel.add(Box.createVerticalStrut(6));

        cmbObjetivo = new JComboBox<>(new String[]{
                "Volumen", "Definición", "Mantenimiento"
        });
        panel.add(crearFila("Objetivo:", cmbObjetivo));
        panel.add(Box.createVerticalStrut(6));

        cmbEntrenamiento = new JComboBox<>(new String[]{
                "Fuerza", "Hipertrofia", "Resistencia muscular"
        });
        panel.add(crearFila("Tipo entrenamiento:", cmbEntrenamiento));

        return panel;
    }

    // ── Panel Resultado ───────────────────────────────────────────────────────

    /**
     * Crea el panel derecho donde se muestra el resultado del cálculo.
     * @return JPanel con el área de resultado
     */
    private JPanel crearPanelResultado() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 218, 245), 1),
                new EmptyBorder(16, 16, 16, 16)
        ));

        JLabel lblTitulo = new JLabel("Resultado");
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 14));
        lblTitulo.setForeground(COLOR_HEADER);
        lblTitulo.setBorder(new EmptyBorder(0, 0, 10, 0));

        areResultado = new JTextArea();
        areResultado.setFont(new Font("Monospaced", Font.PLAIN, 12));
        areResultado.setForeground(COLOR_RESULTADO);
        areResultado.setEditable(false);
        areResultado.setLineWrap(true);
        areResultado.setWrapStyleWord(true);
        areResultado.setText("Ingresa tus datos y presiona\n\"Calcular\" para ver tu dieta.");
        areResultado.setBackground(new Color(248, 248, 252));
        areResultado.setBorder(new EmptyBorder(10, 10, 10, 10));

        panel.add(lblTitulo,                         BorderLayout.NORTH);
        panel.add(new JScrollPane(areResultado),     BorderLayout.CENTER);

        return panel;
    }

    // ── Panel Botones ─────────────────────────────────────────────────────────

    /**
     * Crea el panel inferior con los tres botones de acción.
     * @return JPanel con los botones
     */
    private JPanel crearPanelBotones() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 16, 12));
        panel.setBackground(COLOR_FONDO);

        btnCalcular  = crearBoton("⚡ Calcular dieta",   COLOR_BOTON_CALC);
        btnGuardar   = crearBoton("💾 Guardar registro", COLOR_BOTON_GUARD);
        btnHistorial = crearBoton("📋 Ver historial",    COLOR_BOTON_HIST);
        btnExportar  = crearBoton("📊 Exportar a Excel", COLOR_BOTON_EXCEL);

        btnGuardar.setEnabled(false);
        btnExportar.setEnabled(false);

        panel.add(btnCalcular);
        panel.add(btnGuardar);
        panel.add(btnHistorial);
        panel.add(btnExportar);

        return panel;
    }

    // ── Configuración de eventos ──────────────────────────────────────────────

    /**
     * Asigna los listeners a cada botón de la interfaz.
     */
    private void configurarEventos() {
        btnCalcular.addActionListener(e  -> calcular());
        btnGuardar.addActionListener(e   -> guardar());
        btnHistorial.addActionListener(e -> verHistorial());
        btnExportar.addActionListener(e  -> exportarExcel());
    }

    // ── Acciones ──────────────────────────────────────────────────────────────

    /**
     * Lee los datos del formulario, ejecuta el cálculo de TMB, TDEE y macros,
     * y muestra el resultado en el área de texto.
     */
    private void calcular() {
        // ── Validación del nombre ─────────────────────────────────────────────
        String nombre = txtNombre.getText().trim();
        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Por favor ingresa tu nombre antes de calcular.",
                    "Campo requerido", JOptionPane.WARNING_MESSAGE);
            txtNombre.requestFocus();
            return;
        }

        // ── Leer valores del formulario ───────────────────────────────────────
        int    edad             = (int)    spnEdad.getValue();
        double peso             = (double) spnPeso.getValue();
        double talla            = (double) spnTalla.getValue();
        String sexo             = (String) cmbSexo.getSelectedItem();
        String nivelActividad   = (String) cmbActividad.getSelectedItem();
        String objetivo         = (String) cmbObjetivo.getSelectedItem();
        String tipoEntrenamiento= (String) cmbEntrenamiento.getSelectedItem();

        // ── Crear Persona y calcular macros ──────────────────────────────────
        ultimaPersona = new Persona(nombre, edad, peso, talla, sexo);

        double tmb  = calculador.calcularTMB(ultimaPersona);
        double tdee = calculador.calcularTDEE(tmb, nivelActividad);
        ultimaDieta = calculador.calcularMacros(tmb, tdee, objetivo,
                tipoEntrenamiento, ultimaPersona);

        // ── Abrir cuestionario de preferencias alimentarias ───────────────────
        VentanaCuestionario cuestionario = new VentanaCuestionario(this);
        cuestionario.setVisible(true);

        // Si el usuario canceló el cuestionario, no mostramos nada
        if (cuestionario.getPreferencias() == null) {
            return;
        }

        // ── Generar plan de comidas personalizado ─────────────────────────────
        String planComidas = calculador.generarPlanComidas(
                ultimaDieta, cuestionario.getPreferencias());

        // ── Mostrar resultado completo ────────────────────────────────────────
        areResultado.setText(ultimaDieta.toString() + "\n\n" + planComidas);
        areResultado.setCaretPosition(0);
        btnGuardar.setEnabled(true);
        btnExportar.setEnabled(true);
    }

    /**
     * Exporta el último registro calculado a un archivo Excel (.xlsx).
     * Cada registro queda en una hoja separada con formato profesional.
     */
    private void exportarExcel() {
        if (ultimaDieta == null) {
            JOptionPane.showMessageDialog(this,
                    "Primero debes calcular una dieta.",
                    "Sin datos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        RegistroDieta registro = new RegistroDieta(
                LocalDate.now(), ultimaPersona, ultimaDieta);

        try {
            exportador.exportar(registro);
            JOptionPane.showMessageDialog(this,
                    "✅ Exportado correctamente a:\nresources/historial_dietas.xlsx",
                    "Excel generado", JOptionPane.INFORMATION_MESSAGE);
            btnExportar.setEnabled(false);
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this,
                    "Error al exportar: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Guarda el último resultado calculado en el archivo historial.txt.
     * Solo está disponible después de haber calculado una dieta.
     */
    private void guardar() {
        if (ultimaDieta == null) {
            JOptionPane.showMessageDialog(this,
                    "Primero debes calcular una dieta.",
                    "Sin datos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        RegistroDieta registro = new RegistroDieta(
                LocalDate.now(), ultimaPersona, ultimaDieta);

        try {
            gestor.guardarRegistro(registro);
            JOptionPane.showMessageDialog(this,
                    "✅ Registro guardado correctamente en historial.txt",
                    "Guardado", JOptionPane.INFORMATION_MESSAGE);
            btnGuardar.setEnabled(false);
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this,
                    "Error al guardar: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Abre la ventana del historial de registros guardados.
     */
    private void verHistorial() {
        new VentanaHistorial(this, gestor).setVisible(true);
    }

    // ── Métodos auxiliares de UI ──────────────────────────────────────────────

    /**
     * Crea una fila con etiqueta a la izquierda y componente a la derecha.
     * @param etiqueta texto descriptivo del campo
     * @param componente JComponent (JTextField, JSpinner, JComboBox)
     * @return JPanel con la fila lista para agregar al formulario
     */
    private JPanel crearFila(String etiqueta, JComponent componente) {
        JPanel fila = new JPanel(new BorderLayout(8, 0));
        fila.setBackground(Color.WHITE);
        fila.setMaximumSize(new Dimension(Integer.MAX_VALUE, 32));

        JLabel lbl = new JLabel(etiqueta);
        lbl.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lbl.setPreferredSize(new Dimension(140, 24));

        fila.add(lbl,        BorderLayout.WEST);
        fila.add(componente, BorderLayout.CENTER);

        return fila;
    }

    /**
     * Crea un subtítulo de sección dentro del formulario.
     * @param texto texto del subtítulo
     * @return JLabel con estilo de subtítulo
     */
    private JLabel crearSubtitulo(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(new Font("SansSerif", Font.BOLD, 13));
        lbl.setForeground(COLOR_HEADER);
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        return lbl;
    }

    /**
     * Crea un botón con estilo uniforme para la barra inferior.
     * @param texto  texto que muestra el botón
     * @param color  color de fondo del botón
     * @return JButton configurado con el estilo de la app
     */
    private JButton crearBoton(String texto, Color color) {
        JButton btn = new JButton(texto);
        btn.setBackground(color);
        btn.setForeground(COLOR_TEXTO_BOTON);
        btn.setFont(new Font("SansSerif", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(195, 40));
        return btn;
    }
}