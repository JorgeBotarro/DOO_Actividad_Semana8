package ui;

import data.GestorServicios;
import model.ServicioTuristico;

/**
 * Punto de entrada de Llanquihue Tour v4
 */
public class Main {

    void main() {
        ServicioTuristico[] st = GestorServicios.generarServiciosTuristicos();

        System.out.println("Servicios Turisticos:");
        for(ServicioTuristico s: st){
            s.mostrarInformacion();
            System.out.println("========================================");
        }
    }
}
