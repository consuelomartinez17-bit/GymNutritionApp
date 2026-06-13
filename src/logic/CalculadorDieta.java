package logic;

import model.Dieta;
import model.Persona;
import model.PreferenciasAlimentarias;

/**
 * Clase responsable de realizar todos los cálculos nutricionales.
 * Aplica la fórmula Mifflin-St Jeor para la TMB, factores de actividad
 * para el TDEE, y distribución de macronutrientes según el objetivo deportivo.
 *
 * @author Consu
 * @version 1.0
 */
public class CalculadorDieta {

    // ── Constantes de actividad ───────────────────────────────────────────────

    /** Factor de actividad para persona sedentaria (poco o ningún ejercicio). */
    private static final double FACTOR_SEDENTARIO   = 1.2;

    /** Factor de actividad ligera (ejercicio 1-3 veces por semana). */
    private static final double FACTOR_LIGERO        = 1.375;

    /** Factor de actividad moderada (ejercicio 3-5 veces por semana). */
    private static final double FACTOR_MODERADO      = 1.55;

    /** Factor de actividad intensa (gym 4-5 veces por semana, carga alta). */
    private static final double FACTOR_INTENSO       = 1.725;

    /** Factor de actividad muy intensa (atleta de alto rendimiento o doble sesión). */
    private static final double FACTOR_MUY_INTENSO   = 1.9;

    // ── Constantes de objetivo ────────────────────────────────────────────────

    /** Superávit calórico para objetivo de volumen (ganar masa muscular). */
    private static final int SUPERAVIT_VOLUMEN       = 300;

    /** Déficit calórico para objetivo de definición (perder grasa). */
    private static final int DEFICIT_DEFINICION      = 400;

    // ── Método 1: calcularTMB ─────────────────────────────────────────────────

    /**
     * Calcula la Tasa Metabólica Basal (TMB) usando la fórmula Mifflin-St Jeor.
     * La TMB representa las calorías mínimas que el cuerpo necesita en reposo total.
     *
     * <p>Fórmula para mujeres: (10 × peso) + (6.25 × talla) - (5 × edad) - 161</p>
     * <p>Fórmula para hombres: (10 × peso) + (6.25 × talla) - (5 × edad) + 5</p>
     *
     * @param persona objeto Persona con peso (kg), talla (cm), edad y sexo
     * @return TMB en kilocalorías, redondeada a dos decimales
     */
    public double calcularTMB(Persona persona) {
        double peso  = persona.getPeso();
        double talla = persona.getTalla();
        int    edad  = persona.getEdad();

        double tmb;

        if (persona.getSexo().equalsIgnoreCase("Femenino")) {
            tmb = (10 * peso) + (6.25 * talla) - (5 * edad) - 161;
        } else {
            tmb = (10 * peso) + (6.25 * talla) - (5 * edad) + 5;
        }

        return tmb;
    }

    // ── Método 2: calcularTDEE ────────────────────────────────────────────────

    /**
     * Calcula el Total Daily Energy Expenditure (TDEE): las calorías totales
     * que la persona necesita al día según su nivel de actividad física.
     *
     * @param tmb            TMB previamente calculada con {@link #calcularTMB(Persona)}
     * @param nivelActividad nivel de actividad: "Sedentario", "Ligero", "Moderado",
     *                       "Intenso" o "Muy intenso"
     * @return TDEE en kilocalorías
     * @throws IllegalArgumentException si el nivel de actividad no es reconocido
     */
    public double calcularTDEE(double tmb, String nivelActividad) {
        double factor;

        switch (nivelActividad) {
            case "Sedentario":
                factor = FACTOR_SEDENTARIO;
                break;
            case "Ligero":
                factor = FACTOR_LIGERO;
                break;
            case "Moderado":
                factor = FACTOR_MODERADO;
                break;
            case "Intenso":
                factor = FACTOR_INTENSO;
                break;
            case "Muy intenso":
                factor = FACTOR_MUY_INTENSO;
                break;
            default:
                throw new IllegalArgumentException(
                        "Nivel de actividad no reconocido: " + nivelActividad);
        }

        return tmb * factor;
    }

    // ── Método 3: calcularMacros ──────────────────────────────────────────────

