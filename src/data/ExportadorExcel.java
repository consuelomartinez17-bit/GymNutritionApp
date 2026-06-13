package data;

import model.Dieta;
import model.Persona;
import model.RegistroDieta;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.io.IOException;
import java.time.format.DateTimeFormatter;

/**
 * Clase responsable de exportar los registros de dieta a un archivo Excel (.xlsx).
 * Cada registro se guarda en una hoja separada con formato profesional.
 * Usa la librería Apache POI para la generación del archivo.
 *
 * @author Consu
 * @version 1.0
 */
public class ExportadorExcel {

    // ── Constantes ────────────────────────────────────────────────────────────

    /** Ruta de salida del archivo Excel generado. */
    private static final String RUTA_EXCEL = "resources/historial_dietas.xlsx";

    // ── Método principal ──────────────────────────────────────────────────────

    /**
     * Exporta un registro de dieta al archivo Excel.
     * Si el archivo ya existe, agrega una nueva hoja con el registro.
     * Si no existe, lo crea desde cero.
     *
     * <p>Cada hoja se nombra con el formato: "nombre - dd/MM/yyyy"</p>
     *
     * @param registro objeto RegistroDieta con todos los datos a exportar
     * @throws RuntimeException si ocurre un error al escribir el archivo
     */
    public void exportar(RegistroDieta registro) {
        Workbook libro;

        // Intentar abrir el archivo existente, si no existe crear uno nuevo
        java.io.File archivo = new java.io.File(RUTA_EXCEL);
        if (archivo.exists()) {
            try (java.io.FileInputStream fis = new java.io.FileInputStream(archivo)) {
                libro = new XSSFWorkbook(fis);
            } catch (IOException e) {
                libro = new XSSFWorkbook();
            }
        } else {
            libro = new XSSFWorkbook();
        }

        // Nombre de la hoja: "Nombre - dd/MM/yyyy"
        String fecha      = registro.getFecha()
                .format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        String nombreHoja = registro.getPersona().getNombre() + " - " + fecha;

        // Si ya existe una hoja con ese nombre, la eliminamos y creamos nueva
        int indiceExistente = libro.getSheetIndex(nombreHoja);
        if (indiceExistente >= 0) {
            libro.removeSheetAt(indiceExistente);
        }

        Sheet hoja = libro.createSheet(nombreHoja);
        hoja.setColumnWidth(0, 9000);
        hoja.setColumnWidth(1, 5000);

        // Estilos
        CellStyle estiloTitulo    = crearEstiloTitulo(libro);
        CellStyle estiloSeccion   = crearEstiloSeccion(libro);
        CellStyle estiloEtiqueta  = crearEstiloEtiqueta(libro);
        CellStyle estiloValor     = crearEstiloValor(libro);
        CellStyle estiloDestacado = crearEstiloDestacado(libro);

        int fila = 0;

        // ── Título principal ──────────────────────────────────────────────────
        fila = agregarTitulo(hoja, fila, "GymNutritionApp — Registro de Dieta",
                estiloTitulo);
        fila++;

        // ── Sección: Datos personales ─────────────────────────────────────────
        Persona persona = registro.getPersona();
        fila = agregarEncabezadoSeccion(hoja, fila, "DATOS PERSONALES", estiloSeccion);
        fila = agregarFila(hoja, fila, "Nombre",  persona.getNombre(),           estiloEtiqueta, estiloValor);
        fila = agregarFila(hoja, fila, "Fecha",
                registro.getFecha().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")),
                estiloEtiqueta, estiloValor);
        fila = agregarFila(hoja, fila, "Edad",    persona.getEdad() + " años",   estiloEtiqueta, estiloValor);
        fila = agregarFila(hoja, fila, "Peso",    persona.getPeso() + " kg",     estiloEtiqueta, estiloValor);
        fila = agregarFila(hoja, fila, "Talla",   persona.getTalla() + " cm",    estiloEtiqueta, estiloValor);
        fila = agregarFila(hoja, fila, "Sexo",    persona.getSexo(),             estiloEtiqueta, estiloValor);
        fila++;

        // ── Sección: Resultados nutricionales ─────────────────────────────────
        Dieta dieta = registro.getDieta();
        fila = agregarEncabezadoSeccion(hoja, fila, "RESULTADOS NUTRICIONALES", estiloSeccion);
        fila = agregarFila(hoja, fila, "Objetivo",
                dieta.getObjetivo(), estiloEtiqueta, estiloDestacado);
        fila = agregarFila(hoja, fila, "Tipo de entrenamiento",
                dieta.getTipoEntrenamiento(), estiloEtiqueta, estiloValor);
        fila = agregarFila(hoja, fila, "TMB (Tasa Metabólica Basal)",
                String.format("%.0f kcal", dieta.getTmb()), estiloEtiqueta, estiloValor);
        fila = agregarFila(hoja, fila, "TDEE (Gasto energético total)",
                String.format("%.0f kcal", dieta.getTdee()), estiloEtiqueta, estiloValor);
        fila = agregarFila(hoja, fila, "Calorías objetivo",
                String.format("%.0f kcal", dieta.getCaloriasObjetivo()),
                estiloEtiqueta, estiloDestacado);
        fila++;

        // ── Sección: Macronutrientes ──────────────────────────────────────────
        fila = agregarEncabezadoSeccion(hoja, fila, "MACRONUTRIENTES DIARIOS", estiloSeccion);
        fila = agregarFila(hoja, fila, "Proteínas",
                String.format("%.1f g/día", dieta.getProteinas()),
                estiloEtiqueta, estiloDestacado);
        fila = agregarFila(hoja, fila, "Carbohidratos",
                String.format("%.1f g/día", dieta.getCarbohidratos()),
                estiloEtiqueta, estiloValor);
        fila = agregarFila(hoja, fila, "Grasas",
                String.format("%.1f g/día", dieta.getGrasas()),
                estiloEtiqueta, estiloValor);
        fila++;

        // ── Sección: Recomendación ────────────────────────────────────────────
        fila = agregarEncabezadoSeccion(hoja, fila, "RECOMENDACIÓN", estiloSeccion);
        Row filaRec = hoja.createRow(fila);
        Cell celdaRec = filaRec.createCell(0);
        celdaRec.setCellValue(dieta.getRecomendacion());
        celdaRec.setCellStyle(estiloValor);
        hoja.addMergedRegion(new CellRangeAddress(fila, fila, 0, 1));

        // ── Guardar archivo ───────────────────────────────────────────────────
        try (FileOutputStream fos = new FileOutputStream(RUTA_EXCEL)) {
            libro.write(fos);
            libro.close();
        } catch (IOException e) {
            throw new RuntimeException("Error al exportar a Excel: " + e.getMessage());
        }
    }

