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
     * @param numeroParadas
     */
    public RutaGastronomica(int numeroParadas) {
        super();
        this.numeroParadas = numeroParadas;
    }

    /**
     * Constructor de Copia Vacio
     * @param servicioTuristico
     */
    public RutaGastronomica(ServicioTuristico servicioTuristico) {
        super(servicioTuristico);
    }

    /**
     * Constructor de Copia Completo
     * @param servicioTuristico
     * @param numeroParadas
     */
    public RutaGastronomica(ServicioTuristico servicioTuristico, int numeroParadas) {
        super(servicioTuristico);
        this.numeroParadas = numeroParadas;
    }

    /**
     * Constructor Completo
     * @param nombre
     * @param duracionHoras
     * @param numeroParadas
     */
    public RutaGastronomica(String nombre, Double duracionHoras, int numeroParadas) {
        super(nombre, duracionHoras);
        this.numeroParadas = numeroParadas;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();

        System.out.println("Numero de Paradas: " + getNumeroParadas());
    }

    /**
     * Getter de Numero de Paradas
     * @return
     */
    public int getNumeroParadas() {
        return numeroParadas;
    }

    /**
     * Setter de Numero de Paradas
     * @param numeroParadas
     */
    public void setNumeroParadas(int numeroParadas) {
        this.numeroParadas = numeroParadas;
    }

    @Override
    public String toString() {
        return "RutaGastronomica{" +
                super.toString() +
                ", numeroParadas=" + numeroParadas +
                '}';
    }
}
