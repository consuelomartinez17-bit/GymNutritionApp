
package model;

/**
 * Representa a la persona cuya dieta se va a calcular.
 * Almacena los datos físicos necesarios para aplicar la fórmula Mifflin-St Jeor.
 *
 * @author Consu
 * @version 1.0
 */
public class Persona {

    // ── Atributos ─────────────────

    /** Nombre completo de la persona. */
    private String nombre;

    /** Edad en años completos. */
    private int edad;

    /** Peso corporal en kilogramos. */
    private double peso;

    /** Talla (estatura) en centímetros. */
    private double talla;

    /** Sexo biológico: "Femenino" o "Masculino". Determina la constante en la TMB. */
    private String sexo;

    // ── Constructor ──────────────────

    /**
     * Construye una Persona con todos sus datos físicos.
     *
     * @param nombre nombre completo de la persona
     * @param edad   edad en años (debe ser mayor a 0)
     * @param peso   peso en kilogramos (debe ser mayor a 0)
     * @param talla  estatura en centímetros (debe ser mayor a 0)
     * @param sexo   "Femenino" o "Masculino"
     */
    public Persona(String nombre, int edad, double peso, double talla, String sexo) {
        this.nombre = nombre;
        this.edad   = edad;
        this.peso   = peso;
        this.talla  = talla;
        this.sexo   = sexo;
    }

    // ── Getters ──────────────────────────────────────────────────────────────

    /**
     * Retorna el nombre de la persona.
     * @return nombre como String
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Retorna la edad de la persona.
     * @return edad en años
     */
    public int getEdad() {
        return edad;
    }

    /**
     * Retorna el peso de la persona.
     * @return peso en kilogramos
     */
    public double getPeso() {
        return peso;
    }

    /**
     * Retorna la talla de la persona.
     * @return talla en centímetros
     */
    public double getTalla() {
        return talla;
    }

    /**
     * Retorna el sexo biológico de la persona.
     * @return "Femenino" o "Masculino"
     */
    public String getSexo() {
        return sexo;
    }

    // ── Setters ──────────────────────────────────────────────────────────────

    /**
     * Actualiza el nombre de la persona.
     * @param nombre nuevo nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Actualiza la edad de la persona.
     * @param edad nueva edad en años
     */
    public void setEdad(int edad) {
        this.edad = edad;
    }

    /**
     * Actualiza el peso de la persona.
     * @param peso nuevo peso en kilogramos
     */
    public void setPeso(double peso) {
        this.peso = peso;
    }

    /**
     * Actualiza la talla de la persona.
     * @param talla nueva talla en centímetros
     */
    public void setTalla(double talla) {
        this.talla = talla;
    }

    /**
     * Actualiza el sexo biológico de la persona.
     * @param sexo "Femenino" o "Masculino"
     */
    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    // ── toString ─────────────────────────────────────────────────────────────

    /**
     * Retorna una representación textual de la persona con todos sus datos.
     * @return String con los datos físicos formateados
     */
    @Override
    public String toString() {
        return "Persona{" +
                "nombre='"  + nombre + '\'' +
                ", edad="   + edad   +
                ", peso="   + peso   + " kg" +
                ", talla="  + talla  + " cm" +
                ", sexo='"  + sexo   + '\'' +
                '}';
    }
}
 