    // ── Métodos auxiliares de construcción ────────────────────────────────────

    /**
     * Agrega el título principal de la hoja con celdas combinadas.
     * @return siguiente índice de fila disponible
     */
    private int agregarTitulo(Sheet hoja, int indice, String texto, CellStyle estilo) {
        Row fila = hoja.createRow(indice);
        fila.setHeight((short) 700);
        Cell celda = fila.createCell(0);
        celda.setCellValue(texto);
        celda.setCellStyle(estilo);
        hoja.addMergedRegion(new CellRangeAddress(indice, indice, 0, 1));
        return indice + 1;
    }

    /**
     * Agrega una fila de encabezado de sección con color de fondo.
     * @return siguiente índice de fila disponible
     */
    private int agregarEncabezadoSeccion(Sheet hoja, int indice,
                                         String texto, CellStyle estilo) {
        Row fila = hoja.createRow(indice);
        fila.setHeight((short) 450);
        Cell celda = fila.createCell(0);
        celda.setCellValue(texto);
        celda.setCellStyle(estilo);
        hoja.addMergedRegion(new CellRangeAddress(indice, indice, 0, 1));
        return indice + 1;
    }

    /**
     * Agrega una fila de dos celdas: etiqueta a la izquierda y valor a la derecha.
     * @return siguiente índice de fila disponible
     */
    private int agregarFila(Sheet hoja, int indice, String etiqueta,
                            String valor, CellStyle estiloEtiqueta, CellStyle estiloValor) {
        Row fila = hoja.createRow(indice);
        fila.setHeight((short) 380);

        Cell celdaEtiqueta = fila.createCell(0);
        celdaEtiqueta.setCellValue(etiqueta);
        celdaEtiqueta.setCellStyle(estiloEtiqueta);

        Cell celdaValor = fila.createCell(1);
        celdaValor.setCellValue(valor);
        celdaValor.setCellStyle(estiloValor);

        return indice + 1;
    }

