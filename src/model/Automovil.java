package model;

/**
 * Automovil
 */
public class Automovil extends Vehiculo {
    private String tipo;

    /**
     * Constructor Vacio
     */
    public Automovil() {
        super();
    }

    /**
     * Constructor Parcial
     *
     * @param tipo Tipo de Automovil
     */
    public Automovil(String tipo) {
        super();
        this.tipo = tipo;
    }

    /**
     * Constructor de Copia Vacio
     *
     * @param vehiculo Vehículo a Copiar
     */
    public Automovil(Vehiculo vehiculo) {
        super(vehiculo);
    }

    /**
     * Constructor de Copia Completo
     *
     * @param vehiculo Vehículo a Copiar
     * @param tipo     Tipo de vehículo
     */
    public Automovil(Vehiculo vehiculo, String tipo) {
        super(vehiculo);
        this.tipo = tipo;
    }

    /**
     * Constructor Completo
     *
     * @param nombre              Nombre
     * @param precioLtCombustible Duracion en Horas
     * @param precioHrViaje       Lugar Historico
     * @param tipo                Tipo de vehículo
     */
    public Automovil(String nombre, Double precioLtCombustible, Double precioHrViaje, String tipo) {
        super(nombre, precioLtCombustible, precioHrViaje);
        this.tipo = tipo;
    }

    /**
     * Getter de Tipo de Vehículo
     *
     * @return Tipo de Vehículo
     */
    public String getTipo() {
        return tipo;
    }

    /**
     * Setter de Tipo de Vehículo
     *
     * @param tipo Tipo de Vehículo
     */
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    @Override
    public String mostrarResumen() {
        String resumen = "";
        resumen += super.mostrarResumen();
        resumen += "Tipo de Vehiculo: " + tipo + "\n";
        return resumen;
    }

    @Override
    public String toString() {
        return "Automovil{" +
                super.toString() +
                ", tipo='" + tipo + '\'' +
                "}";
    }
}
