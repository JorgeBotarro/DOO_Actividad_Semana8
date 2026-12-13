package model;

public class GuiaTuristico extends Persona {
    private String ciudad;

    /**
     * Constructor Vacio
     */
    public GuiaTuristico() {
        super();
    }

    /**
     * Constructor Parcial
     *
     * @param ciudad Ciudad
     */
    public GuiaTuristico(String tipo, String ciudad) {
        super();
        this.ciudad = ciudad;
    }

    /**
     * Constructor de Copia Vacio
     *
     * @param persona Persona a Copiar
     */
    public GuiaTuristico(Persona persona) {
        super(persona);
    }

    /**
     * Constructor de Copia Completo
     *
     * @param persona Persona a Copiar
     * @param ciudad  Ciudad
     */
    public GuiaTuristico(Persona persona, String ciudad) {
        super(persona);
        this.ciudad = ciudad;
    }

    /**
     * Constructor Completo
     *
     * @param nombre Nombre
     * @param sueldo Sueldo
     * @param ciudad Ciudad
     */
    public GuiaTuristico(String nombre, Double sueldo, String ciudad) {
        super(nombre, sueldo);
        this.ciudad = ciudad;
    }

    /**
     * Getter de Ciudad
     *
     * @return Ciudad
     */
    public String getCiudad() {
        return ciudad;
    }

    /**
     * Setter de Ciudad
     *
     * @param ciudad Ciudad
     */
    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    @Override
    public String mostrarResumen() {
        String resumen = "";
        resumen += super.mostrarResumen();
        resumen += "Ciudad: " + getCiudad() + "\n";
        return resumen;
    }

    @Override
    public String toString() {
        return "Bus{" +
                super.toString() +
                ", ciudad='" + ciudad + '\'' +
                "}";
    }
}
