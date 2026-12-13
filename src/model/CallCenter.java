package model;

public class CallCenter extends Persona {
    private Double horaEntrada;
    private Double horaSalida;

    /**
     * Constructor Vacio
     */
    public CallCenter() {
        super();
    }

    /**
     * Constructor Parcial
     *
     * @param horaEntrada Hora de Entrada
     * @param horaSalida  Hora de Salida
     */
    public CallCenter(String tipo, Double horaEntrada, Double horaSalida) {
        super();
        this.horaEntrada = horaEntrada;
        this.horaSalida = horaSalida;
    }

    /**
     * Constructor de Copia Vacio
     *
     * @param persona Persona a Copiar
     */
    public CallCenter(Persona persona) {
        super(persona);
    }

    /**
     * Constructor de Copia Completo
     *
     * @param persona     Persona a Copiar
     * @param horaEntrada Hora de Entrada
     * @param horaSalida  Hora de Salida
     */
    public CallCenter(Persona persona, Double horaEntrada, Double horaSalida) {
        super(persona);
        this.horaEntrada = horaEntrada;
        this.horaSalida = horaSalida;
    }

    /**
     * Constructor Completo
     *
     * @param nombre      Nombre
     * @param sueldo      Sueldo
     * @param horaEntrada Hora de Entrada
     * @param horaSalida  Hora de Salida
     */
    public CallCenter(String nombre, Double sueldo, Double horaEntrada, Double horaSalida) {
        super(nombre, sueldo);
        this.horaEntrada = horaEntrada;
        this.horaSalida = horaSalida;
    }

    /**
     * Getter de Hora de Entrada
     *
     * @return Hora de Entrada
     */
    public Double getHoraEntrada() {
        return horaEntrada;
    }

    /**
     * Setter de Hora de Entrada
     *
     * @param horaEntrada Hora de Entrada
     */
    public void setHoraEntrada(Double horaEntrada) {
        this.horaEntrada = horaEntrada;
    }

    /**
     * Getter de Hora de Salida
     *
     * @return Hora de Salida
     */
    public Double getHoraSalida() {
        return horaSalida;
    }

    /**
     * Setter de Hora de Salida
     *
     * @param horaSalida Hora de Salida
     */
    public void setHoraSalida(Double horaSalida) {
        this.horaSalida = horaSalida;
    }

    @Override
    public String mostrarResumen() {
        String resumen = "";
        resumen += super.mostrarResumen();
        resumen += "Hora de Entrada: " + getHoraEntrada() + "\n";
        resumen += "Hora de Salida: " + getHoraSalida() + "\n";
        return resumen;
    }

    @Override
    public String toString() {
        return "Bus{" +
                super.toString() +
                ", horaEntrada=" + horaEntrada +
                ", horaSalida=" + horaSalida +
                "}";
    }
}