    /**
     * Calcula los macronutrientes diarios y construye el objeto {@link Dieta}
     * con todos los resultados, según el objetivo y el tipo de entrenamiento.
     *
     * <p>Distribución calórica:
     * <ul>
     *   <li>Proteína: 4 kcal por gramo</li>
     *   <li>Carbohidratos: 4 kcal por gramo</li>
     *   <li>Grasas: 9 kcal por gramo</li>
     * </ul>
     * </p>
     *
     * @param tmb               TMB calculada previamente
     * @param tdee              TDEE calculado previamente
     * @param objetivo          "Volumen", "Definición" o "Mantenimiento"
     * @param tipoEntrenamiento "Fuerza", "Hipertrofia" o "Resistencia muscular"
     * @param persona           objeto Persona (se necesita el peso para calcular proteínas)
     * @return objeto Dieta con todos los valores nutricionales calculados
     * @throws IllegalArgumentException si el objetivo no es reconocido
     */
    public Dieta calcularMacros(double tmb, double tdee, String objetivo,
                                String tipoEntrenamiento, Persona persona) {
        double peso = persona.getPeso();
        double caloriasObjetivo;
        double grProteinaPorKg;
        double porcentajeGrasa;

        // ── Ajuste calórico y ratio de proteína según objetivo ────────────────
        switch (objetivo) {
            case "Volumen":
                caloriasObjetivo = tdee + SUPERAVIT_VOLUMEN;
                grProteinaPorKg  = 2.2;
                porcentajeGrasa  = 0.25;
                break;
            case "Definición":
                caloriasObjetivo = tdee - DEFICIT_DEFINICION;
                grProteinaPorKg  = 2.5;
                porcentajeGrasa  = 0.25;
                break;
            case "Mantenimiento":
                caloriasObjetivo = tdee;
                grProteinaPorKg  = 2.0;
                porcentajeGrasa  = 0.30;
                break;
            default:
                throw new IllegalArgumentException(
                        "Objetivo no reconocido: " + objetivo);
        }

        // ── Cálculo de macros ─────────────────────────────────────────────────
        double proteinas      = peso * grProteinaPorKg;
        double grasas         = (caloriasObjetivo * porcentajeGrasa) / 9.0;
        double carbohidratos  = (caloriasObjetivo - (proteinas * 4) - (grasas * 9)) / 4.0;

        // Seguridad: si los carbos quedan negativos los dejamos en 0
        if (carbohidratos < 0) {
            carbohidratos = 0;
        }

        // ── Recomendación según tipo de entrenamiento ─────────────────────────
        String recomendacion = obtenerRecomendacion(tipoEntrenamiento);

        return new Dieta(tmb, tdee, objetivo, caloriasObjetivo,
                proteinas, carbohidratos, grasas,
                tipoEntrenamiento, recomendacion);
    }

    // ── Método 5: generarPlanComidas ──────────────────────────────────────────

