package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Almacena las preferencias alimentarias del usuario:
 * proteínas elegidas, carbohidratos elegidos y alimentos excluidos.
 * Esta información se usa para generar un plan de comidas personalizado.
 *
 * @author Consu
 * @version 1.0
 */
public class PreferenciasAlimentarias {

    // ── Atributos ─────────────────────────────────────────────────────────────

    /** Lista de fuentes de proteína que el usuario consume. */
    private List<String> proteinasElegidas;

    /** Lista de fuentes de carbohidratos que el usuario consume. */
    private List<String> carbohidratosElegidos;

    /** Lista de alimentos que el usuario NO consume (intolerancias o preferencias). */
    private List<String> alimentosExcluidos;

    // ── Constructor ───────────────────────────────────────────────────────────

    /**
     * Construye un objeto PreferenciasAlimentarias con listas vacías.
     * Las listas se llenan desde la VentanaCuestionario con los checkboxes
     * que el usuario seleccione.
     */
    public PreferenciasAlimentarias() {
        this.proteinasElegidas     = new ArrayList<>();
        this.carbohidratosElegidos = new ArrayList<>();
        this.alimentosExcluidos    = new ArrayList<>();
    }

    // ── Métodos para agregar elementos ────────────────────────────────────────

    /**
     * Agrega una fuente de proteína a la lista de elegidas.
     * @param proteina nombre del alimento proteico (ej: "Pechuga de pollo")
     */
    public void agregarProteina(String proteina) {
        if (proteina != null && !proteina.trim().isEmpty()) {
            proteinasElegidas.add(proteina.trim());
        }
    }

    /**
     * Agrega una fuente de carbohidrato a la lista de elegidos.
     * @param carbohidrato nombre del alimento (ej: "Arroz blanco")
     */
    public void agregarCarbohidrato(String carbohidrato) {
        if (carbohidrato != null && !carbohidrato.trim().isEmpty()) {
            carbohidratosElegidos.add(carbohidrato.trim());
        }
    }

    /**
     * Agrega un alimento a la lista de excluidos (intolerancia o preferencia).
     * @param alimento nombre del alimento que el usuario no consume
     */
    public void agregarExcluido(String alimento) {
        if (alimento != null && !alimento.trim().isEmpty()) {
            alimentosExcluidos.add(alimento.trim());
        }
    }

    // ── Métodos de consulta ───────────────────────────────────────────────────

    /**
     * Verifica si el usuario eligió al menos una proteína.
     * @return true si hay al menos una proteína seleccionada
     */
    public boolean tieneProteinas() {
        return !proteinasElegidas.isEmpty();
    }

    /**
     * Verifica si el usuario eligió al menos un carbohidrato.
     * @return true si hay al menos un carbohidrato seleccionado
     */
    public boolean tieneCarbohidratos() {
        return !carbohidratosElegidos.isEmpty();
    }

    /**
     * Verifica si un alimento específico está en la lista de excluidos.
     * La comparación ignora mayúsculas y minúsculas.
     *
     * @param alimento nombre del alimento a verificar
     * @return true si el alimento está excluido
     */
    public boolean estaExcluido(String alimento) {
        for (String excluido : alimentosExcluidos) {
            if (excluido.equalsIgnoreCase(alimento)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Retorna la proteína en la posición indicada de la lista.
     * Usa módulo para rotar cíclicamente si el índice supera el tamaño,
     * lo que permite distribuir proteínas a lo largo de varias comidas.
     *
     * @param indice posición deseada
     * @return nombre de la proteína en esa posición (rotando si es necesario)
     */
    public String getProteina(int indice) {
        if (proteinasElegidas.isEmpty()) {
            return "Pechuga de pollo";  // valor por defecto
        }
        return proteinasElegidas.get(indice % proteinasElegidas.size());
    }

    /**
     * Retorna el carbohidrato en la posición indicada de la lista.
     * Usa módulo para rotar cíclicamente entre los elegidos.
     *
     * @param indice posición deseada
     * @return nombre del carbohidrato en esa posición (rotando si es necesario)
     */
    public String getCarbohidrato(int indice) {
        if (carbohidratosElegidos.isEmpty()) {
            return "Arroz blanco";  // valor por defecto
        }
        return carbohidratosElegidos.get(indice % carbohidratosElegidos.size());
    }

    // ── Getters ───────────────────────────────────────────────────────────────

    /**
     * Retorna la lista completa de proteínas elegidas.
     * @return List con los nombres de proteínas seleccionadas
     */
    public List<String> getProteinasElegidas() {
        return proteinasElegidas;
    }

    /**
     * Retorna la lista completa de carbohidratos elegidos.
     * @return List con los nombres de carbohidratos seleccionados
     */
    public List<String> getCarbohidratosElegidos() {
        return carbohidratosElegidos;
    }

    /**
     * Retorna la lista completa de alimentos excluidos.
     * @return List con los nombres de alimentos que el usuario no consume
     */
    public List<String> getAlimentosExcluidos() {
        return alimentosExcluidos;
    }

    // ── toString ──────────────────────────────────────────────────────────────

    /**
     * Retorna un resumen textual de las preferencias del usuario.
     * @return String con las tres listas formateadas
     */
    @Override
    public String toString() {
        return "PreferenciasAlimentarias{" +
                "\n  proteínas="      + proteinasElegidas     +
                "\n  carbohidratos="  + carbohidratosElegidos +
                "\n  excluidos="      + alimentosExcluidos    +
                "\n}";
    }
}