package ui;

import model.PreferenciasAlimentarias;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

/**
 * Diálogo modal que presenta un cuestionario de preferencias alimentarias
 * al usuario antes de mostrar el plan de comidas personalizado.
 * Se abre automáticamente después de calcular los macros.
 *
 * @author Consu
 * @version 1.0
 */
public class VentanaCuestionario extends JDialog {

    // ── Colores ───────────────────────────────────────────────────────────────
    private static final Color COLOR_HEADER   = new Color(63, 55, 160);
    private static final Color COLOR_PROTEINA = new Color(15, 110, 86);
    private static final Color COLOR_CARBO    = new Color(133, 79, 11);
    private static final Color COLOR_EXCLUIDO = new Color(153, 60, 29);
    private static final Color COLOR_FONDO    = new Color(245, 245, 250);

    // ── Checkboxes proteínas ──────────────────────────────────────────────────
    private JCheckBox chkPollo;
    private JCheckBox chkCarneRes;
    private JCheckBox chkHuevoEntero;
    private JCheckBox chkClaraHuevo;
    private JCheckBox chkCerdoMagro;
    private JCheckBox chkSalmon;
    private JCheckBox chkAtun;
    private JCheckBox chkPavo;
    private JCheckBox chkQuesoCottage;
    private JCheckBox chkJamonPavo;
    private JCheckBox chkYogurGriego;
    private JCheckBox chkWhey;
    private JCheckBox chkSardinas;
    private JCheckBox chkTofu;
    private JCheckBox chkCamarones;

    // ── Checkboxes carbohidratos ──────────────────────────────────────────────
    private JCheckBox chkArrozBlanco;
    private JCheckBox chkArrozIntegral;
    private JCheckBox chkPapa;
    private JCheckBox chkCamote;
    private JCheckBox chkAvena;
    private JCheckBox chkPanIntegral;
    private JCheckBox chkFruta;
    private JCheckBox chkLegumbres;
    private JCheckBox chkQuinoa;
    private JCheckBox chkTortillaMaiz;
    private JCheckBox chkArrozColiflor;
    private JCheckBox chkPlatanoVerde;
    private JCheckBox chkGalletasArroz;

    // ── Checkboxes excluidos ──────────────────────────────────────────────────
    private JCheckBox chkExGluten;
    private JCheckBox chkExLactosa;
    private JCheckBox chkExHuevo;
    private JCheckBox chkExCerdo;
    private JCheckBox chkExMariscos;
    private JCheckBox chkExPescado;
    private JTextField txtOtroExcluido;

    // ── Botones ───────────────────────────────────────────────────────────────
    private JButton btnVerDieta;
    private JButton btnCancelar;

    // ── Resultado ─────────────────────────────────────────────────────────────

    /** Preferencias construidas al confirmar el cuestionario. null si se canceló. */
    private PreferenciasAlimentarias preferencias;

    // ── Constructor ───────────────────────────────────────────────────────────

    /**
     * Construye el diálogo del cuestionario alimentario.
     *
     * @param owner ventana padre (VentanaPrincipal)
     */
    public VentanaCuestionario(JFrame owner) {
        super(owner, "Cuestionario de preferencias alimentarias", true);
        inicializarVentana();
        construirUI();
        configurarEventos();
    }

    // ── Inicialización ────────────────────────────────────────────────────────

    /**
     * Configura las propiedades básicas del JDialog.
     */
    private void inicializarVentana() {
        setSize(620, 580);
        setLocationRelativeTo(getOwner());
        setResizable(false);
        setLayout(new BorderLayout(0, 0));
        getContentPane().setBackground(COLOR_FONDO);
    }

    // ── Construcción de UI ────────────────────────────────────────────────────

    /**
     * Ensambla todos los paneles del diálogo.
     */
    private void construirUI() {
        add(crearPanelHeader(),    BorderLayout.NORTH);
        add(crearPanelContenido(), BorderLayout.CENTER);
        add(crearPanelBotones(),   BorderLayout.SOUTH);
    }

    /**
     * Crea el header con el título del cuestionario.
     * @return JPanel con el header
     */
    private JPanel crearPanelHeader() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(COLOR_HEADER);
        panel.setBorder(new EmptyBorder(14, 20, 14, 20));