    /**
     * Genera un plan de comidas diario personalizado basado en los macros
     * calculados y las preferencias alimentarias del usuario.
     *
     * <p>El plan se divide en 5 comidas: desayuno, colación AM, almuerzo,
     * colación PM y cena. Los gramos de cada alimento se calculan distribuyendo
     * los macros totales entre las comidas según su peso relativo:</p>
     * <ul>
     *   <li>Desayuno: 25% de los macros del día</li>
     *   <li>Colación AM: 10%</li>
     *   <li>Almuerzo: 35%</li>
     *   <li>Colación PM: 10%</li>
     *   <li>Cena: 20%</li>
     * </ul>
     *
     * @param dieta        objeto Dieta con los macros totales calculados
     * @param preferencias preferencias alimentarias del usuario
     * @return String con el plan de comidas completo formateado
     */
    public String generarPlanComidas(Dieta dieta, PreferenciasAlimentarias preferencias) {

        // ── Macros totales del día ────────────────────────────────────────────
        double protTotalDia  = dieta.getProteinas();
        double carbTotalDia  = dieta.getCarbohidratos();
        double grasaTotalDia = dieta.getGrasas();

        // ── Porcentaje de cada comida sobre el total del día ──────────────────
        double[] porcentajes = {0.25, 0.10, 0.35, 0.10, 0.20};
        String[] nombreComidas = {
                "🌅 DESAYUNO",
                "🍎 COLACIÓN AM",
                "☀️  ALMUERZO",
                "🥜 COLACIÓN PM",
                "🌙 CENA"
        };

        StringBuilder plan = new StringBuilder();
        plan.append("═══════════════════════════════════════\n");
        plan.append("        PLAN DE COMIDAS DEL DÍA        \n");
        plan.append("═══════════════════════════════════════\n\n");

        for (int i = 0; i < nombreComidas.length; i++) {

            // Macros asignados a esta comida
            double protComida  = protTotalDia  * porcentajes[i];
            double carbComida  = carbTotalDia  * porcentajes[i];
            double grasaComida = grasaTotalDia * porcentajes[i];
            double kcalComida  = (protComida * 4) + (carbComida * 4) + (grasaComida * 9);

            // Alimentos rotando según preferencias
            String proteina     = preferencias.getProteina(i);
            String carbohidrato = preferencias.getCarbohidrato(i);

            // Gramos reales por alimento
            // Proteínas: cada 100g de proteína magra aporta ~22g de proteína
            double grProteinaAlimento = (protComida / 22.0) * 100;

            // Carbohidratos: cada 100g de arroz/papa cocida aporta ~28g de carbo
            double grCarbAlimento = (carbComida / 28.0) * 100;

            // ── Fuente de grasa según proteína elegida ────────────────────────
            // Proteínas que ya traen grasa natural: no se agrega nada extra
            boolean proteinaTieneGrasaNatural =
                    proteina.equalsIgnoreCase("Huevo entero")        ||
                            proteina.equalsIgnoreCase("Salmón")              ||
                            proteina.equalsIgnoreCase("Carne magra de res")  ||
                            proteina.equalsIgnoreCase("Cerdo magro");

            // Solo agregar fuente externa en desayuno, almuerzo y cena
            boolean incluyeGrasa = (i == 0 || i == 2 || i == 4);

            // Gramos de mantequilla de maní: 100g aportan ~50g de grasa
            double grMantequillaMani = (!proteinaTieneGrasaNatural && incluyeGrasa)
                    ? (grasaComida / 50.0) * 100 : 0;

            // Gramos de palta: 100g aportan ~15g de grasa
            // Se alterna con mantequilla de maní: palta en almuerzo y cena
            boolean usarPalta = (!proteinaTieneGrasaNatural && (i == 2 || i == 4));
            double grPalta = usarPalta ? (grasaComida / 15.0) * 100 : 0;

            // Si usa palta no usa mantequilla de maní en esa comida
            if (usarPalta) grMantequillaMani = 0;

            // ── Construir texto de la comida ──────────────────────────────────
            plan.append(nombreComidas[i]).append("\n");
            plan.append("───────────────────────────────────────\n");
            plan.append(String.format("  %-28s %5.0f g%n", proteina + ":",      grProteinaAlimento));
            plan.append(String.format("  %-28s %5.0f g%n", carbohidrato + ":",  grCarbAlimento));

            // Verduras libres en almuerzo y cena
            if (i == 2 || i == 4) {
                plan.append(String.format("  %-28s %5s%n", "Verduras verdes:", "libre"));
            }

            // Grasa natural de la proteína → solo informar, no agregar alimento extra
            if (proteinaTieneGrasaNatural && incluyeGrasa) {
                plan.append(String.format("  %-28s %5s%n",
                        "Grasa:", "incluida en " + proteina.split(" ")[0]));
            }

            // Palta en almuerzo y cena cuando la proteína es magra
            if (grPalta >= 5) {
                plan.append(String.format("  %-28s %5.0f g%n", "Palta:", grPalta));
            }

            // Mantequilla de maní en desayuno cuando la proteína es magra
            if (grMantequillaMani >= 1) {
                plan.append(String.format("  %-28s %5.0f g%n",
                        "Mantequilla de maní:", grMantequillaMani));
            }

            plan.append(String.format("  %-28s %5.0f kcal%n", "→ Aprox. calorías:", kcalComida));
            plan.append("\n");
        }

        // ── Totales del día ───────────────────────────────────────────────────
        plan.append("═══════════════════════════════════════\n");
        plan.append("TOTALES DEL DÍA\n");
        plan.append("───────────────────────────────────────\n");
        plan.append(String.format("  %-28s %5.0f g%n",   "Proteínas:",      protTotalDia));
        plan.append(String.format("  %-28s %5.0f g%n",   "Carbohidratos:",  carbTotalDia));
        plan.append(String.format("  %-28s %5.0f g%n",   "Grasas:",         grasaTotalDia));
        plan.append(String.format("  %-28s %5.0f kcal%n","Calorías totales:",dieta.getCaloriasObjetivo()));
        plan.append("═══════════════════════════════════════\n");
        plan.append("⚠ Hidratación: mínimo 2.5 - 3 litros de agua al día.\n");
        plan.append("⚠ Las verduras verdes son libres en cantidad.\n");
        plan.append("⚠ Ajusta porciones según tu respuesta individual.\n");

        return plan.toString();
    }

    // ── Método 4: obtenerRecomendacion ────────────────────────────────────────

    /**
     * Retorna una recomendación nutricional personalizada según el tipo
     * de entrenamiento en gym que realiza la persona.
     *
     * @param tipoEntrenamiento "Fuerza", "Hipertrofia" o "Resistencia muscular"
     * @return String con la recomendación nutricional
     */
    public String obtenerRecomendacion(String tipoEntrenamiento) {
        switch (tipoEntrenamiento) {
            case "Fuerza":
                return "Prioriza proteína en cada comida. Consume carbohidratos " +
                        "complejos 1-2h antes del entrenamiento para máximo rendimiento.";
            case "Hipertrofia":
                return "Come cada 3-4 horas para mantener síntesis proteica activa. " +
                        "El superávit moderado y la proteína alta son claves para crecer.";
            case "Resistencia muscular":
                return "Los carbohidratos son tu combustible principal. " +
                        "Recarga glucógeno después de cada sesión para recuperarte bien.";
            default:
                return "Distribuye tus comidas en 4-5 tomas al día y mantén " +
                        "una buena hidratación durante el entrenamiento.";
        }
    }
}