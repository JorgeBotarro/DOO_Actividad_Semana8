package model;

/**
 * Clase Base de Servicio Turistico
 */
public class ServicioTuristico {
    private String nombre;
    private Double duracionHoras;

    /**
     * Constructor Vacio
     */
    public ServicioTuristico() {
    }

    /**
     * Constructor de Copia
     * @param servicioTuristico Servicio a Copiar
     */
    public ServicioTuristico(ServicioTuristico servicioTuristico) {
        this.nombre = servicioTuristico.nombre;
        this.duracionHoras = servicioTuristico.duracionHoras;
    }

    /**
     * Constructor Completo
     * @param nombre Nombre
     * @param duracionHoras Duracion en Horas
     */
    public ServicioTuristico(String nombre, Double duracionHoras) {
        this.nombre = nombre;
        this.duracionHoras = duracionHoras;
    }

    /**
     * Muestra la informacion del Servicio Turistico, un dato por linea.
     */
    public void mostrarInformacion() {
        System.out.println("Nombre: " + getNombre());
        System.out.println("Duracion Horas: " + getDuracionHoras());
    }

    /**
     * Getter de Nombre
     * @return Nombre
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Setter de Nombre
     * @param nombre Nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Getter de Duracion en Horas
     * @return Duracion en Horas
     */
    public Double getDuracionHoras() {
        return duracionHoras;
    }

    /**
     * Setter de Duracion en Horas
     * @param duracionHoras Duracion en Horas
     */
    public void setDuracionHoras(Double duracionHoras) {
        this.duracionHoras = duracionHoras;
    }

    @Override
    public String toString() {
        return "ServicioTuristico{" +
                "nombre='" + nombre + '\'' +
                ", duracionHoras=" + duracionHoras +
                '}';
    }
}
