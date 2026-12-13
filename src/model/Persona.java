package model;

/**
 * Clase Base de Persona
 */
public abstract class Persona implements Registrable {
    private String nombre;
    private Double sueldo;

    /**
     * Constructor Vacio
     */
    public Persona() {
    }

    /**
     * Constructor de Copia
     *
     * @param persona Persona a Copiar
     */
    public Persona(Persona persona) {
        this.nombre = persona.nombre;
        this.sueldo = persona.sueldo;
    }

    /**
     * Constructor Completo
     *
     * @param nombre Nombre
     * @param sueldo Sueldo
     */
    public Persona(String nombre, Double sueldo) {
        this.nombre = nombre;
        this.sueldo = sueldo;
    }

    /**
     * Getter de Nombre
     *
     * @return Nombre
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Setter de Nombre
     *
     * @param nombre Nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Getter de Sueldo
     *
     * @return Sueldo
     */
    public Double getSueldo() {
        return sueldo;
    }

    /**
     * Setter de Sueldo
     *
     * @param sueldo Sueldo
     */
    public void setSueldo(Double sueldo) {
        this.sueldo = sueldo;
    }

    @Override
    public String mostrarResumen() {
        String resumen = "";
        resumen += "Nombre: " + getNombre() + "\n";
        resumen += "Sueldo: " + getSueldo() + "\n";
        return resumen;
    }

    @Override
    public String toString() {
        return "Persona{" +
                "nombre='" + nombre + '\'' +
                ", sueldo=" + sueldo +
                '}';
    }
}