        JLabel lblTitulo = new JLabel("🥗  Personaliza tu plan de comidas");
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 15));
        lblTitulo.setForeground(Color.WHITE);

        JLabel lblSub = new JLabel("Selecciona los alimentos que formarán parte de tu dieta");
        lblSub.setFont(new Font("SansSerif", Font.PLAIN, 11));
        lblSub.setForeground(new Color(200, 195, 255));

        JPanel textos = new JPanel(new GridLayout(2, 1, 0, 2));
        textos.setOpaque(false);
        textos.add(lblTitulo);
        textos.add(lblSub);

        panel.add(textos, BorderLayout.WEST);
        return panel;
    }

    /**
     * Crea el panel central con scroll que contiene las tres secciones
     * del cuestionario: proteínas, carbohidratos y exclusiones.
     * @return JPanel con el contenido scrolleable
     */
    private JPanel crearPanelContenido() {
        JPanel contenedor = new JPanel();
        contenedor.setLayout(new BoxLayout(contenedor, BoxLayout.Y_AXIS));
        contenedor.setBackground(COLOR_FONDO);
        contenedor.setBorder(new EmptyBorder(12, 16, 12, 16));

        contenedor.add(crearSeccionProteinas());
        contenedor.add(Box.createVerticalStrut(12));
        contenedor.add(crearSeccionCarbohidratos());
        contenedor.add(Box.createVerticalStrut(12));
        contenedor.add(crearSeccionExcluidos());

        JScrollPane scroll = new JScrollPane(contenedor);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(12);

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(COLOR_FONDO);
        wrapper.add(scroll, BorderLayout.CENTER);
        return wrapper;
    }

    // ── Sección Proteínas ─────────────────────────────────────────────────────

    /**
     * Crea la sección de checkboxes para fuentes de proteína.
     * @return JPanel con los checkboxes de proteínas
     */
    private JPanel crearSeccionProteinas() {
        JPanel panel = crearPanelSeccion("🥩  Fuentes de proteína", COLOR_PROTEINA);

        chkPollo       = new JCheckBox("Pechuga de pollo");
        chkCarneRes    = new JCheckBox("Carne magra de res");
        chkHuevoEntero = new JCheckBox("Huevo entero");
        chkClaraHuevo  = new JCheckBox("Clara de huevo");
        chkCerdoMagro  = new JCheckBox("Cerdo magro");
        chkSalmon      = new JCheckBox("Salmón");
        chkAtun        = new JCheckBox("Atún en agua");
        chkPavo        = new JCheckBox("Pavo");
        chkQuesoCottage= new JCheckBox("Queso cottage");
        chkJamonPavo   = new JCheckBox("Jamón de pavo");
        chkYogurGriego = new JCheckBox("Yogur griego natural");
        chkWhey        = new JCheckBox("Proteína en polvo / Whey");
        chkSardinas    = new JCheckBox("Sardinas en agua");
        chkTofu        = new JCheckBox("Tofu firme");
        chkCamarones   = new JCheckBox("Camarones / Langostinos");

        // Marcar los más comunes por defecto
        chkPollo.setSelected(true);
        chkHuevoEntero.setSelected(true);
        chkAtun.setSelected(true);

        JPanel grid = crearGridCheckboxes(new JCheckBox[]{
                chkPollo, chkCarneRes, chkHuevoEntero, chkClaraHuevo,
                chkCerdoMagro, chkSalmon, chkAtun, chkPavo,
                chkQuesoCottage, chkJamonPavo, chkYogurGriego, chkWhey,
                chkSardinas, chkTofu, chkCamarones
        });

        panel.add(grid, BorderLayout.CENTER);
        return panel;
    }

    // ── Sección Carbohidratos ─────────────────────────────────────────────────

    /**
     * Crea la sección de checkboxes para fuentes de carbohidratos.
     * @return JPanel con los checkboxes de carbohidratos
     */
    private JPanel crearSeccionCarbohidratos() {
        JPanel panel = crearPanelSeccion("🍚  Fuentes de carbohidratos", COLOR_CARBO);

        chkArrozBlanco   = new JCheckBox("Arroz blanco");
        chkArrozIntegral = new JCheckBox("Arroz integral");
        chkPapa          = new JCheckBox("Papa cocida");
        chkCamote        = new JCheckBox("Camote");
        chkAvena         = new JCheckBox("Avena");
        chkPanIntegral   = new JCheckBox("Pan integral");
        chkFruta         = new JCheckBox("Fruta (plátano / manzana)");
        chkLegumbres     = new JCheckBox("Legumbres (lentejas / garbanzos)");
        chkQuinoa        = new JCheckBox("Quinoa cocida");
        chkTortillaMaiz  = new JCheckBox("Tortilla de maíz");
        chkArrozColiflor = new JCheckBox("Arroz de coliflor");
        chkPlatanoVerde  = new JCheckBox("Plátano verde cocido");
        chkGalletasArroz = new JCheckBox("Galletas de arroz");

        // Marcar los más comunes por defecto
        chkArrozBlanco.setSelected(true);
        chkAvena.setSelected(true);
        chkFruta.setSelected(true);

        JPanel grid = crearGridCheckboxes(new JCheckBox[]{
                chkArrozBlanco, chkArrozIntegral, chkPapa, chkCamote,
                chkAvena, chkPanIntegral, chkFruta, chkLegumbres,
                chkQuinoa, chkTortillaMaiz, chkArrozColiflor,
                chkPlatanoVerde, chkGalletasArroz
        });

        panel.add(grid, BorderLayout.CENTER);
        return panel;
    }

    // ── Sección Excluidos ─────────────────────────────────────────────────────

    /**
     * Crea la sección de intolerancias y alimentos que el usuario no consume.
     * Incluye un campo de texto libre para "otro".
     * @return JPanel con los checkboxes de exclusiones
     */
    private JPanel crearSeccionExcluidos() {
        JPanel panel = crearPanelSeccion("🚫  No consumo / Intolerancias", COLOR_EXCLUIDO);

        chkExGluten   = new JCheckBox("Gluten");
        chkExLactosa  = new JCheckBox("Lactosa");
        chkExHuevo    = new JCheckBox("Huevo");
        chkExCerdo    = new JCheckBox("Cerdo");
        chkExMariscos = new JCheckBox("Mariscos");
        chkExPescado  = new JCheckBox("Pescado / Atún");

        JPanel grid = crearGridCheckboxes(new JCheckBox[]{
                chkExGluten, chkExLactosa, chkExHuevo,
                chkExCerdo, chkExMariscos, chkExPescado
        });

        // Campo libre "otro"
        JPanel filaOtro = new JPanel(new BorderLayout(8, 0));
        filaOtro.setBackground(Color.WHITE);
        filaOtro.setBorder(new EmptyBorder(6, 0, 0, 0));

        JLabel lblOtro = new JLabel("Otro:");
        lblOtro.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblOtro.setPreferredSize(new Dimension(50, 24));

        txtOtroExcluido = new JTextField();
        txtOtroExcluido.setFont(new Font("SansSerif", Font.PLAIN, 12));
        txtOtroExcluido.setToolTipText("Escribe aquí cualquier otro alimento que no consumes");

        filaOtro.add(lblOtro,          BorderLayout.WEST);
        filaOtro.add(txtOtroExcluido,  BorderLayout.CENTER);

        JPanel contenido = new JPanel();
        contenido.setLayout(new BoxLayout(contenido, BoxLayout.Y_AXIS));
        contenido.setBackground(Color.WHITE);
        contenido.add(grid);
        contenido.add(filaOtro);

        panel.add(contenido, BorderLayout.CENTER);
        return panel;
    }

    // ── Panel de botones ──────────────────────────────────────────────────────

    /**
     * Crea el panel inferior con los botones de acción.
     * @return JPanel con los botones
     */
    private JPanel crearPanelBotones() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 16, 12));
        panel.setBackground(COLOR_FONDO);

        btnVerDieta  = crearBoton("✅  Ver mi plan de comidas", COLOR_PROTEINA, 220);
        btnCancelar  = crearBoton("Cancelar",                   new Color(120, 120, 130), 110);

        panel.add(btnVerDieta);
        panel.add(btnCancelar);
        return panel;
    }

    // ── Eventos ───────────────────────────────────────────────────────────────

    /**
     * Asigna los listeners a los botones del diálogo.
     */
    private void configurarEventos() {
        btnVerDieta.addActionListener(e  -> confirmar());
        btnCancelar.addActionListener(e  -> dispose());
    }

    /**
     * Valida que el usuario haya elegido al menos una proteína y un carbohidrato,
     * luego construye el objeto PreferenciasAlimentarias y cierra el diálogo.
     */
    private void confirmar() {

        // ── Validación: al menos una proteína ────────────────────────────────
        boolean algunaProteina =
                chkPollo.isSelected()        || chkCarneRes.isSelected()    ||
                        chkHuevoEntero.isSelected()  || chkClaraHuevo.isSelected()  ||
                        chkCerdoMagro.isSelected()   || chkSalmon.isSelected()      ||
                        chkAtun.isSelected()         || chkPavo.isSelected()        ||
                        chkQuesoCottage.isSelected() || chkJamonPavo.isSelected()   ||
                        chkYogurGriego.isSelected()  || chkWhey.isSelected()        ||
                        chkSardinas.isSelected()     || chkTofu.isSelected()        ||
                        chkCamarones.isSelected();

        if (!algunaProteina) {
            JOptionPane.showMessageDialog(this,
                    "Debes seleccionar al menos una fuente de proteína.",
                    "Campo requerido", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // ── Validación: al menos un carbohidrato ─────────────────────────────
        boolean algunCarbo =
                chkArrozBlanco.isSelected()   || chkArrozIntegral.isSelected() ||
                        chkPapa.isSelected()          || chkCamote.isSelected()        ||
                        chkAvena.isSelected()         || chkPanIntegral.isSelected()   ||
                        chkFruta.isSelected()         || chkLegumbres.isSelected()     ||
                        chkQuinoa.isSelected()        || chkTortillaMaiz.isSelected()  ||
                        chkArrozColiflor.isSelected() || chkPlatanoVerde.isSelected()  ||
                        chkGalletasArroz.isSelected();

        if (!algunCarbo) {
            JOptionPane.showMessageDialog(this,
                    "Debes seleccionar al menos una fuente de carbohidratos.",
                    "Campo requerido", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // ── Construir PreferenciasAlimentarias ───────────────────────────────
        preferencias = new PreferenciasAlimentarias();

        // Proteínas seleccionadas
        if (chkPollo.isSelected())        preferencias.agregarProteina("Pechuga de pollo");
        if (chkCarneRes.isSelected())     preferencias.agregarProteina("Carne magra de res");
        if (chkHuevoEntero.isSelected())  preferencias.agregarProteina("Huevo entero");
        if (chkClaraHuevo.isSelected())   preferencias.agregarProteina("Clara de huevo");
        if (chkCerdoMagro.isSelected())   preferencias.agregarProteina("Cerdo magro");
        if (chkSalmon.isSelected())       preferencias.agregarProteina("Salmón");
        if (chkAtun.isSelected())         preferencias.agregarProteina("Atún en agua");
        if (chkPavo.isSelected())         preferencias.agregarProteina("Pavo");
        if (chkQuesoCottage.isSelected()) preferencias.agregarProteina("Queso cottage");
        if (chkJamonPavo.isSelected())    preferencias.agregarProteina("Jamón de pavo");
        if (chkYogurGriego.isSelected())  preferencias.agregarProteina("Yogur griego natural");
        if (chkWhey.isSelected())         preferencias.agregarProteina("Proteína en polvo");
        if (chkSardinas.isSelected())     preferencias.agregarProteina("Sardinas en agua");
        if (chkTofu.isSelected())         preferencias.agregarProteina("Tofu firme");
        if (chkCamarones.isSelected())    preferencias.agregarProteina("Camarones");

        // Carbohidratos seleccionados
        if (chkArrozBlanco.isSelected())   preferencias.agregarCarbohidrato("Arroz blanco");
        if (chkArrozIntegral.isSelected()) preferencias.agregarCarbohidrato("Arroz integral");
        if (chkPapa.isSelected())          preferencias.agregarCarbohidrato("Papa cocida");
        if (chkCamote.isSelected())        preferencias.agregarCarbohidrato("Camote");
        if (chkAvena.isSelected())         preferencias.agregarCarbohidrato("Avena");
        if (chkPanIntegral.isSelected())   preferencias.agregarCarbohidrato("Pan integral");
        if (chkFruta.isSelected())         preferencias.agregarCarbohidrato("Fruta");
        if (chkLegumbres.isSelected())     preferencias.agregarCarbohidrato("Legumbres");
        if (chkQuinoa.isSelected())        preferencias.agregarCarbohidrato("Quinoa cocida");
        if (chkTortillaMaiz.isSelected())  preferencias.agregarCarbohidrato("Tortilla de maíz");
        if (chkArrozColiflor.isSelected()) preferencias.agregarCarbohidrato("Arroz de coliflor");
        if (chkPlatanoVerde.isSelected())  preferencias.agregarCarbohidrato("Plátano verde cocido");
        if (chkGalletasArroz.isSelected()) preferencias.agregarCarbohidrato("Galletas de arroz");

        // Excluidos marcados
        if (chkExGluten.isSelected())   preferencias.agregarExcluido("Gluten");
        if (chkExLactosa.isSelected())  preferencias.agregarExcluido("Lactosa");
        if (chkExHuevo.isSelected())    preferencias.agregarExcluido("Huevo");
        if (chkExCerdo.isSelected())    preferencias.agregarExcluido("Cerdo");
        if (chkExMariscos.isSelected()) preferencias.agregarExcluido("Mariscos");
        if (chkExPescado.isSelected())  preferencias.agregarExcluido("Pescado / Atún");

        // Exclusión libre escrita por el usuario
        String otroExcluido = txtOtroExcluido.getText().trim();
        if (!otroExcluido.isEmpty()) {
            preferencias.agregarExcluido(otroExcluido);
        }

        dispose();
    }

    // ── Getter del resultado ──────────────────────────────────────────────────

    /**
     * Retorna las preferencias construidas al confirmar el cuestionario.
     * Si el usuario canceló o cerró la ventana, retorna null.
     *
     * @return PreferenciasAlimentarias completadas, o null si se canceló
     */
    public PreferenciasAlimentarias getPreferencias() {
        return preferencias;
    }

    // ── Métodos auxiliares de UI ──────────────────────────────────────────────

    /**
     * Crea un panel de sección con header de color y fondo blanco.
     * @param titulo  texto del encabezado de la sección
     * @param color   color del encabezado
     * @return JPanel con el layout de sección
     */
    private JPanel crearPanelSeccion(String titulo, Color color) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createLineBorder(
                new Color(220, 218, 245), 1));

        JLabel lbl = new JLabel(titulo);
        lbl.setFont(new Font("SansSerif", Font.BOLD, 12));
        lbl.setForeground(Color.WHITE);
        lbl.setBackground(color);
        lbl.setOpaque(true);
        lbl.setBorder(new EmptyBorder(7, 12, 7, 12));

        panel.add(lbl, BorderLayout.NORTH);
        return panel;
    }

    /**
     * Distribuye un arreglo de checkboxes en una grilla de 2 columnas.
     * Aplica estilo uniforme a cada checkbox.
     *
     * @param checkboxes arreglo de JCheckBox a distribuir
     * @return JPanel con la grilla de checkboxes
     */
    private JPanel crearGridCheckboxes(JCheckBox[] checkboxes) {
        int filas = (int) Math.ceil(checkboxes.length / 2.0);
        JPanel grid = new JPanel(new GridLayout(filas, 2, 4, 2));
        grid.setBackground(Color.WHITE);
        grid.setBorder(new EmptyBorder(8, 12, 8, 12));

        for (JCheckBox chk : checkboxes) {
            chk.setFont(new Font("SansSerif", Font.PLAIN, 12));
            chk.setBackground(Color.WHITE);
            chk.setFocusPainted(false);
            grid.add(chk);
        }

        return grid;
    }

    /**
     * Crea un botón con estilo uniforme para el diálogo.
     * @param texto  texto del botón
     * @param color  color de fondo
     * @param ancho  ancho preferido en píxeles
     * @return JButton configurado
     */
    private JButton crearBoton(String texto, Color color, int ancho) {
        JButton btn = new JButton(texto);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("SansSerif", Font.BOLD, 12));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(ancho, 38));
        return btn;
    }
}