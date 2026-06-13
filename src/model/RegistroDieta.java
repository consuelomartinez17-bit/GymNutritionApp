
package model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Representa un registro histórico que asocia una Persona con su Dieta calculada
 * en una fecha determinada. Esta clase es la que se guarda en el archivo historial.txt.
 *
 * @author Consu
 * @version 1.0
 */
public class RegistroDieta {

    // ── Atributos ────────────────────────────────────────────────────────────

    /** Fecha en que se realizó el cálculo de la dieta. */
    private LocalDate fecha;

    /** Datos de la persona a quien pertenece la dieta. */
    private Persona persona;

    /** Resultado del cálculo nutricional. */
    private Dieta dieta;

    // ── Constructor ──────────────────────────────────────────────────────────

    /**
     * Construye un RegistroDieta asociando una fecha, una persona y su dieta calculada.
     *
     * @param fecha   fecha del cálculo (normalmente LocalDate.now())
     * @param persona datos físicos de la persona
     * @param dieta   resultado nutricional calculado para esa persona
     */
    public RegistroDieta(LocalDate fecha, Persona persona, Dieta dieta) {
        this.fecha   = fecha;
        this.persona = persona;
        this.dieta   = dieta;
    }

    // ── Getters ──────────────────────────────────────────────────────────────

    /**
     * Retorna la fecha del registro.
     * @return fecha como LocalDate
     */
    public LocalDate getFecha() {
        return fecha;
    }

    /**
     * Retorna la persona asociada a este registro.
     * @return objeto Persona
     */
    public Persona getPersona() {
        return persona;
    }

    /**
     * Retorna la dieta calculada en este registro.
     * @return objeto Dieta
     */
    public Dieta getDieta() {
        return dieta;
    }

    // ── toString ─────────────────────────────────────────────────────────────

    /**
     * Retorna una representación textual del registro completo, formateada
     * para ser guardada en el archivo historial.txt y leída por el usuario.
     *
     * @return String con separador visual, fecha, datos de persona y dieta
     */
    @Override
    public String toString() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        return "════════════════════════════════════════" + "\n" +
                "FECHA    : " + fecha.format(formato)           + "\n" +
                "PERSONA  : " + persona.getNombre()             + "\n" +
                "Edad     : " + persona.getEdad()    + " años"  + "\n" +
                "Peso     : " + persona.getPeso()    + " kg"    + "\n" +
                "Talla    : " + persona.getTalla()   + " cm"    + "\n" +
                "Sexo     : " + persona.getSexo()               + "\n" +
                dieta.toString()                                 + "\n";
    }
}

