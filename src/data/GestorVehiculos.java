package data;

import model.Automovil;
import model.Bus;
import model.Registrable;

import java.util.ArrayList;
import java.util.List;

/**
 * Utilidades varias para gestionar vehiculos
 */
public class GestorVehiculos implements GestorEntidades {

    /**
     * Genera tres de cada tipo de Vehiculo, con datos de prueba
     *
     * @return Una lista de 8 vehiculos, con cada permutacion de clase.
     */
    public static List<Registrable> generar() {
        List<Registrable> vh = new ArrayList<>();

        vh.add(new Bus("Prueba Bus 1", 135.0d, 531.0d, "Bus", 24, 2));
        vh.add(new Bus("Prueba Bus 2", 147.0d, 741.0d, "Bus", 28, 2));
        vh.add(new Bus("Prueba Bus 3", 159.0d, 951.0d, "MicroBus", 16, 1));
        vh.add(new Bus("Prueba Bus 4", 195.0d, 591.0d, "MicroBus", 14, 1));
        vh.add(new Automovil("Prueba Auto 1", 84.0d, 104.0d, "Sedan"));
        vh.add(new Automovil("Prueba Auto 2", 92.0d, 110.0d, "Sedan"));
        vh.add(new Automovil("Prueba Auto 3", 71.0d, 98.0d, "Mini"));
        vh.add(new Automovil("Prueba Auto 4", 99.0d, 131.0d, "Tractor"));

        return vh;
    }
}
