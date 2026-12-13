package model;

public class RutaGastronomica extends ServicioTuristico {
    private int numeroParadas;

    /**
     * Constructor Vacio
     */
    public RutaGastronomica() {
        super();
    }

    /**
     * Constructor Parcial
     *
     * @param numeroParadas Numero de Paradas
     */
    public RutaGastronomica(int numeroParadas) {
        super();
        this.numeroParadas = numeroParadas;
    }

    /**
     * Constructor de Copia Vacio
     *
     * @param servicioTuristico Servicio a Copiar
     */
    public RutaGastronomica(ServicioTuristico servicioTuristico) {
        super(servicioTuristico);
    }

    /**
     * Constructor de Copia Completo
     *
     * @param servicioTuristico Servicio a Copiar
     * @param numeroParadas     Numero de Paradas
     */
    public RutaGastronomica(ServicioTuristico servicioTuristico, int numeroParadas) {
        super(servicioTuristico);
        this.numeroParadas = numeroParadas;
    }

    /**
     * Constructor Completo
     *
     * @param nombre        Nombre
     * @param duracionHoras Duracion en Horas
     * @param numeroParadas Numero de Paradas
     */
    public RutaGastronomica(String nombre, Double duracionHoras, int numeroParadas) {
        super(nombre, duracionHoras);
        this.numeroParadas = numeroParadas;
    }

    /**
     * Getter de Numero de Paradas
     *
     * @return Numero de Paradas
     */
    public int getNumeroParadas() {
        return numeroParadas;
    }

    /**
     * Setter de Numero de Paradas
     *
     * @param numeroParadas Numero de Paradas
     */
    public void setNumeroParadas(int numeroParadas) {
        this.numeroParadas = numeroParadas;
    }

    @Override
    public String mostrarResumen() {
        String resumen = "";
        resumen += super.mostrarResumen();
        resumen += "Numero de Paradas: " + getNumeroParadas() + "\n";
        return resumen;
    }

    @Override
    public String toString() {
        return "RutaGastronomica{" +
                super.toString() +
                ", numeroParadas=" + numeroParadas +
                '}';
    }
}
