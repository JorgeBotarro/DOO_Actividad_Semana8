package model;

/**
 * Excursion Cultural
 */
public class ExcursionCultural extends ServicioTuristico {
    private String lugarHistorico;

    /**
     * Constructor Vacio
     */
    public ExcursionCultural() {
        super();
    }

    /**
     * Constructor Parcial
     * @param lugarHistorico
     */
    public ExcursionCultural(String lugarHistorico) {
        super();
        this.lugarHistorico = lugarHistorico;
    }

    /**
     * Constructor de Copia Vacio
     * @param servicioTuristico
     */
    public ExcursionCultural(ServicioTuristico servicioTuristico) {
        super(servicioTuristico);
    }

    /**
     * Constructor de Copia Completo
     * @param servicioTuristico
     * @param lugarHistorico
     */
    public ExcursionCultural(ServicioTuristico servicioTuristico, String lugarHistorico) {
        super(servicioTuristico);
        this.lugarHistorico = lugarHistorico;
    }

    /**
     * Constructor Completo
     * @param nombre
     * @param duracionHoras
     * @param lugarHistorico
     */
    public ExcursionCultural(String nombre, Double duracionHoras, String lugarHistorico) {
        super(nombre, duracionHoras);
        this.lugarHistorico = lugarHistorico;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();

        System.out.println("Lugar historico: " + getLugarHistorico());
    }

    /**
     * Getter de Lugar Historico
     * @return
     */
    public String getLugarHistorico() {
        return lugarHistorico;
    }

    /**
     * Setter de Lugar Historico
     * @param lugarHistorico
     */
    public void setLugarHistorico(String lugarHistorico) {
        this.lugarHistorico = lugarHistorico;
    }

    @Override
    public String toString() {
        return "ExcursionCultural{" +
                super.toString() +
                ", lugarHistorico='" + lugarHistorico + '\'' +
                "}";
    }
}
