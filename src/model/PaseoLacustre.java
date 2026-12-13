package model;

/**
 * Paseo Lacustre
 */
public class PaseoLacustre extends ServicioTuristico {
    private String tipoEmbarcacion;

    /**
     * Constructor Vacio
     */
    public PaseoLacustre() {
        super();
    }

    /**
     * Constructor Parcial
     *
     * @param tipoEmbarcacion Tipo de Embarcacion
     */
    public PaseoLacustre(String tipoEmbarcacion) {
        super();
        this.tipoEmbarcacion = tipoEmbarcacion;
    }

    /**
     * Constructor de Copia Vacio
     *
     * @param servicioTuristico Servicio a Copiar
     */
    public PaseoLacustre(ServicioTuristico servicioTuristico) {
        super(servicioTuristico);
    }

    /**
     * Constructor de Copia Completo
     *
     * @param servicioTuristico Servicio a Copiar
     * @param tipoEmbarcacion   Tipo de Embarcacion
     */
    public PaseoLacustre(ServicioTuristico servicioTuristico, String tipoEmbarcacion) {
        super(servicioTuristico);
        this.tipoEmbarcacion = tipoEmbarcacion;
    }
  
    /**
     * Constructor Completo
     *
     * @param nombre          Nombre
     * @param duracionHoras   Duracion en Horas
     * @param tipoEmbarcacion Tipo de Embarcacion
     */
    public PaseoLacustre(String nombre, Double duracionHoras, String tipoEmbarcacion) {
        super(nombre, duracionHoras);
        this.tipoEmbarcacion = tipoEmbarcacion;
    }

    /**
     * Getter de Tipo de Embarcacion
     *
     * @return Tipo de Embarcacion
     */
    public String getTipoEmbarcacion() {
        return tipoEmbarcacion;
    }

    /**
     * Setter de Tipo de Embarcacion
     *
     * @param tipoEmbarcacion Tipo de Embarcacion
     */
    public void setTipoEmbarcacion(String tipoEmbarcacion) {
        this.tipoEmbarcacion = tipoEmbarcacion;
    }

    @Override
    public String mostrarResumen() {
        String resumen = "";
        resumen += super.mostrarResumen();
        resumen += "Tipo de Embarcacion: " + getTipoEmbarcacion() + "\n";
        return resumen;
    }

    @Override
    public String toString() {
        return "PaseoLacustre{" +
                super.toString() +
                ", tipoEmbarcacion='" + tipoEmbarcacion + '\'' +
                '}';
    }
}
