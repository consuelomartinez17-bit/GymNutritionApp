
package model;

/**
 * Representa el resultado del cálculo nutricional de una persona.
 * Contiene la TMB, TDEE, objetivo, macronutrientes calculados y recomendación deportiva.
 *
 * @author Consu
 * @version 1.0
 */
public class Dieta {

    // ── Atributos ────────────────────────────────────────────────────────────

    /** Tasa Metabólica Basal: calorías que el cuerpo necesita en reposo absoluto. */
    private double tmb;

    /** Total Daily Energy Expenditure: calorías totales según nivel de actividad. */
    private double tdee;

    /** Objetivo de la dieta: "Volumen", "Definición" o "Mantenimiento". */
    private String objetivo;

    /** Calorías diarias ajustadas según el objetivo (superávit, déficit o mantenimiento). */
    private double caloriasObjetivo;

    /** Gramos de proteína recomendados por día. */
    private double proteinas;

    /** Gramos de carbohidratos recomendados por día. */
    private double carbohidratos;

    /** Gramos de grasas recomendados por día. */
    private double grasas;

    /** Tipo de entrenamiento: "Fuerza", "Hipertrofia" o "Resistencia muscular". */
    private String tipoEntrenamiento;

    /** Recomendación personalizada según el tipo de entrenamiento. */
    private String recomendacion;

    // ── Constructor ──────────────────────────────────────────────────────────

    /**
     * Construye una Dieta con todos los valores ya calculados.
     *
     * @param tmb               tasa metabólica basal en kcal
     * @param tdee              gasto energético total diario en kcal
     * @param objetivo          objetivo: "Volumen", "Definición" o "Mantenimiento"
     * @param caloriasObjetivo  calorías ajustadas al objetivo
     * @param proteinas         gramos de proteína por día
     * @param carbohidratos     gramos de carbohidratos por día
     * @param grasas            gramos de grasas por día
     * @param tipoEntrenamiento tipo de entrenamiento en gym
     * @param recomendacion     recomendación nutricional personalizada
     */
    public Dieta(double tmb, double tdee, String objetivo, double caloriasObjetivo,
                 double proteinas, double carbohidratos, double grasas,
                 String tipoEntrenamiento, String recomendacion) {
        this.tmb               = tmb;
        this.tdee              = tdee;
        this.objetivo          = objetivo;
        this.caloriasObjetivo  = caloriasObjetivo;
        this.proteinas         = proteinas;
        this.carbohidratos     = carbohidratos;
        this.grasas            = grasas;
        this.tipoEntrenamiento = tipoEntrenamiento;
        this.recomendacion     = recomendacion;
    }

    // ── Getters ──────────────────────────────────────────────────────────────

    /**
     * Retorna la Tasa Metabólica Basal calculada.
     * @return TMB en kilocalorías
     */
    public double getTmb() {
        return tmb;
    }

    /**
     * Retorna el gasto energético total diario.
     * @return TDEE en kilocalorías
     */
    public double getTdee() {
        return tdee;
    }

    /**
     * Retorna el objetivo de la dieta.
     * @return "Volumen", "Definición" o "Mantenimiento"
     */
    public String getObjetivo() {
        return objetivo;
    }

    /**
     * Retorna las calorías diarias ajustadas al objetivo.
     * @return calorías objetivo en kcal
     */
    public double getCaloriasObjetivo() {
        return caloriasObjetivo;
    }

    /**
     * Retorna los gramos de proteína recomendados por día.
     * @return proteínas en gramos
     */
    public double getProteinas() {
        return proteinas;
    }

    /**
     * Retorna los gramos de carbohidratos recomendados por día.
     * @return carbohidratos en gramos
     */
    public double getCarbohidratos() {
        return carbohidratos;
    }

    /**
     * Retorna los gramos de grasas recomendados por día.
     * @return grasas en gramos
     */
    public double getGrasas() {
        return grasas;
    }

    /**
     * Retorna el tipo de entrenamiento indicado.
     * @return tipo de entrenamiento como String
     */
    public String getTipoEntrenamiento() {
        return tipoEntrenamiento;
    }

    /**
     * Retorna la recomendación nutricional personalizada.
     * @return recomendación como String
     */
    public String getRecomendacion() {
        return recomendacion;
    }

    // ── toString ─────────────────────────────────────────────────────────────

    /**
     * Retorna una representación textual completa del resultado de la dieta.
     * Útil para mostrar en pantalla y para guardar en el historial.
     * @return String con todos los valores nutricionales formateados
     */
    @Override
    public String toString() {
        return "=== RESULTADO DE TU DIETA ===" + "\n" +
                "Objetivo          : " + objetivo          + "\n" +
                "Entrenamiento     : " + tipoEntrenamiento + "\n" +
                "─────────────────────────────" + "\n" +
                "TMB               : " + String.format("%.0f", tmb)              + " kcal" + "\n" +
                "TDEE              : " + String.format("%.0f", tdee)             + " kcal" + "\n" +
                "Calorías objetivo : " + String.format("%.0f", caloriasObjetivo) + " kcal" + "\n" +
                "─────────────────────────────" + "\n" +
                "Proteínas         : " + String.format("%.1f", proteinas)        + " g/día" + "\n" +
                "Carbohidratos     : " + String.format("%.1f", carbohidratos)    + " g/día" + "\n" +
                "Grasas            : " + String.format("%.1f", grasas)           + " g/día" + "\n" +
                "─────────────────────────────" + "\n" +
                "Recomendación     : " + recomendacion;
    }
}
 