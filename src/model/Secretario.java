package model;

public class Secretario extends Persona {
    private String superior;

    /**
     * Constructor Vacio
     */
    public Secretario() {
        super();
    }

    /**
     * Constructor Parcial
     *
     * @param superior Superior
     */
    public Secretario(String superior) {
        super();
        this.superior = superior;
    }

    /**
     * Constructor de Copia Vacio
     *
     * @param persona Persona a Copiar
     */
    public Secretario(Persona persona) {
        super(persona);
    }

    /**
     * Constructor de Copia Completo
     *
     * @param persona  Persona a Copiar
     * @param superior Superior
     */
    public Secretario(Persona persona, String superior) {
        super(persona);
        this.superior = superior;
    }

    /**
     * Constructor Completo
     *
     * @param nombre   Nombre
     * @param sueldo   Sueldo
     * @param superior Superior
     */
    public Secretario(String nombre, Double sueldo, String superior) {
        super(nombre, sueldo);
        this.superior = superior;
    }

    /**
     * Getter de Superior
     *
     * @return Superior
     */
    public String getSuperior() {
        return superior;
    }

    /**
     * Setter de Superior
     *
     * @param superior Superior
     */
    public void setSuperior(String superior) {
        this.superior = superior;
    }

    @Override
    public String mostrarResumen() {
        String resumen = "";
        resumen += super.mostrarResumen();
        resumen += "Superior: " + getSuperior() + "\n";
        return resumen;
    }

    @Override
    public String toString() {
        return "Bus{" +
                super.toString() +
                ", superior='" + superior + '\'' +
                "}";
    }
}