    // ── Estilos ───────────────────────────────────────────────────────────────

    /**
     * Crea el estilo para el título principal: fondo morado oscuro, texto blanco grande.
     */
    private CellStyle crearEstiloTitulo(Workbook libro) {
        CellStyle estilo = libro.createCellStyle();
        estilo.setFillForegroundColor(IndexedColors.INDIGO.getIndex());
        estilo.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        estilo.setAlignment(HorizontalAlignment.CENTER);
        estilo.setVerticalAlignment(VerticalAlignment.CENTER);

        Font fuente = libro.createFont();
        fuente.setBold(true);
        fuente.setFontHeightInPoints((short) 16);
        fuente.setColor(IndexedColors.WHITE.getIndex());
        estilo.setFont(fuente);

        return estilo;
    }

    /**
     * Crea el estilo para encabezados de sección: fondo gris azulado, texto blanco.
     */
    private CellStyle crearEstiloSeccion(Workbook libro) {
        CellStyle estilo = libro.createCellStyle();
        estilo.setFillForegroundColor(IndexedColors.GREY_50_PERCENT.getIndex());
        estilo.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        estilo.setAlignment(HorizontalAlignment.LEFT);
        estilo.setVerticalAlignment(VerticalAlignment.CENTER);

        Font fuente = libro.createFont();
        fuente.setBold(true);
        fuente.setFontHeightInPoints((short) 10);
        fuente.setColor(IndexedColors.WHITE.getIndex());
        estilo.setFont(fuente);

        return estilo;
    }

    /**
     * Crea el estilo para celdas de etiqueta: fondo claro, texto en negrita.
     */
    private CellStyle crearEstiloEtiqueta(Workbook libro) {
        CellStyle estilo = libro.createCellStyle();
        estilo.setFillForegroundColor(IndexedColors.LAVENDER.getIndex());
        estilo.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        estilo.setVerticalAlignment(VerticalAlignment.CENTER);

        Font fuente = libro.createFont();
        fuente.setBold(true);
        fuente.setFontHeightInPoints((short) 10);
        estilo.setFont(fuente);

        setBordeDelgado(estilo);
        return estilo;
    }

    /**
     * Crea el estilo para celdas de valor: fondo blanco, texto normal.
     */
    private CellStyle crearEstiloValor(Workbook libro) {
        CellStyle estilo = libro.createCellStyle();
        estilo.setFillForegroundColor(IndexedColors.WHITE.getIndex());
        estilo.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        estilo.setVerticalAlignment(VerticalAlignment.CENTER);

        Font fuente = libro.createFont();
        fuente.setFontHeightInPoints((short) 10);
        estilo.setFont(fuente);

        setBordeDelgado(estilo);
        return estilo;
    }

    /**
     * Crea el estilo para valores destacados: fondo verde claro, texto en negrita.
     */
    private CellStyle crearEstiloDestacado(Workbook libro) {
        CellStyle estilo = libro.createCellStyle();
        estilo.setFillForegroundColor(IndexedColors.LIGHT_GREEN.getIndex());
        estilo.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        estilo.setVerticalAlignment(VerticalAlignment.CENTER);

        Font fuente = libro.createFont();
        fuente.setBold(true);
        fuente.setFontHeightInPoints((short) 10);
        estilo.setFont(fuente);

        setBordeDelgado(estilo);
        return estilo;
    }

    /**
     * Aplica bordes delgados a los cuatro lados de un estilo de celda.
     * @param estilo estilo al que se le aplican los bordes
     */
    private void setBordeDelgado(CellStyle estilo) {
        estilo.setBorderTop(BorderStyle.THIN);
        estilo.setBorderBottom(BorderStyle.THIN);
        estilo.setBorderLeft(BorderStyle.THIN);
        estilo.setBorderRight(BorderStyle.THIN);
        estilo.setTopBorderColor(IndexedColors.GREY_25_PERCENT.getIndex());
        estilo.setBottomBorderColor(IndexedColors.GREY_25_PERCENT.getIndex());
        estilo.setLeftBorderColor(IndexedColors.GREY_25_PERCENT.getIndex());
        estilo.setRightBorderColor(IndexedColors.GREY_25_PERCENT.getIndex());
    }

    /**
     * Retorna la ruta del archivo Excel generado.
     * @return ruta como String
     */
    public String getRutaExcel() {
        return RUTA_EXCEL;
    }
}