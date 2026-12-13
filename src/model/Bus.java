package model;

/**
 * Bus
 */
public class Bus extends Vehiculo {
    private String tipo;
    private int capacidad;
    private int pisos;

    /**
     * Constructor Vacio
     */
    public Bus() {
        super();
    }

    /**
     * Constructor Parcial
     *
     * @param tipo Tipo de Bus
     */
    public Bus(String tipo, int capacidad, int pisos) {
        super();
        this.tipo = tipo;
        this.capacidad = capacidad;
        this.pisos = pisos;
    }

    /**
     * Constructor de Copia Vacio
     *
     * @param vehiculo Vehiculo a Copiar
     */
    public Bus(Vehiculo vehiculo) {
        super(vehiculo);
    }

    /**
     * Constructor de Copia Completo
     *
     * @param vehiculo  Vehiculo a Copiar
     * @param tipo      Tipo de vehículo
     * @param capacidad Capacidad
     * @param pisos     Pisos
     */
    public Bus(Vehiculo vehiculo, String tipo, int capacidad, int pisos) {
        super(vehiculo);
        this.tipo = tipo;
        this.capacidad = capacidad;
        this.pisos = pisos;
    }

    /**
     * Constructor Completo
     *
     * @param nombre              Nombre
     * @param precioLtCombustible Duracion en Horas
     * @param precioHrViaje       Lugar Historico
     * @param tipo                Tipo de vehículo
     * @param capacidad           Capacidad
     * @param pisos               Pisos
     */
    public Bus(String nombre, Double precioLtCombustible, Double precioHrViaje, String tipo, int capacidad, int pisos) {
        super(nombre, precioLtCombustible, precioHrViaje);
        this.tipo = tipo;
        this.capacidad = capacidad;
        this.pisos = pisos;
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

    /**
     * Getter de Capacidad
     *
     * @return Capacidad
     */
    public int getCapacidad() {
        return capacidad;
    }

    /**
     * Setter de Capacidad
     *
     * @param capacidad Capacidad
     */
    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    /**
     * Getter de Pisos
     *
     * @return Pisos
     */
    public int getPisos() {
        return pisos;
    }

    /**
     * Setter de Pisos
     *
     * @param pisos Pisos
     */
    public void setPisos(int pisos) {
        this.pisos = pisos;
    }

    @Override
    public String mostrarResumen() {
        String resumen = "";
        resumen += super.mostrarResumen();
        resumen += "Tipo de Vehiculo: " + tipo + "\n";
        resumen += "Capacidad: " + capacidad + " personas" + "\n";
        resumen += "Pisos: " + pisos + " pisos" + "\n";
        return resumen;
    }

    @Override
    public String toString() {
        return "Bus{" +
                super.toString() +
                ", tipo='" + tipo + '\'' +
                ", capacidad=" + capacidad +
                ", pisos=" + pisos +
                "}";
    }
}
