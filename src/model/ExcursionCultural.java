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
     *
     * @param lugarHistorico Lugar Historico
     */
    public ExcursionCultural(String lugarHistorico) {
        super();
        this.lugarHistorico = lugarHistorico;
    }

    /**
     * Constructor de Copia Vacio
     *
     * @param servicioTuristico Servicio a Copiar
     */
    public ExcursionCultural(ServicioTuristico servicioTuristico) {
        super(servicioTuristico);
    }

    /**
     * Constructor de Copia Completo
     *
     * @param servicioTuristico Servicio a Copiar
     * @param lugarHistorico    Lugar Historico
     */
    public ExcursionCultural(ServicioTuristico servicioTuristico, String lugarHistorico) {
        super(servicioTuristico);
        this.lugarHistorico = lugarHistorico;
    }

    /**
     * Constructor Completo
     *
     * @param nombre         Nombre
     * @param duracionHoras  Duracion en Horas
     * @param lugarHistorico Lugar Historico
     */
    public ExcursionCultural(String nombre, Double duracionHoras, String lugarHistorico) {
        super(nombre, duracionHoras);
        this.lugarHistorico = lugarHistorico;
    }

    /**
     * Getter de Lugar Historico
     *
     * @return Lugar Historico
     */
    public String getLugarHistorico() {
        return lugarHistorico;
    }

    /**
     * Setter de Lugar Historico
     *
     * @param lugarHistorico Lugar Historico
     */
    public void setLugarHistorico(String lugarHistorico) {
        this.lugarHistorico = lugarHistorico;
    }

    @Override
    public String mostrarResumen() {
        String resumen = "";
        resumen += super.mostrarResumen();
        resumen += "Lugar historico: " + getLugarHistorico() + "\n";
        return resumen;
    }

    @Override
    public String toString() {
        return "ExcursionCultural{" +
                super.toString() +
                ", lugarHistorico='" + lugarHistorico + '\'' +
                "}";
    }
}
