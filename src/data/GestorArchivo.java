
package data;

import model.RegistroDieta;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Clase responsable de la persistencia de datos del historial de dietas.
 * Guarda y lee registros desde el archivo historial.txt usando
 * BufferedWriter para escritura y Scanner para lectura.
 *
 * @author Consu
 * @version 1.0
 */
public class GestorArchivo {

    // ── Atributo ──────────────────────────────────────────────────────────────

    /** Ruta del archivo donde se guarda el historial de dietas. */
    private String rutaArchivo;

    // ── Constructor ───────────────────────────────────────────────────────────

    /**
     * Construye un GestorArchivo apuntando a la ruta indicada.
     * Si el archivo no existe, se creará automáticamente al primer guardado.
     *
     * @param rutaArchivo ruta relativa o absoluta del archivo historial.txt
     */
    public GestorArchivo(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
    }

    // ── Getter ────────────────────────────────────────────────────────────────

    /**
     * Retorna la ruta del archivo que está gestionando.
     * @return ruta del archivo como String
     */
    public String getRutaArchivo() {
        return rutaArchivo;
    }

    // ── Método 1: guardarRegistro ─────────────────────────────────────────────

    /**
     * Guarda un registro de dieta al final del archivo historial.txt.
     * Si el archivo no existe, lo crea automáticamente.
     * Usa modo append (true) para no borrar registros anteriores.
     *
     * @param registro objeto RegistroDieta a guardar
     * @throws RuntimeException si ocurre un error de escritura en el archivo
     */
    public void guardarRegistro(RegistroDieta registro) {
        // true = modo append, no sobreescribe lo que ya existe
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(rutaArchivo, true))) {
            bw.write(registro.toString());
            bw.newLine();
        } catch (IOException e) {
            throw new RuntimeException("Error al guardar el registro en el archivo: "
                    + e.getMessage());
        }
    }

    // ── Método 2: leerHistorial ───────────────────────────────────────────────

    /**
     * Lee todo el contenido del archivo historial.txt y lo retorna
     * como una lista de líneas de texto.
     *
     * <p>Si el archivo no existe o está vacío, retorna una lista vacía
     * sin lanzar ninguna excepción.</p>
     *
     * @return List con cada línea del historial como String
     */
    public List<String> leerHistorial() {
        List<String> lineas = new ArrayList<>();

        File archivo = new File(rutaArchivo);

        // Si el archivo no existe todavía, retornamos lista vacía
        if (!archivo.exists()) {
            return lineas;
        }

        try (Scanner scanner = new Scanner(archivo)) {
            while (scanner.hasNextLine()) {
                lineas.add(scanner.nextLine());
            }
        } catch (IOException e) {
            throw new RuntimeException("Error al leer el historial: "
                    + e.getMessage());
        }

        return lineas;
    }

    // ── Método 3: historialComoTexto ──────────────────────────────────────────

    /**
     * Retorna todo el historial como un único String listo para mostrar
     * en un JTextArea. Llama internamente a {@link #leerHistorial()}.
     *
     * <p>Si no hay registros, retorna un mensaje informativo.</p>
     *
     * @return String con el historial completo o aviso de vacío
     */
    public String historialComoTexto() {
        List<String> lineas = leerHistorial();

        if (lineas.isEmpty()) {
            return "Aún no hay registros guardados.";
        }

        StringBuilder sb = new StringBuilder();
        for (String linea : lineas) {
            sb.append(linea).append("\n");
        }

        return sb.toString();
    }
}
 