package model;

/**
 * Clase Base de Vehículo
 */
public abstract class Vehiculo implements Registrable {
    private String nombre;
    private Double precioLtCombustible;
    private Double precioHrViaje;

    /**
     * Constructor Vacio
     */
    public Vehiculo() {
    }

    /**
     * Constructor de Copia
     *
     * @param vehiculo Vehiculo a Copiar
     */
    public Vehiculo(Vehiculo vehiculo) {
        this.nombre = vehiculo.nombre;
        this.precioLtCombustible = vehiculo.precioLtCombustible;
        this.precioHrViaje = vehiculo.precioHrViaje;
    }

    /**
     * Constructor Completo
     *
     * @param nombre              Nombre
     * @param precioLtCombustible Precio Litro de Combustible
     * @param precioHrViaje       Precio por Hora de Viaje
     */
    public Vehiculo(String nombre, Double precioLtCombustible, Double precioHrViaje) {
        this.nombre = nombre;
        this.precioLtCombustible = precioLtCombustible;
        this.precioHrViaje = precioHrViaje;
    }

    /**
     * Getter de Nombre
     *
     * @return Nombre
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Setter de Nombre
     *
     * @param nombre Nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Getter de Precio Litro de Combustible
     *
     * @return Precio Litro de Combustible
     */
    public Double getPrecioLtCombustible() {
        return precioLtCombustible;
    }

    /**
     * Setter de Precio Litro de Combustible
     *
     * @param precioLtCombustible Precio Litro de Combustible
     */
    public void setPrecioLtCombustible(Double precioLtCombustible) {
        this.precioLtCombustible = precioLtCombustible;
    }

    /**
     * Getter de Precio por Hora de Viaje
     *
     * @return Precio por Hora de Viaje
     */
    public Double getPrecioHrViaje() {
        return precioHrViaje;
    }

    /**
     * Setter de Precio por Hora de Viaje
     *
     * @param precioHrViaje Precio por Hora de Viaje
     */
    public void setPrecioHrViaje(Double precioHrViaje) {
        this.precioHrViaje = precioHrViaje;
    }

    @Override
    public String mostrarResumen() {
        String resumen = "";
        resumen += "Nombre: " + getNombre() + "\n";
        resumen += "Precio Lt de Combustible: " + getPrecioLtCombustible() + "\n";
        resumen += "Precio Hr de Viaje: " + getPrecioHrViaje() + "\n";
        return resumen;
    }

    @Override
    public String toString() {
        return "Vehiculo{" +
                "nombre='" + nombre + '\'' +
                ", precioLtCombustible=" + precioLtCombustible +
                ", precioHrViaje=" + precioHrViaje +
                '}';
    }
}
